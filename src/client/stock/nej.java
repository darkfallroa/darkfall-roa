// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nej
implements ndd {
    private final ndd bopl;
    private final int bopm;
    private final int bopn;
    private final int bopo;
    private final int bopp;

    public nej(int n, int n2, int n3, int n4, ndd ndd2) {
        assert (n >= 0);
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (n4 >= 0);
        assert (n + n3 <= ndd2.ovt());
        assert (n2 + n4 <= ndd2.ovu());
        this.bopl = ndd2;
        this.bopm = n;
        this.bopn = n2;
        this.bopo = n3;
        this.bopp = n4;
    }

    @Override
    public final int ovt() {
        return this.bopo;
    }

    @Override
    public final int ovu() {
        return this.bopp;
    }

    @Override
    public boolean ajn(int n, int n2) {
        assert (n >= 0 && n < this.bopo);
        assert (n2 >= 0 && n2 < this.bopp);
        return this.bopl.ajn(this.bopm + n, this.bopn + n2);
    }
}

