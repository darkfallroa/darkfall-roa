// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class idf
extends SFMessageBase {
    protected float Z = 0.0f;
    protected boolean Visible = false;
    protected SFGUID bT = null;

    idf() {
        super(256);
    }

    idf(int n2) {
        super(n2);
    }

    public void setZ(float f2) {
        this.Z = f2;
    }

    public float getZ() {
        return this.Z;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }
}

