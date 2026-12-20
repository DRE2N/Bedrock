package de.erethon.bedrock.chat;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.TranslationArgument;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.minimessage.Context;
import net.kyori.adventure.text.minimessage.ParsingException;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.renderer.ComponentRenderer;
import net.kyori.adventure.text.renderer.TranslatableComponentRenderer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @see <a href="https://github.com/KyoriPowered/adventure/pull/972/files">https://github.com/KyoriPowered/adventure/pull/972/files</a>
 * @author kezz
 */
public class ArgumentTag implements TagResolver {
    private static final String NAME = "argument";
    private static final String NAME_1 = "arg";

    private final MiniMessageTranslator translator;
    private final Locale locale;
    private final List<? extends ComponentLike> argumentComponents;

    public ArgumentTag(final @NotNull List<? extends ComponentLike> argumentComponents, MiniMessageTranslator translator, Locale locale) {
        this.argumentComponents = Objects.requireNonNull(argumentComponents, "argumentComponents");
        this.translator = Objects.requireNonNull(translator, "translator");
        this.locale = Objects.requireNonNull(locale, "locale");
    }

    @Override
    public @Nullable Tag resolve(final @NotNull String name, final @NotNull ArgumentQueue arguments, final @NotNull Context ctx) throws ParsingException {
        final int index = arguments.popOr("No argument number provided").asInt().orElseThrow(() -> ctx.newException("Invalid argument number", arguments));

        if (index < 0 || index >= argumentComponents.size()) {
            throw ctx.newException("Invalid argument number", arguments);
        }
        return Tag.inserting(translateArgument(argumentComponents.get(index).asComponent()));
    }

    /**
     * Translates the argument and its hover text if this translator knows them.
     * <p>
     * Adventure may have rendered the argument already, so neither the argument nor its hover text has to be translatable.
     * Anything this translator cannot translate is inserted unchanged, because returning null or throwing here
     * makes MiniMessage print the raw {@literal <arg:i>} tag.
     */
    private Component translateArgument(Component component) {
        if (component instanceof TranslatableComponent translatable) {
            Component translated = translator.translate(translatable, locale);
            if (translated != null) {
                component = translated.applyFallbackStyle(translatable.style());
            }
        }
        HoverEvent<?> hoverEvent = component.hoverEvent();
        if (hoverEvent != null && hoverEvent.action() == HoverEvent.Action.SHOW_TEXT && hoverEvent.value() instanceof TranslatableComponent hoverText) {
            Component translatedHover = translator.translate(hoverText, locale);
            if (translatedHover != null) {
                component = component.hoverEvent(HoverEvent.showText(translatedHover));
            }
        }
        return component;
    }

    @Override
    public boolean has(final @NotNull String name) {
        return name.equals(NAME) || name.equals(NAME_1);
    }
}