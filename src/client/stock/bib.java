// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bib
extends bhr {
    private String jon;
    private int joo;

    public bib(bho bho2, int n, String string) {
        super(bho2, 3);
        this.jon = string;
        this.joo = n;
    }

    @Override
    public void bmb() {
        String string = "call RemoveFromClan(" + this.joo + ")";
        this.aaa(new bht(this, string));
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }
}

