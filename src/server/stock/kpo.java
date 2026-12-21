// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class kpo
extends esw
implements lct {
    private static final double gVk = 0.02;
    private double gVm = 0.0;
    private double gVn = 0.0;
    protected int gVo = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.gVm) {
            return;
        }
        this.xc();
        this.gVn = this.gVm;
        double d2 = Math.floor((sFGameTime.TotalTime - this.gVn) / 0.02);
        this.gVm += (d2 + 1.0) * 0.02;
        ++this.gVo;
        this.aWL();
    }

    protected abstract void xc();

    protected abstract void aWL();
}

