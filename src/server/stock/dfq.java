// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dfq
extends bk {
    private int Value;

    public dfq(ksx ksx2, int n2) {
        super(ksx2);
        assert (n2 >= ksx2.cCC);
        assert (n2 <= ksx2.cCD);
        this.Value = n2;
    }

    public dfq() {
        this(ksx.kJO);
    }

    public dfq(int n2) {
        this(ksx.kJO, n2);
    }

    public dfq(ksx ksx2) {
        this(ksx2, ksx2.in(0));
    }

    public dfq(dfq dfq2) {
        this(dfq2.apq(), dfq2.Value);
    }

    public final ksx apq() {
        return (ksx)this.bLE();
    }

    @Override
    protected final int aw() {
        return this.Value;
    }

    @Override
    protected final void n(int n2) {
        this.Value = n2;
    }
}

