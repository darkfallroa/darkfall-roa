// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class dud
extends cgf
implements cgj {
    private final double zgy;
    private double gcg = Double.MAX_VALUE;
    private dub zgz;
    private final int zha;

    public dud(double d, dub dub2) {
        this(d, dub2, 0);
    }

    public dud(double d, dub dub2, int n) {
        this.zgy = d;
        this.zgz = dub2;
        this.zha = n;
    }

    public void jod() {
        this.bkz();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gcg = this.MessageDelegator.fcs().TotalTime + this.zgy;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.gcg) {
            return;
        }
        this.zgz.agz(this.zha);
        this.bkz();
    }

    public double fyr() {
        return this.gcg;
    }

    private void bkz() {
        this.zgz = null;
        this.setActive(false);
        this.MessageDelegator.aoi(this.getGUID());
    }
}

