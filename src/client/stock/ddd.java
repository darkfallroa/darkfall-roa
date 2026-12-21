// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddd
extends ddg {
    public static final float trx = 1.0f;
    private float tqr = 1.0f;
    public static final float trz = 0.5f;
    public static final float tsa = 2.0f;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iaw().sta() != this.idc()) {
            this.ajw(dbk2.iaw().sta());
            this.idd();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iaw().ayr(this.idc());
    }

    public float idc() {
        return this.tqr;
    }

    public float ajw(float f) {
        if (f < 0.5f) {
            f = 0.5f;
        }
        if (f > 2.0f) {
            f = 2.0f;
        }
        this.tqr = f;
        return this.tqr;
    }

    private void idd() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x800000);
        mfg2.avu(this.idc());
        this.MessageDelegator.aab(mfg2);
    }
}

