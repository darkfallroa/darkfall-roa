// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class fvq
extends esw
implements lct {
    private double gVk = 0.02;
    private boolean gVl = false;
    private double gVm = 0.0;
    private double gVn = 0.0;
    protected int gVo = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.gVm) {
            this.xc();
            if (this.gVl) {
                this.gVn = sFGameTime.TotalTime;
                this.gVm = this.gVn + this.gVk;
            } else {
                this.gVn = this.gVm;
                double d2 = Math.floor((sFGameTime.TotalTime - this.gVn) / this.gVk);
                this.gVm += (d2 + 1.0) * this.gVk;
            }
            ++this.gVo;
            this.aWL();
        }
    }

    protected abstract void xc();

    protected void a(jdk jdk2) {
        if ((jdk2.bOF() & 1) > 0) {
            double d2 = jdk2.bOG();
            if (d2 <= 0.0 || d2 > 1.0) {
                dkh.c(5, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() NewTimeSliceLength is invalid.");
                return;
            }
            this.gVk = jdk2.bOG();
            dkh.c(2, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() TimeSliceLength was set to " + this.gVk);
        }
        if ((jdk2.bOF() & 2) > 0) {
            this.gVl = jdk2.bOH();
            dkh.c(2, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() AdditiveUpdateCheck was set to " + this.gVl);
        }
    }

    protected void aWL() {
    }
}

