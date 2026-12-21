// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport$ScrollbarUsage;

public class lao {
    public static final /* synthetic */ int[] bbbj;

    static {
        bbbj = new int[IViewport$ScrollbarUsage.values().length];
        try {
            lao.bbbj[IViewport$ScrollbarUsage.Never.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lao.bbbj[IViewport$ScrollbarUsage.IfNeeded.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lao.bbbj[IViewport$ScrollbarUsage.Always.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

