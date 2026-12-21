// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddh
extends ddg {
    public static final int ttl = 2000;
    public static final int ttm = 150;
    public static final int ttn = 1000;
    private int tto = 1000;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iah().sti() != this.idv()) {
            this.bpn(dbk2.iah().sti());
            this.idw();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iah().eag(this.idv());
    }

    public int idv() {
        return this.tto;
    }

    public void bpn(int n) {
        if (n < 150) {
            n = 150;
        } else if (n > 2000) {
            n = 2000;
        }
        this.tto = n;
    }

    private void idw() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(524288);
        mfg2.setMaxNumParticles(this.idv());
        this.MessageDelegator.aab(mfg2);
    }
}

