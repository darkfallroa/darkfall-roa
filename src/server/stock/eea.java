// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;

class eea {
    static final /* synthetic */ int[] fgj;
    static final /* synthetic */ int[] fgk;

    static {
        fgk = new int[SFComponentViewport$TypeOfBackgroundEnum.values().length];
        try {
            eea.fgk[SFComponentViewport$TypeOfBackgroundEnum.None.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eea.fgk[SFComponentViewport$TypeOfBackgroundEnum.Watermark.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eea.fgk[SFComponentViewport$TypeOfBackgroundEnum.NoMansLand.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fgj = new int[IViewport$ScrollbarUsage.values().length];
        try {
            eea.fgj[IViewport$ScrollbarUsage.Never.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eea.fgj[IViewport$ScrollbarUsage.IfNeeded.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eea.fgj[IViewport$ScrollbarUsage.Always.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

