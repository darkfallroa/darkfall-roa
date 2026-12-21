// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jrv {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final kwk aHN;
    private final eys jON = new eys();
    private final aps jOO = new jnr(this);
    private final aps jOP = new jnq(this);
    private kbr[] apb;

    public jrv(kki kki2, kwk kwk2) {
        this.fq = kki2;
        this.aHN = kwk2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.jON.isEmpty());
    }

    public final boolean bTY() {
        return this.apb != null;
    }

    public final kbr[] vf() {
        assert (this.bTY());
        return this.apb;
    }

    public final gve bTZ() {
        return this.jON;
    }

    public final void FO(int n2) {
        assert (this.bTY());
        hhj hhj2 = hhj.m(this.fq.kyT);
        hhj2.hD(this.aHN.gQ);
        hhj2.hXS = n2;
        this.fq.kyU.l(hhj2);
    }

    public final void bUa() {
        assert (this.bTY());
        add add2 = add.c(this.fq.kyT, this.aHN.gQ);
        this.fq.kyU.l(add2);
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, afj.class, this.jOO);
        this.fq.dIH.a(bl2, hzm.class, this.jOP);
    }

    static /* synthetic */ kbr[] a(jrv jrv2) {
        return jrv2.apb;
    }

    static /* synthetic */ kbr[] a(jrv jrv2, kbr[] kbrArray) {
        jrv2.apb = kbrArray;
        return kbrArray;
    }

    static /* synthetic */ eys b(jrv jrv2) {
        return jrv2.jON;
    }
}

