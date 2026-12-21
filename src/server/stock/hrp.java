// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass$Kind;

class hrp {
    static final /* synthetic */ int[] ivB;

    static {
        ivB = new int[SFGuiItemClass$Kind.values().length];
        try {
            hrp.ivB[SFGuiItemClass$Kind.Skill.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hrp.ivB[SFGuiItemClass$Kind.Resource.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

