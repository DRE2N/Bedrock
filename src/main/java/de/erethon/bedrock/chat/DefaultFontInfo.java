package de.erethon.bedrock.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.translation.GlobalTranslator;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

/**
 * @since 1.0.0
 * @author SirSpoodles, Sataniel, Fyreum
 */
public enum DefaultFontInfo {
    A('A', 5),
    a('a', 5),
    B('B', 5),
    b('b', 5),
    C('C', 5),
    c('c', 5),
    D('D', 5),
    d('d', 5),
    E('E', 5),
    e('e', 5),
    F('F', 5),
    f('f', 4),
    G('G', 5),
    g('g', 5),
    H('H', 5),
    h('h', 5),
    I('I', 3),
    i('i', 1),
    J('J', 5),
    j('j', 5),
    K('K', 5),
    k('k', 4),
    L('L', 5),
    l('l', 2),
    M('M', 5),
    m('m', 5),
    N('N', 5),
    n('n', 5),
    O('O', 5),
    o('o', 5),
    P('P', 5),
    p('p', 5),
    Q('Q', 5),
    q('q', 5),
    R('R', 5),
    r('r', 5),
    S('S', 5),
    s('s', 5),
    T('T', 5),
    t('t', 3),
    U('U', 5),
    u('u', 5),
    V('V', 5),
    v('v', 5),
    W('W', 5),
    w('w', 5),
    X('X', 5),
    x('x', 5),
    Y('Y', 5),
    y('y', 5),
    Z('Z', 5),
    z('z', 5),
    NUM_1('1', 5),
    NUM_2('2', 5),
    NUM_3('3', 5),
    NUM_4('4', 5),
    NUM_5('5', 5),
    NUM_6('6', 5),
    NUM_7('7', 5),
    NUM_8('8', 5),
    NUM_9('9', 5),
    NUM_0('0', 5),
    EXCLAMATION_POINT('!', 1),
    AT_SYMBOL('@', 6),
    NUM_SIGN('#', 5),
    DOLLAR_SIGN('$', 5),
    PERCENT('%', 5),
    UP_ARROW('^', 5),
    AMPERSAND('&', 5),
    ASTERISK('*', 5),
    LEFT_PARENTHESIS('(', 3),
    RIGHT_PERENTHESIS(')', 3),
    MINUS('-', 5),
    UNDERSCORE('_', 5),
    PLUS_SIGN('+', 5),
    EQUALS_SIGN('=', 5),
    LEFT_CURL_BRACE('{', 3),
    RIGHT_CURL_BRACE('}', 3),
    LEFT_BRACKET('[', 3),
    RIGHT_BRACKET(']', 3),
    COLON(':', 1),
    SEMI_COLON(';', 1),
    DOUBLE_QUOTE('"', 3),
    SINGLE_QUOTE('\'', 1),
    LEFT_ARROW('<', 4),
    RIGHT_ARROW('>', 4),
    DOUBLE_LEFT_ARROW('«', 5),
    DOUBLE_RIGHT_ARROW('»', 5),
    QUESTION_MARK('?', 5),
    SLASH('/', 5),
    BACK_SLASH('\\', 5),
    LINE('|', 1),
    TILDE('~', 6),
    TICK('`', 2),
    PERIOD('.', 1),
    COMMA(',', 1),
    SPACE(' ', 3),
    DEFAULT('a', 4);

    private final char character;
    private final int length;

    DefaultFontInfo(char character, int length) {
        this.character = character;
        this.length = length;
    }

    /**
     * @return the char
     */
    public char getCharacter() {
        return character;
    }

    /**
     * @return the amount of pixels
     */
    public int getLength() {
        return length;
    }

    /**
     * @return the amount of pixels if the symbol is printed out boldly
     */
    public int getBoldLength() {
        if (this == SPACE) {
            return getLength();
        }
        return length + 1;
    }

    /* Statics */

    private final static int CENTER_PX = 154;

    /**
     * @param c the char
     * @return the pixel length of the char
     */
    public static DefaultFontInfo getDefaultFontInfo(char c) {
        for (DefaultFontInfo dFI : values()) {
            if (dFI.getCharacter() == c) {
                return dFI;
            }
        }
        return DEFAULT;
    }

    /**
     * Method to add spaces to a String to show up in the middle of the chat
     */
    public static String center(String message) {
        return getCenterSpaces(message) + message;
    }

