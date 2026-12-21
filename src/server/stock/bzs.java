// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.util.SFGameTime;

public class bzs
extends jti {
    private kzi drv;
    private kzi drw;
    protected double StartTime;
    protected double drx = 0.0;
    private float dry;
    private float drz;
    private double drA;
    private double drB;

    @Override
    public boolean aaa() {
        return true;
    }

    @Override
    protected void start() {
        this.drx = 0.0;
        this.dry = 6.0f;
        this.drz = 6.0f;
        this.drA = 0.2f;
        this.drB = 0.1f;
    }

    @Override
    protected void stop() {
        this.bUs().b(this.drv);
        this.bUs().b(this.drw);
        this.drv = null;
        this.drw = null;
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        float f2;
        float f3;
        if (this.drv == null) {
            this.drv = new kzi(SFGUIModifierType.POSITION_X, 0.0f);
            this.drw = new kzi(SFGUIModifierType.POSITION_Y, 0.0f);
            this.bUs().a(this.drv);
            this.bUs().a(this.drw);
            this.StartTime = sFGameTime.TotalTime;
        }
        this.drx = sFGameTime.TotalTime - this.StartTime;
        float f4 = (float)(this.drx / this.drB - Math.floor(this.drx / this.drB));
        if (f4 < 0.5f) {
            f3 = f4 * this.drz - this.drz / 2.0f;
        } else {
            f4 = 1.0f - f4;
            f3 = f4 * this.drz - this.drz / 2.0f;
        }
        f4 = (float)(this.drx / this.drA - Math.floor(this.drx / this.drA));
        if (f4 < 0.5f) {
            f2 = f4 * this.dry - this.dry / 2.0f;
        } else {
            f4 = 1.0f - f4;
            f2 = f4 * this.dry - this.dry / 2.0f;
        }
        this.drv.setValue(f2);
        this.drw.setValue(f3);
    }

    @Override
    public boolean aab() {
        return false;
    }
}

