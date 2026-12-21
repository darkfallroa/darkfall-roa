// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rew {
    private rew() {
    }

    public static SFGUID aaa(cux cux2, int n, float f, rex rex2) {
        if (cux2 == null || cux2.gvz() == null || n <= 0 || f <= 0.0f) {
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(rex2.wni());
        cux2.gvz().aaa((azx)azz2);
        agc agc2 = cux2.gvz().ans();
        if (agc2 == null || !agc2.abq(azz2.cik())) {
            return null;
        }
        return azz2.cik();
    }

    public static boolean aab(cux cux2, SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (cux2 == null || cux2.gvz() == null || cux2.gvz().ans() == null) {
            return false;
        }
        return cux2.gvz().ans().abq(sFGUID);
    }

    public static void aac(cux cux2, SFGUID sFGUID) {
        if (rew.aab(cux2, sFGUID)) {
            cux2.gvz().abh(sFGUID);
        }
    }
}

