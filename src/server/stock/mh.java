// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mh
extends izp {
    private int tI = this.bMO().bxK();
    private int tJ = this.bMO().bxL();
    protected int tK = 0;
    protected int tL = 0;
    protected String tM = null;
    protected String tN = null;
    protected String tO = null;
    protected int tP = 0;
    protected int tQ = 0;
    protected SFGUID L = null;
    protected final boolean tR;

    public mh(dzx dzx2) {
        super(dzx2);
        if (this.tJ != -1) {
            this.tK = this.tI * 20 - 20;
            this.tL = this.tI * 28 - 28;
        }
        this.tM = this.bMO().bxS() != null ? this.bMO().bxS() : "";
        this.tN = this.bMO().bxP() != null ? this.bMO().bxP() : "";
        this.tO = this.bMO().bxQ() != null ? this.bMO().bxQ() : "";
        this.L = this.bMO().nu();
        this.tR = !this.bMO().bxW();
    }

    protected abstract void d();

    public int is() {
        return this.tL;
    }
}

