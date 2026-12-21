// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cgt
extends bnf {
    private double iX;

    public cgt() {
        this(imh.iWl, 0.0);
    }

    public cgt(double d2) {
        this(imh.iWl, d2);
    }

    public cgt(imh imh2) {
        this(imh2, imh2.cc(0.0));
    }

    public cgt(imh imh2, double d2) {
        super(imh2);
        assert (d2 >= imh2.dzY);
        assert (d2 <= imh2.dzZ);
        this.iX = d2;
    }

    public cgt(cgt cgt2) {
        super(cgt2.SX());
    }

    public final imh adQ() {
        return (imh)this.bLE();
    }

    @Override
    protected final double dW() {
        return this.iX;
    }

    @Override
    protected final void h(double d2) {
        this.iX = d2;
    }
}

