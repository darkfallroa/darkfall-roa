// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class gpy
extends SFMessageBase {
    protected float Z = 0.0f;
    protected boolean Visible = false;
    protected SFGUID eer = null;

    gpy() {
        super(256);
    }

    gpy(int n) {
        super(n);
    }

    public void setZ(float f) {
        this.Z = f;
    }

    public float getZ() {
        return this.Z;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }
}

