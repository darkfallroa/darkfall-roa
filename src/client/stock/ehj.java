// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ehj
extends ehm {
    private int lfo = this.knv().kkl();
    private int lfp = this.knv().kkm();
    protected int lfu = 0;
    protected int lfv = 0;
    protected int lfq = 0;
    protected String aayr = null;
    protected String lfs = null;
    protected String lft = null;
    protected String acdl = null;
    protected String acdm = null;
    protected String acdn = null;
    protected final boolean acdo;

    public ehj(ehn ehn2) {
        super(ehn2);
        if (this.lfp != -1) {
            this.lfq = this.lfo * 20 - 20;
        }
        this.acdl = this.knv().kkt() != null ? this.knv().kkt() : "";
        this.aayr = this.knv().kku() != null ? this.knv().kku() : "";
        this.lfs = this.knv().kkr() != null ? this.knv().kkr() : "";
        this.lft = this.knv().kks() != null ? this.knv().kks() : "";
        this.acdm = this.knv().kkv() != null ? this.knv().kkv() : "";
        this.acdn = this.knv().kkw() != null ? this.knv().kkw() : "";
        this.acdo = !this.knv().kky();
    }

    protected abstract void kls();
}

