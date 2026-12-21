// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFGameTime;

public class ri {
    public final guk LO;
    private ify LP = null;
    private List LQ = kvs.cgD();
    private boolean LR = false;
    private double LS = 0.0;
    private boolean LT = false;
    private int LU;
    private int LV;
    private int LW;

    public ri(guk guk2) {
        this.LO = guk2;
    }

    public ify mp() {
        if (this.LP == null) {
            return this.LO.bjG();
        }
        return this.LP;
    }

    public final boolean a(ify ify2) {
        if (ify2 == this.LP) {
            return true;
        }
        return this.LQ.contains(ify2);
    }

    public void f(int n2, int n3, int n4) {
        this.LT = false;
        this.LS = this.LO.getMessageDelegator().yx().TotalTime;
        this.LU = n2;
        this.LV = n3;
        this.LW = n4;
        this.mq();
    }

    private void mq() {
        this.LR = false;
        ify ify2 = this.LO.bp(this.LV, this.LW);
        if (ify2 == this.LP) {
            return;
        }
        this.LS = this.LO.getMessageDelegator().yx().TotalTime;
        LinkedList linkedList = kvs.cgD();
        for (ify ify3 = ify2; ify3 != null; ify3 = ify3.bDo()) {
            linkedList.add(ify3);
        }
        for (ify ify4 : this.LQ) {
            if (linkedList.contains(ify4)) continue;
            ify4.BY(this.LU);
        }
        for (ify ify4 : linkedList) {
            if (this.LQ.contains(ify4)) continue;
            ify4.BX(this.LU);
        }
        this.LQ = linkedList;
        this.LP = ify2;
        this.LO.bjN();
    }

    public void mr() {
        this.LR = true;
    }

    public void tick(SFGameTime sFGameTime) {
        if (this.LR) {
            this.mq();
        }
        if (!this.LT && sFGameTime.TotalTime - this.LS > fmw.ghP) {
            this.LT = true;
            ify ify2 = this.LO.bp(this.LV, this.LW);
            if (ify2 != null) {
                ify2.u(this.LU, this.LV, this.LW);
            }
        }
    }
}

