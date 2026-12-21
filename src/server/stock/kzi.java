// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;

public final class kzi {
    public final SFGUIModifierType kQV;
    private ify glr = null;
    private float ake;

    public kzi(SFGUIModifierType sFGUIModifierType, float f2) {
        this.kQV = sFGUIModifierType;
        this.ake = f2;
    }

    public final void h(ify ify2) {
        this.glr = ify2;
    }

    public float getValue() {
        return this.ake;
    }

    public void setValue(float f2) {
        if (koz.E(this.ake, f2)) {
            return;
        }
        this.ake = f2;
        if (this.glr != null) {
            this.glr.c(this.kQV);
        }
    }
}

