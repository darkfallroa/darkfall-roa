// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ecb
extends ece {
    private int lfo = this.kly().kkl();
    private int lfp = this.kly().kkm();
    protected int lfq = 0;
    protected int lfr = 0;
    protected String aayr = null;
    protected String lfs = null;
    protected String lft = null;
    protected int lfu = 0;
    protected int lfv = 0;
    protected SFGUID esz = null;
    protected final boolean abni;

    public ecb(ecf ecf2) {
        super(ecf2);
        if (this.lfp != -1) {
            this.lfq = this.lfo * 20 - 20;
            this.lfr = this.lfo * 28 - 28;
        }
        this.aayr = this.kly().kku() != null ? this.kly().kku() : "";
        this.lfs = this.kly().kkr() != null ? this.kly().kkr() : "";
        this.lft = this.kly().kks() != null ? this.kly().kks() : "";
        this.esz = this.kly().auz();
        this.abni = !this.kly().kky();
    }

    protected abstract void kls();

    public int klt() {
        return this.lfr;
    }
}

