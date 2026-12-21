// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fxg
extends fwj {
    public static final int aild = 1;
    public static final int aile = 2;
    public static final int ailf = 4;
    public static final int ailg = 8;
    public static final int ailh = 16;
    private int aili = 0;

    public fxg() {
        super(8004);
    }

    public int lem() {
        return this.aili;
    }

    public void cph(int n) {
        this.aili = n;
    }

    public boolean cpe(int n) {
        return (this.aili & n) != 0;
    }

    public void cpf(int n) {
        this.aili |= n;
    }

    public void cpg(int n) {
        this.aili &= ~n;
    }
}

