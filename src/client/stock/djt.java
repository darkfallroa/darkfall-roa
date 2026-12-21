// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class djt
extends djy {
    private float xfx = 0.0f;
    private dnq xfy = null;
    private double xfz = 0.0;

    public void amc(float f) {
        this.xfx = f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.xfz > 0.0 && this.xfz <= this.MessageDelegator.fcs().TotalTime) {
            this.aad(this.xfy);
            this.xfy = null;
            this.xfz = 0.0;
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djt djt2 = (djt)dhf2;
        djt2.amc(this.xfx);
    }

    @Override
    protected void iuv() {
        this.xfy = this.vum;
        this.xfz = this.MessageDelegator.fcs().TotalTime + (double)this.xfx;
    }

    @Override
    protected boolean iuw() {
        return true;
    }
}

