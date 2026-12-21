// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class afz
extends ipq {
    private int tI = this.bIe().bxK();
    private int tJ = this.bIe().bxL();
    protected int tP = 0;
    protected int tQ = 0;
    protected int tK = 0;
    protected String tM = null;
    protected String tN = null;
    protected String tO = null;
    protected String aqf = null;
    protected String aqg = null;
    protected String aqh = null;
    protected final boolean tR;

    public afz(iwb iwb2) {
        super(iwb2);
        if (this.tJ != -1) {
            this.tK = this.tI * 20 - 20;
        }
        this.aqf = this.bIe().bxR() != null ? this.bIe().bxR() : "";
        this.tM = this.bIe().bxS() != null ? this.bIe().bxS() : "";
        this.tN = this.bIe().bxP() != null ? this.bIe().bxP() : "";
        this.tO = this.bIe().bxQ() != null ? this.bIe().bxQ() : "";
        this.aqg = this.bIe().bxT() != null ? this.bIe().bxT() : "";
        this.aqh = this.bIe().bxU() != null ? this.bIe().bxU() : "";
        this.tR = !this.bIe().bxW();
    }

    protected abstract void d();
}

