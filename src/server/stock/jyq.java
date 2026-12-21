// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class jyq {
    protected SFGUID GUID = null;
    protected aji jVU = null;
    private SFGUID dFL = null;

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final aji bVU() {
        return this.jVU;
    }

    public final void l(aji aji2) {
        this.jVU = aji2;
    }

    public final SFGUID aek() {
        return this.dFL;
    }

    public final void ez(SFGUID sFGUID) {
        this.dFL = sFGUID;
    }

    public boolean aJS() {
        return true;
    }

    public abstract jyq vz();

    public final SFGUID rL() {
        assert (this.jVU != null);
        if (this.jVU.xy() == null) {
            return null;
        }
        return this.jVU.xy().xA().getGUID();
    }

    public final SFGUID brV() {
        assert (this.jVU != null);
        aji aji2 = this.jVU.xy();
        while (aji2.xy() != null) {
            aji2 = aji2.xy();
        }
        return aji2.xA().getGUID();
    }

    public String toString() {
        return this.getClass().getSimpleName() + ": GUID=" + this.GUID;
    }
}