    /**
     * Method to add spaces to the Component to show up in the middle of the chat
     */
    public static Component center(Component message) {
        return center(message, null);
    }

    /**
     * Adds spaces in front of the Component, so it shows up in the middle of the chat.
     * <p>
     * Translatable components are rendered with the {@link GlobalTranslator} in the given locale before measuring,
     * because their width depends on the translation and not on the translation key.
     *
     * @param message the message to center
     * @param locale  the locale to render translations in, or null to measure the component as it is
     * @return the rendered and centered component
     * @since 1.5.19
     */
    public static Component center(Component message, @Nullable Locale locale) {
        Component rendered = locale == null ? message : GlobalTranslator.render(message, locale);
        String spaces = getCenterSpaces(getLength(rendered));
        return spaces.isEmpty() ? rendered : Component.text(spaces).append(rendered);
    }

    /**
     * Returns a string with the necessary amount of spaces, to center the message in the chat.
     *
     * @param message the message to center
     * @return a string with the necessary amount of spaces, to center the message in the chat
     */
    public static String getCenterSpaces(String message) {
        if (message == null || message.isEmpty()) {
            return "";
        }
        return getCenterSpaces(getLength(message));
    }

    /**
     * Returns a string with the necessary amount of spaces, to center a message of the given pixel length in the chat.
     *
     * @param messagePxSize the length of the message in pixels
     * @return a string with the necessary amount of spaces, to center the message in the chat
     * @since 1.5.19
     */
    public static String getCenterSpaces(int messagePxSize) {
        if (messagePxSize <= 0) {
            return "";
        }
        int halvedMessageSize = messagePxSize / 2;
        int toCompensate = CENTER_PX - halvedMessageSize;
        int spaceLength = SPACE.getLength() + 1;
        int compensated = 0;
        StringBuilder sb = new StringBuilder();

        while (compensated < toCompensate) {
            sb.append(" ");
            compensated += spaceLength;
        }
        return sb.toString();
    }

    /**
     * Returns the length of the message in pixels.
     *
     * @param message the message to measure
     * @return the length of the message in pixels
     * @since 1.2.1
     */
    public static int getLength(String message) {
        // Remove component tags and bypass MiniMessage legacy char exception by temporarily replacing affected chars
        message = MessageUtil.replaceLegacyChars(message);
        message = message.replaceAll("<bold>|<b>", "{&l}").replaceAll("<!bold>|<!b>", "{!&l}");
        message = MessageUtil.stripTokens(message);
        message = message.replace("{&l}", "\u00A7l").replace("{!&l}", "\u00A7r");

        double messagePxSize = 0;
        boolean previousCode = false;
        boolean isBold = false;

        for (char c : message.toCharArray()) {
            if (c == '\u00A7') {
                previousCode = true;

            } else if (previousCode) {
                previousCode = false;
                isBold = isBold ? c != 'r' : c == 'l';

            } else {
                messagePxSize += getAdvance(c, isBold);
            }
        }
        return (int) messagePxSize;
    }

    /**
     * Returns the length of the component in pixels, including all children.
     * <p>
     * Translatable components should be rendered before, see {@link #center(Component, Locale)}.
     *
     * @param component the component to measure
     * @return the length of the component in pixels
     * @since 1.5.19
     */
    public static int getLength(Component component) {
        return getLength(component, false);
    }

    private static int getLength(Component component, boolean parentBold) {
        TextDecoration.State boldState = component.decoration(TextDecoration.BOLD);
        boolean bold = boldState == TextDecoration.State.NOT_SET ? parentBold : boldState == TextDecoration.State.TRUE;
        String content = component instanceof TextComponent text
                ? text.content()
                : PlainTextComponentSerializer.plainText().serialize(component.children(List.of()));
        int length = 0;
        boolean previousCode = false;
        for (char c : content.toCharArray()) {
            if (c == '\u00A7') {
                previousCode = true;
            } else if (previousCode) {
                previousCode = false;
            } else {
                length += getAdvance(c, bold);
            }
        }
        for (Component child : component.children()) {
            length += getLength(child, bold);
        }
        return length;
    }

    /**
     * Returns the advance of the char in pixels: the glyph width, one pixel spacing and one extra pixel if bold.
     */
    private static int getAdvance(char c, boolean bold) {
        return getDefaultFontInfo(c).getLength() + (bold ? 2 : 1);
    }
}
