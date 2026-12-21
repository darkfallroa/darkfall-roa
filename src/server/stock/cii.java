// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGUID;

public abstract class cii
extends fui {
    protected SFGUID GUID = null;
    private gib dFK = null;
    private SFGUID dFL = null;

    public cii(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        super(sFStateObjectConstants$EventPropertyTypes);
    }

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final gib aej() {
        return this.dFK;
    }

    public final void a(gib gib2) {
        this.dFK = gib2;
    }

    public final SFGUID aek() {
        return this.dFL;
    }

    public final void ez(SFGUID sFGUID) {
        this.dFL = sFGUID;
    }

    public boolean equals(Object object) {
        assert (this.GUID != null);
        if (object instanceof cii) {
            cii cii2 = (cii)object;
            return this.GUID.equals(cii2.getGUID());
        }
        return false;
    }

    public final SFGUID rL() {
        assert (this.dFK != null);
        return this.dFK.beL().beM().getGUID();
    }
}

