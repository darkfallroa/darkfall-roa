// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fxf
extends fwj {
    private int ailc = 0;

    public fxf() {
        super(8003);
    }

    public int lel() {
        return this.ailc;
    }

    public void cpd(int n) {
        this.ailc = n;
    }

    public boolean cpe(int n) {
        return (this.ailc & n) != 0;
    }

    public void cpf(int n) {
        this.ailc |= n;
    }

    public void cpg(int n) {
        this.ailc &= ~n;
    }
}

