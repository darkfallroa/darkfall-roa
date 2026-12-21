// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class akn
extends cgf
implements cgj {
    private static final double eks = 0.02;
    private double ekn = 0.0;
    private double eko = 0.0;
    protected int ekp = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.ekn) {
            return;
        }
        this.bgf();
        this.eko = this.ekn;
        double d = Math.floor((sFGameTime.TotalTime - this.eko) / 0.02);
        this.ekn += (d + 1.0) * 0.02;
        ++this.ekp;
        this.bgm();
    }

    protected abstract void bgf();

    protected abstract void bgm();
}

