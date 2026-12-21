// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall$CombatColor;
import spenefett.util.SFColorRGBA;

public final class rtv {
    private static final int crjp = 256;
    private final float crjq;
    private final float crjr;
    private final float B;
    private SFColorRGBA[][] crjs;

    public rtv(SFColorRGBA sFColorRGBA) {
        this.crjq = sFColorRGBA.r;
        this.crjr = sFColorRGBA.g;
        this.B = sFColorRGBA.b;
    }

    public SFColorRGBA aaa(SFGuiDarkfall$CombatColor sFGuiDarkfall$CombatColor, float f) {
        float f2;
        SFColorRGBA[] sFColorRGBAArray;
        SFGuiDarkfall$CombatColor sFGuiDarkfall$CombatColor2 = sFGuiDarkfall$CombatColor != null ? sFGuiDarkfall$CombatColor : SFGuiDarkfall$CombatColor.DEFAULT;
        SFColorRGBA[][] sFColorRGBAArray2 = this.crjs;
        if (sFColorRGBAArray2 == null) {
            this.crjs = sFColorRGBAArray2 = new SFColorRGBA[SFGuiDarkfall$CombatColor.ListOfValue.size()][];
        }
        if ((sFColorRGBAArray = sFColorRGBAArray2[sFGuiDarkfall$CombatColor2.ordinal()]) == null) {
            f2 = sFGuiDarkfall$CombatColor2.crjn != null ? sFGuiDarkfall$CombatColor2.crjn[0] : this.crjq;
            float f3 = sFGuiDarkfall$CombatColor2.crjn != null ? sFGuiDarkfall$CombatColor2.crjn[1] : this.crjr;
            float f4 = sFGuiDarkfall$CombatColor2.crjn != null ? sFGuiDarkfall$CombatColor2.crjn[2] : this.B;
            sFColorRGBAArray = new SFColorRGBA[256];
            for (int i = 0; i < 256; ++i) {
                sFColorRGBAArray[i] = new SFColorRGBA(f2, f3, f4, (float)i / 255.0f);
            }
            sFColorRGBAArray2[sFGuiDarkfall$CombatColor2.ordinal()] = sFColorRGBAArray;
        }
        f2 = f > 0.0f ? (f < 1.0f ? f : 1.0f) : 0.0f;
        return sFColorRGBAArray[(int)(f2 * 255.0f + 0.5f)];
    }
}

