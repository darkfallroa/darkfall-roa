// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironment;

public class brz {
    private static final boolean moz = false;

    public void aaa(SFEnvironment sFEnvironment, dvk dvk2, int n, int n2) {
        int n3 = n * 60;
        int n4 = n2 * 60;
        assert (n4 >= 0 && n4 < 86400) : "InterpolationLength is invalid: " + n4;
        if (dvk2 instanceof dvo) {
            this.aaa(sFEnvironment, (dvo)dvk2, n3, n4);
            return;
        }
        if (dvk2 instanceof dvx) {
            this.aaa(sFEnvironment, (dvx)dvk2, n3, n4);
            return;
        }
        if (dvk2 instanceof dvq) {
            this.aaa(sFEnvironment, (dvq)dvk2, n3, n4);
            return;
        }
    }

    private void aaa(SFEnvironment sFEnvironment, dvo dvo2, int n, int n2) {
        bru bru2 = null;
        bru2 = new bru();
        bru2.axw(n);
        bru2.axx(n2);
        bru2.aab(dvo2.jtn());
        bru2.axy(3);
        bru2.aah(dvo2.jtx());
        sFEnvironment.aaa(bru2);
        bru2 = new bru();
        bru2.axw(n);
        bru2.axx(n2);
        bru2.aab(dvo2.jtn());
        bru2.axy(4);
        bru2.aah(dvo2.jty());
        sFEnvironment.aaa(bru2);
    }

    private void aaa(SFEnvironment sFEnvironment, dvx dvx2, int n, int n2) {
        brs brs2 = null;
        brs2 = new bru();
        brs2.axw(n);
        brs2.axx(n2);
        brs2.aab(dvx2.jtn());
        brs2.axy(1);
        ((bru)brs2).aah(dvx2.jvi());
        sFEnvironment.aaa(brs2);
        brs2 = new brv();
        brs2.axw(n);
        brs2.axx(n2);
        brs2.aab(dvx2.jtn());
        brs2.axy(3);
        ((brv)brs2).adq(dvx2.jvk());
        sFEnvironment.aaa(brs2);
        brs2 = new brv();
        brs2.axw(n);
        brs2.axx(n2);
        brs2.aab(dvx2.jtn());
        brs2.axy(2);
        ((brv)brs2).adq(dvx2.jvj());
        sFEnvironment.aaa(brs2);
        assert (dvx2.jvj() < dvx2.jvk()) : "FogStart > FogEnd";
    }

    private void aaa(SFEnvironment sFEnvironment, dvq dvq2, int n, int n2) {
        brs brs2 = null;
        brs2 = new bru();
        brs2.axw(n);
        brs2.axx(n2);
        brs2.aab(dvq2.jtn());
        brs2.axy(6);
        ((bru)brs2).aah(dvq2.jul());
        sFEnvironment.aaa(brs2);
        if (sFEnvironment.ewg()) {
            brs2 = new brx();
            brs2.axw(n);
            brs2.axx(n2);
            brs2.aab(dvq2.jtn());
            brs2.axy(4);
            ((brx)brs2).acz(dvq2.juh());
            sFEnvironment.aaa(brs2);
        }
    }
}

