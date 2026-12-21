// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall$TelegraphColor;

public final class SFGuiDarkfall$TelegraphFillColor
extends Enum
implements ndw {
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor SAME_AS_OUTLINE = new SFGuiDarkfall$TelegraphFillColor("SAME_AS_OUTLINE", 0, nfb.cxmu, null);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor RED = new SFGuiDarkfall$TelegraphFillColor("RED", 1, nfb.cxmw, SFGuiDarkfall$TelegraphColor.RED);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor ORANGE = new SFGuiDarkfall$TelegraphFillColor("ORANGE", 2, nfb.cxmx, SFGuiDarkfall$TelegraphColor.ORANGE);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor YELLOW = new SFGuiDarkfall$TelegraphFillColor("YELLOW", 3, nfb.cxmy, SFGuiDarkfall$TelegraphColor.YELLOW);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor BLUE = new SFGuiDarkfall$TelegraphFillColor("BLUE", 4, nfb.cxmz, SFGuiDarkfall$TelegraphColor.BLUE);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor PURPLE = new SFGuiDarkfall$TelegraphFillColor("PURPLE", 5, nfb.cxna, SFGuiDarkfall$TelegraphColor.PURPLE);
    public static final /* enum */ SFGuiDarkfall$TelegraphFillColor WHITE = new SFGuiDarkfall$TelegraphFillColor("WHITE", 6, nfb.cxnb, SFGuiDarkfall$TelegraphColor.WHITE);
    public static final List ListOfValue;
    private final nlg crjw;
    private final SFGuiDarkfall$TelegraphColor crjx;
    private static final /* synthetic */ SFGuiDarkfall$TelegraphFillColor[] crjy;

    public static SFGuiDarkfall$TelegraphFillColor[] values() {
        return (SFGuiDarkfall$TelegraphFillColor[])crjy.clone();
    }

    public static SFGuiDarkfall$TelegraphFillColor valueOf(String string) {
        return Enum.valueOf(SFGuiDarkfall$TelegraphFillColor.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFGuiDarkfall$TelegraphFillColor() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.crjw = var3_1;
        this.crjx = var4_2;
    }

    public SFGuiDarkfall$TelegraphColor resolve(SFGuiDarkfall$TelegraphColor sFGuiDarkfall$TelegraphColor) {
        if (this.crjx != null) {
            return this.crjx;
        }
        return sFGuiDarkfall$TelegraphColor != null ? sFGuiDarkfall$TelegraphColor : SFGuiDarkfall$TelegraphColor.RED;
    }

    @Override
    public String utterDisplayName() {
        return this.crjw.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFGuiDarkfall$TelegraphFillColor.class;
    }

    private static /* synthetic */ SFGuiDarkfall$TelegraphFillColor[] xum() {
        return new SFGuiDarkfall$TelegraphFillColor[]{SAME_AS_OUTLINE, RED, ORANGE, YELLOW, BLUE, PURPLE, WHITE};
    }

    static {
        crjy = SFGuiDarkfall$TelegraphFillColor.xum();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiDarkfall$TelegraphFillColor[])SFGuiDarkfall$TelegraphFillColor.class.getEnumConstants()));
    }
}

