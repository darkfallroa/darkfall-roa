// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;

public final class lke {
    public final SFGUIModifierType bckx;
    private ljh bcif = null;
    private float cxp;

    public lke(SFGUIModifierType sFGUIModifierType, float f) {
        this.bckx = sFGUIModifierType;
        this.cxp = f;
    }

    public final void aah(ljh ljh2) {
        this.bcif = ljh2;
    }

    public float cod() {
        return this.cxp;
    }

    public void adq(float f) {
        if (nfu.abs(this.cxp, f)) {
            return;
        }
        this.cxp = f;
        if (this.bcif != null) {
            this.bcif.aac(this.bckx);
        }
    }
}

