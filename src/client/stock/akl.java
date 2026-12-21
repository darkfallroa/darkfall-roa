// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class akl
extends cgf
implements cgj {
    private double ekl = 0.02;
    private boolean ekm = false;
    private double ekn = 0.0;
    private double eko = 0.0;
    protected int ekp = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.ekn) {
            this.bgf();
            if (this.ekm) {
                this.eko = sFGameTime.TotalTime;
                this.ekn = this.eko + this.ekl;
            } else {
                this.eko = this.ekn;
                double d = Math.floor((sFGameTime.TotalTime - this.eko) / this.ekl);
                this.ekn += (d + 1.0) * this.ekl;
            }
            ++this.ekp;
            this.bgm();
        }
    }

    protected abstract void bgf();

    protected void aaa(gzf gzf2) {
        if ((gzf2.lpi() & 1) > 0) {
            double d = gzf2.lpj();
            if (d <= 0.0 || d > 1.0) {
                nhv.aav(5, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() NewTimeSliceLength is invalid.");
                return;
            }
            this.ekl = gzf2.lpj();
            nhv.aav(2, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() TimeSliceLength was set to " + this.ekl);
        }
        if ((gzf2.lpi() & 2) > 0) {
            this.ekm = gzf2.lpk();
            nhv.aav(2, "SFSubscriptionManager", "handleSubscriptionManagerConfigureMessage() AdditiveUpdateCheck was set to " + this.ekm);
        }
    }

    protected void bgm() {
    }
}

