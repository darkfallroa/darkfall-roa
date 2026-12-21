// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.colors;

import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.util.SFColorRGBA;

public final class SFColorFactory$Color
extends Enum {
    public static final /* enum */ SFColorFactory$Color TRANSPARENT = new SFColorFactory$Color("TRANSPARENT", 0, 0, 0, 0, 0);
    public static final /* enum */ SFColorFactory$Color OPAQUE = new SFColorFactory$Color("OPAQUE", 1, 255, 255, 255, 255);
    public static final /* enum */ SFColorFactory$Color ERROR = new SFColorFactory$Color("ERROR", 2, 1.0f, 0.7f, 0.7f, 0.5f);
    public static final /* enum */ SFColorFactory$Color WARNING = new SFColorFactory$Color("WARNING", 3, 245, 205, 0, 255);
    public static final /* enum */ SFColorFactory$Color DEBUG = new SFColorFactory$Color("DEBUG", 4, 0.8f, 0.8f, 0.8f, 1.0f);
    public static final /* enum */ SFColorFactory$Color ALERT = new SFColorFactory$Color("ALERT", 5, 255, 30, 30, 255);
    public static final /* enum */ SFColorFactory$Color DESCRIPTIONS = new SFColorFactory$Color("DESCRIPTIONS", 6, 0.7f, 0.8f, 0.9f, 1.0f);
    public static final /* enum */ SFColorFactory$Color TEXT_EDIT = new SFColorFactory$Color("TEXT_EDIT", 7, 192, 192, 192, 255);
    public static final /* enum */ SFColorFactory$Color CHAT_TEXT = new SFColorFactory$Color("CHAT_TEXT", 8, 245, 255, 208, 255);
    public static final /* enum */ SFColorFactory$Color CHAT_TEXT_CLAN = new SFColorFactory$Color("CHAT_TEXT_CLAN", 9, 141, 170, 70, 255);
    public static final /* enum */ SFColorFactory$Color CHAT_TEXT_NAME = new SFColorFactory$Color("CHAT_TEXT_NAME", 10, 24, 143, 234, 255);
    public static final /* enum */ SFColorFactory$Color CHAT_TEXT_BACKGROUND = new SFColorFactory$Color("CHAT_TEXT_BACKGROUND", 11, 13, 10, 13, 255);
    public static final /* enum */ SFColorFactory$Color TEXT_HIGHLIGHT = new SFColorFactory$Color("TEXT_HIGHLIGHT", 12, 153, 153, 153, 255);
    public static final /* enum */ SFColorFactory$Color UNCOMMON = new SFColorFactory$Color("UNCOMMON", 13, 255, 255, 255, 255);
    public static final /* enum */ SFColorFactory$Color RARE = new SFColorFactory$Color("RARE", 14, 0, 146, 255, 255);
    public static final /* enum */ SFColorFactory$Color EPIC = new SFColorFactory$Color("EPIC", 15, 0, 146, 255, 255);
    public static final /* enum */ SFColorFactory$Color LEGENDARY = new SFColorFactory$Color("LEGENDARY", 16, 255, 184, 0, 255);
    public static final /* enum */ SFColorFactory$Color WHITE = new SFColorFactory$Color("WHITE", 17, 1.0f, 1.0f, 1.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color WHITE_BRIGHT = new SFColorFactory$Color("WHITE_BRIGHT", 18, 1.0f, 1.0f, 1.0f, 0.0f);
    public static final /* enum */ SFColorFactory$Color BLACK = new SFColorFactory$Color("BLACK", 19, 0.0f, 0.0f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color OFF_BLACK = new SFColorFactory$Color("OFF_BLACK", 20, 20, 20, 20, 255);
    public static final /* enum */ SFColorFactory$Color RED = new SFColorFactory$Color("RED", 21, 1.0f, 0.2f, 0.2f, 1.0f);
    public static final /* enum */ SFColorFactory$Color RED_DARK = new SFColorFactory$Color("RED_DARK", 22, 0.6f, 0.0f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color RED_BRIGHT = new SFColorFactory$Color("RED_BRIGHT", 23, 1.0f, 0.0f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color BLUE_BRIGHT = new SFColorFactory$Color("BLUE_BRIGHT", 24, 0.7f, 0.9f, 1.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color BLUE = new SFColorFactory$Color("BLUE", 25, 0.5176471f, 0.9843137f, 1.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color BLUE_DARK = new SFColorFactory$Color("BLUE_DARK", 26, 0.05f, 0.31f, 0.55f, 1.0f);
    public static final /* enum */ SFColorFactory$Color INDIGO = new SFColorFactory$Color("INDIGO", 27, 0.5f, 0.0f, 1.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color PURPLE = new SFColorFactory$Color("PURPLE", 28, 204.0f, 40.0f, 191.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color VIOLET = new SFColorFactory$Color("VIOLET", 29, 1.0f, 0.0f, 0.5f, 1.0f);
    public static final /* enum */ SFColorFactory$Color SLATE = new SFColorFactory$Color("SLATE", 30, 0.5f, 0.5f, 0.6f, 1.0f);
    public static final /* enum */ SFColorFactory$Color GREY = new SFColorFactory$Color("GREY", 31, 0.85f, 0.85f, 0.85f, 1.0f);
    public static final /* enum */ SFColorFactory$Color GREEN = new SFColorFactory$Color("GREEN", 32, 0.0f, 0.55f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color GREEN_BRIGHT = new SFColorFactory$Color("GREEN_BRIGHT", 33, 0.0f, 1.0f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color GREEN_DARK = new SFColorFactory$Color("GREEN_DARK", 34, 0.0f, 0.4f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color TEAL = new SFColorFactory$Color("TEAL", 35, 0.0f, 1.0f, 0.8f, 1.0f);
    public static final /* enum */ SFColorFactory$Color YELLOW = new SFColorFactory$Color("YELLOW", 36, 1.0f, 0.9411765f, 0.19607843f, 1.0f);
    public static final /* enum */ SFColorFactory$Color YELLOW_DIM = new SFColorFactory$Color("YELLOW_DIM", 37, 1.0f, 0.9f, 0.4f, 1.0f);
    public static final /* enum */ SFColorFactory$Color ORANGE1 = new SFColorFactory$Color("ORANGE1", 38, 1.0f, 0.6f, 0.15f, 1.0f);
    public static final /* enum */ SFColorFactory$Color ORANGE2 = new SFColorFactory$Color("ORANGE2", 39, 1.0f, 0.55f, 0.0f, 1.0f);
    public static final /* enum */ SFColorFactory$Color ORANGE3 = new SFColorFactory$Color("ORANGE3", 40, 1.0f, 0.3f, 0.0f, 1.0f);
    private SFColorRGBA axvv;
    private static final /* synthetic */ SFColorFactory$Color[] axvw;

    public static SFColorFactory$Color[] values() {
        return (SFColorFactory$Color[])axvw.clone();
    }

    public static SFColorFactory$Color valueOf(String string) {
        return Enum.valueOf(SFColorFactory$Color.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFColorFactory$Color(int n3, int n4) {
        void var6_4;
        void var5_3;
        void var2_-1;
        void var1_-1;
        this.axvv = SFColorFactory.aam(n3, n4, (int)var5_3, (int)var6_4);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFColorFactory$Color(float f3, float f4) {
        void var6_4;
        void var5_3;
        void var2_-1;
        void var1_-1;
        this.axvv = SFColorFactory.aab(f3, f4, (float)var5_3, (float)var6_4);
    }

    public SFColorRGBA getColor() {
        return this.axvv;
    }

    private static /* synthetic */ SFColorFactory$Color[] pdp() {
        return new SFColorFactory$Color[]{TRANSPARENT, OPAQUE, ERROR, WARNING, DEBUG, ALERT, DESCRIPTIONS, TEXT_EDIT, CHAT_TEXT, CHAT_TEXT_CLAN, CHAT_TEXT_NAME, CHAT_TEXT_BACKGROUND, TEXT_HIGHLIGHT, UNCOMMON, RARE, EPIC, LEGENDARY, WHITE, WHITE_BRIGHT, BLACK, OFF_BLACK, RED, RED_DARK, RED_BRIGHT, BLUE_BRIGHT, BLUE, BLUE_DARK, INDIGO, PURPLE, VIOLET, SLATE, GREY, GREEN, GREEN_BRIGHT, GREEN_DARK, TEAL, YELLOW, YELLOW_DIM, ORANGE1, ORANGE2, ORANGE3};
    }

    static {
        axvw = SFColorFactory$Color.pdp();
    }
}

