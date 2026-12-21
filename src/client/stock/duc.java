// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class duc
extends cgf
implements cgj {
    private double zgu = Double.MAX_VALUE;
    private dua zgv;
    private final int zgw;
    private double zgx;

    public duc(double d, dua dua2) {
        this(d, dua2, 0);
    }

    public duc(double d, dua dua2, int n) {
        this.zgv = dua2;
        this.zgw = n;
        this.zgx = d;
    }

    public void stop() {
        this.bkz();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.zgu = this.MessageDelegator.fcs().TotalTime + this.zgx;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.zgu) {
            return;
        }
        this.zgv.aha(this.zgw);
        this.zgu += this.zgx;
    }

    private void bkz() {
        this.zgv = null;
        this.setActive(false);
        this.MessageDelegator.aoi(this.getGUID());
    }

    public void afw(double d) {
        this.zgx = d;
    }
}

