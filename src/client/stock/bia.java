// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bia
extends bhr {
    private int joo;

    public bia(bho bho2, int n) {
        super(bho2, 6);
        this.joo = n;
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }

    @Override
    public void bmb() {
        this.aaa(new bht(this, "UPDATE dfautologin set token='' WHERE charid=" + this.joo));
    }
}

