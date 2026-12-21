// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hkj {
    private final double inE = 0.7;
    private final double inF = 0.3;
    private final dll iL;
    private double inG = 0.0;
    private double inH = 0.0;

    public hkj(dll dll2) {
        this.iL = dll2;
    }

    public boolean brS() {
        double d2 = this.iL.getMessageDelegator().yx().TotalTime;
        if (d2 < this.inG) {
            return true;
        }
        this.inG = d2 + 0.7;
        return false;
    }

    public boolean k(loa loa2) {
        assert (loa2 != null);
        if (loa2.gQ() != arc.aQQ && loa2.gQ() != arc.aQV) {
            return false;
        }
        double d2 = this.iL.getMessageDelegator().yx().TotalTime;
        if (d2 < this.inH) {
            return true;
        }
        this.inH = d2 + 0.3;
        return false;
    }
}

