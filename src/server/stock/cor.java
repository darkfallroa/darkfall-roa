// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cor
extends ixg {
    private boolean dRH = true;
    public static final boolean dRI = true;
    private float dRJ = 100.0f;
    public static final float dRK = 100.0f;
    public static final float dRL = 10.0f;
    public static final float dRM = 400.0f;
    private float dRN = 100.0f;
    public static final float dRO = 200.0f;
    public static final float dRP = 20.0f;
    public static final float dRQ = 1000.0f;
    private float dRR = 10.0f;
    public static final float dRS = 10.0f;
    public static final float dRT = 1.0f;
    public static final float dRU = 100.0f;
    private boolean dRV = this.dRH;
    private boolean dRW = true;
    public static final boolean dRX = true;
    public static final int dRY = 30;
    private int dRZ = 30;
    public static final int dSa = 15;
    public static final int dSb = 120;
    private static final float dSc = 100.0f;
    private static final float dSd = 50.0f;

    @Override
    public void a(itp itp2) {
        if (itp2.bJd().getValue() != this.aij()) {
            this.eI(itp2.bJd().getValue());
            this.aip();
        }
        if (itp2.bJe().getValue() != this.ail()) {
            this.dG(itp2.bJe().getValue());
            this.aip();
        }
        if (itp2.bJf().getValue() != this.aim()) {
            this.dH(itp2.bJf().getValue());
            this.aip();
        }
        if (itp2.bJg().getValue() != this.ain()) {
            this.dI(itp2.bJg().getValue());
            this.aip();
        }
        if (itp2.bJG().getValue() != this.aik()) {
            this.eJ(itp2.bJG().getValue());
            this.aiq();
        }
        if (itp2.bJF().getValue() != this.aio()) {
            this.mc(itp2.bJF().getValue());
            this.air();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJd().pi(this.aij());
        itp2.bJe().ih(this.ail());
        itp2.bJf().ih(this.aim());
        itp2.bJg().ih(this.ain());
        itp2.bJG().pi(this.aik());
        itp2.bJF().l(this.aio());
    }

    public boolean aij() {
        return this.dRH;
    }

    public void eI(boolean bl2) {
        this.dRV = this.dRH = bl2;
    }

    public final boolean aik() {
        return this.dRW;
    }

    public final void eJ(boolean bl2) {
        this.dRW = bl2;
    }

    public float ail() {
        return this.dRJ;
    }

    public void dG(float f2) {
        if (f2 < 10.0f) {
            f2 = 10.0f;
        }
        if (f2 > 400.0f) {
            f2 = 400.0f;
        }
        this.dRJ = f2;
    }

    public float aim() {
        return this.dRN;
    }

    public void dH(float f2) {
        if (f2 < 20.0f) {
            f2 = 20.0f;
        }
        if (f2 > 1000.0f) {
            f2 = 1000.0f;
        }
        this.dRN = f2;
    }

    public float ain() {
        return this.dRR;
    }

    public void dI(float f2) {
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        if (f2 > 100.0f) {
            f2 = 100.0f;
        }
        this.dRR = f2;
    }

    public final int aio() {
        return this.dRZ;
    }

    public final void mc(int n2) {
        if (n2 < 15) {
            n2 = 15;
        }
        if (n2 > 120) {
            n2 = 120;
        }
        this.dRZ = n2;
    }

    private void aip() {
        kim kim2 = this.bhQ();
        kim2.Hm(18);
        kim2.nL(this.aij());
        kim2.jg(this.ail());
        kim2.jc(1.0f / this.aim());
        kim2.nK(this.dRV);
        kim2.jk(100.0f);
        kim2.jl(50.0f);
        this.MessageDelegator.a(kim2);
    }

    private void aiq() {
        kim kim2 = this.bhQ();
        kim2.Hm(4096);
        kim2.nQ(this.aik());
        this.MessageDelegator.a(kim2);
    }

    private void air() {
        kim kim2 = this.bhQ();
        kim2.Hm(64);
        kim2.jn(this.aio());
        this.MessageDelegator.a(kim2);
    }
}

