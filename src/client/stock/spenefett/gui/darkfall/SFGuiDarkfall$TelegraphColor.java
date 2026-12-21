// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFColorRGBA;

public final class SFGuiDarkfall$TelegraphColor
extends Enum
implements ndw {
    public static final /* enum */ SFGuiDarkfall$TelegraphColor RED = new SFGuiDarkfall$TelegraphColor("RED", 0, nfb.cxmw, null);
    public static final /* enum */ SFGuiDarkfall$TelegraphColor ORANGE = new SFGuiDarkfall$TelegraphColor("ORANGE", 1, nfb.cxmx, new float[]{1.0f, 0.45f, 0.0f});
    public static final /* enum */ SFGuiDarkfall$TelegraphColor YELLOW = new SFGuiDarkfall$TelegraphColor("YELLOW", 2, nfb.cxmy, new float[]{1.0f, 0.9f, 0.05f});
    public static final /* enum */ SFGuiDarkfall$TelegraphColor BLUE = new SFGuiDarkfall$TelegraphColor("BLUE", 3, nfb.cxmz, new float[]{0.1f, 0.45f, 1.0f});
    public static final /* enum */ SFGuiDarkfall$TelegraphColor PURPLE = new SFGuiDarkfall$TelegraphColor("PURPLE", 4, nfb.cxna, new float[]{0.7f, 0.2f, 1.0f});
    public static final /* enum */ SFGuiDarkfall$TelegraphColor WHITE = new SFGuiDarkfall$TelegraphColor("WHITE", 5, nfb.cxnb, new float[]{1.0f, 1.0f, 1.0f});
    public static final List ListOfValue;
    private final nlg crjt;
    private final float[] crju;
    private static final /* synthetic */ SFGuiDarkfall$TelegraphColor[] crjv;

    public static SFGuiDarkfall$TelegraphColor[] values() {
        return (SFGuiDarkfall$TelegraphColor[])crjv.clone();
    }

    public static SFGuiDarkfall$TelegraphColor valueOf(String string) {
        return Enum.valueOf(SFGuiDarkfall$TelegraphColor.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFGuiDarkfall$TelegraphColor() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.crjt = var3_1;
        this.crju = var4_2;
    }

    public SFColorRGBA applyTo(SFColorRGBA sFColorRGBA, float f) {
        if (sFColorRGBA == null) {
            return null;
        }
        float f2 = Math.max(0.0f, Math.min(1.0f, f));
        if (this.crju == null) {
            return new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2);
        }
        return new SFColorRGBA(this.crju[0], this.crju[1], this.crju[2], f2);
    }

    @Override
    public String utterDisplayName() {
        return this.crjt.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFGuiDarkfall$TelegraphColor.class;
    }

    private static /* synthetic */ SFGuiDarkfall$TelegraphColor[] xul() {
        return new SFGuiDarkfall$TelegraphColor[]{RED, ORANGE, YELLOW, BLUE, PURPLE, WHITE};
    }

    static {
        crjv = SFGuiDarkfall$TelegraphColor.xul();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiDarkfall$TelegraphColor[])SFGuiDarkfall$TelegraphColor.class.getEnumConstants()));
    }
}

