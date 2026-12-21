// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.util.SFGameTime;

public class ikd
extends jti {
    private float iUu;
    private float iUv;
    private double hT;
    private boolean iUw;
    private kzi ewG;
    private double StartTime = 0.0;
    private boolean fTY = false;

    public ikd(float f2, float f3, double d2, boolean bl2) {
        this.iUu = f2;
        this.iUv = f3;
        this.hT = d2;
        this.iUw = bl2;
    }

    @Override
    public boolean aab() {
        return this.fTY;
    }

    @Override
    public boolean aaa() {
        return true;
    }

    @Override
    protected void start() {
        this.StartTime = 0.0;
        this.ewG = new kzi(SFGUIModifierType.OPACITY_CASCADING, this.iUu);
        this.bUs().a(this.ewG);
    }

    @Override
    protected void stop() {
        if (this.ewG != null) {
            this.bUs().b(this.ewG);
            this.ewG = null;
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        double d2;
        float f2;
        if (this.fTY) {
            return;
        }
        if (this.StartTime < 1.0) {
            this.StartTime = sFGameTime.TotalTime;
        }
        if ((f2 = (float)((d2 = sFGameTime.TotalTime - this.StartTime) / this.hT)) >= 1.0f) {
            this.fTY = true;
            this.bUs().setVisible(this.iUw);
            this.bUs().b(this.ewG);
            this.ewG = null;
        } else {
            this.ewG.setValue(this.iUu + (this.iUv - this.iUu) * f2);
        }
    }

    public float bFD() {
        if (this.fTY) {
            return this.iUv;
        }
        if (this.ewG == null) {
            return this.iUu;
        }
        return this.ewG.getValue();
    }
}

