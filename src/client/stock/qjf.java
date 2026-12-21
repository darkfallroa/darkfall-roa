// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qjf {
    public final int atpm;
    public final int cffu;
    public final int cffv;
    public final int cffw;
    public final int cffx;
    public final int cffy;
    public final int cffz;
    public final int cfga;
    public final int cfgb;
    public final boolean csua;
    public final boolean csub;
    public final boolean csuc;

    public qjf(int n) {
        this.atpm = n;
        this.csub = n >= 500;
        this.csua = n >= 380;
        boolean bl = this.csuc = n < 260;
        if (this.csub) {
            this.cfgb = (int)((double)n * 0.21);
            this.cffz = (int)((double)n * 0.19);
            this.cffx = (int)((double)n * 0.24);
        } else {
            this.cfgb = 0;
            int n2 = this.cffz = this.csua ? (int)((double)n * 0.26) : 0;
            this.cffx = this.csuc ? 48 : (int)((double)n * (this.csua ? 0.28 : 0.32));
        }
        this.cfga = this.csub ? n - this.cfgb : n - 24;
        this.cffy = this.cfga - this.cffz;
        this.cffw = this.cffy - this.cffx;
        this.cffu = 40;
        this.cffv = Math.max(0, this.cffw - this.cffu - 4);
    }
}

