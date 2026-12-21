// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dde
extends ddg {
    private int tsb = 48;
    public static final int tsc = 0;
    public static final int tsd = 48;
    public static final int tse = 16;
    private int tsf = 0;
    public static final int tsg = 0;
    public static final int tsh = 2000;
    public static final int tsi = 0;
    private boolean comn = false;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iaf().sti() != this.ide()) {
            this.bpk(dbk2.iaf().sti());
            this.idg();
        }
        this.bpl(0);
        if (dbk2.iag().sti() != 0) {
            dbk2.iag().eag(0);
        }
        if (!this.comn) {
            this.comn = true;
            this.idh();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iaf().eag(this.ide());
        dbk2.iag().eag(this.idf());
    }

    public int ide() {
        return this.tsb;
    }

    public int bpk(int n) {
        if (n < 0) {
            n = 0;
        } else if (n > 48) {
            n = 48;
        }
        this.tsb = n;
        return this.tsb;
    }

    public int idf() {
        return this.tsf;
    }

    public int bpl(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 2000) {
            n = 2000;
        }
        this.tsf = n;
        return this.tsf;
    }

    private void idg() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(131072);
        mfg2.dnn(this.ide());
        this.MessageDelegator.aab(mfg2);
    }

    private void idh() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(262144);
        mfg2.dno(this.idf());
        this.MessageDelegator.aab(mfg2);
    }
}

