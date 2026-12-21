// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dpj
extends hmw {
    public static final boolean eyN = false;
    public static final boolean eyO = true;
    private static boolean eyP = false;
    private static boolean eyQ = true;

    @Override
    public void a(ghc ghc2) {
        if (ghc2.bee().getValue() != dpj.ash()) {
            this.fw(ghc2.bee().getValue());
        }
        if (ghc2.bef().getValue() != dpj.asi()) {
            dpj.fx(ghc2.bef().getValue());
        }
    }

    public static boolean ash() {
        return eyP;
    }

    private void fw(boolean bl2) {
        eyP = bl2;
    }

    public static final boolean asi() {
        return eyQ;
    }

    public static final void fx(boolean bl2) {
        eyQ = bl2;
    }
}

