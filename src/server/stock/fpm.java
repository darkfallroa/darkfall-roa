// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fpm
extends ib
implements hbm {
    private int bu = -1;
    private boolean fm = false;
    private int kS = 0;
    private boolean etX = false;

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean gY() {
        return this.fm;
    }

    public void oV(boolean bl2) {
        this.fm = bl2;
    }

    public int getAlignment() {
        return this.kS;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public boolean gZ() {
        return this.etX;
    }

    public void qb(boolean bl2) {
        this.etX = bl2;
    }

    fpm() {
        super(23308);
    }
}

