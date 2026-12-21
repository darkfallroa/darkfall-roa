// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;
import spenefett.util.SFDimension;

class diy {
    static final /* synthetic */ int[] bBu;
    static final /* synthetic */ int[] esD;

    static {
        esD = new int[SFComponentViewslit$TypeOfBackgroundEnum.values().length];
        try {
            diy.esD[SFComponentViewslit$TypeOfBackgroundEnum.None.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            diy.esD[SFComponentViewslit$TypeOfBackgroundEnum.Watermark.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            diy.esD[SFComponentViewslit$TypeOfBackgroundEnum.NoMansLand.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bBu = new int[SFDimension.values().length];
        try {
            diy.bBu[SFDimension.HORIZONTAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            diy.bBu[SFDimension.VERTICAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

