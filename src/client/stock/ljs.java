// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.util.SFGameTime;

public class ljs
extends ljo {
    private lke bcis;
    private lke bcit;
    protected double StartTime;
    protected double bciu = 0.0;
    private float bciv;
    private float bciw;
    private double bcix;
    private double bciy;

    @Override
    public boolean qcq() {
        return true;
    }

    @Override
    protected void bmb() {
        this.bciu = 0.0;
        this.bciv = 6.0f;
        this.bciw = 6.0f;
        this.bcix = 0.2f;
        this.bciy = 0.1f;
    }

    @Override
    protected void stop() {
        this.qcp().aab(this.bcis);
        this.qcp().aab(this.bcit);
        this.bcis = null;
        this.bcit = null;
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        float f;
        float f2;
        if (this.bcis == null) {
            this.bcis = new lke(SFGUIModifierType.POSITION_X, 0.0f);
            this.bcit = new lke(SFGUIModifierType.POSITION_Y, 0.0f);
            this.qcp().aaa(this.bcis);
            this.qcp().aaa(this.bcit);
            this.StartTime = sFGameTime.TotalTime;
        }
        this.bciu = sFGameTime.TotalTime - this.StartTime;
        float f3 = (float)(this.bciu / this.bciy - Math.floor(this.bciu / this.bciy));
        if (f3 < 0.5f) {
            f2 = f3 * this.bciw - this.bciw / 2.0f;
        } else {
            f3 = 1.0f - f3;
            f2 = f3 * this.bciw - this.bciw / 2.0f;
        }
        f3 = (float)(this.bciu / this.bcix - Math.floor(this.bciu / this.bcix));
        if (f3 < 0.5f) {
            f = f3 * this.bciv - this.bciv / 2.0f;
        } else {
            f3 = 1.0f - f3;
            f = f3 * this.bciv - this.bciv / 2.0f;
        }
        this.bcis.adq(f);
        this.bcit.adq(f2);
    }

    @Override
    public boolean qcr() {
        return false;
    }
}

