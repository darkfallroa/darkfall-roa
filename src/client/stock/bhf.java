// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bhf
extends bhg {
    public static final boolean jlq = true;
    public static final boolean jlr = true;
    public static final boolean cmkh = true;
    private static boolean jls = true;
    private static boolean jlt = true;
    private static boolean cmki = true;

    @Override
    public void aaa(bhb bhb2) {
        if (bhb2.dqy().sse() != bhf.drn()) {
            this.ahl(bhb2.dqy().sse());
        }
        if (bhb2.dqz().sse() != bhf.dro()) {
            bhf.ahm(bhb2.dqz().sse());
        }
        if (bhb2.wpa().sse() != bhf.wpd()) {
            bhf.bwc(bhb2.wpa().sse());
        }
    }

    public static boolean drn() {
        return jls;
    }

    private void ahl(boolean bl) {
        jls = bl;
    }

    public static final boolean dro() {
        return jlt;
    }

    public static final void ahm(boolean bl) {
        jlt = bl;
    }

    public static final boolean wpd() {
        return cmki;
    }

    public static final void bwc(boolean bl) {
        cmki = bl;
    }
}

