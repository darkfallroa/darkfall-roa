// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGUID;

public abstract class avk
extends auw {
    protected SFGUID GUID = null;
    private avl gsc = null;
    private SFGUID gpc = null;

    public avk(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        super(sFStateObjectConstants$EventPropertyTypes);
    }

    public final SFGUID cbm() {
        return this.GUID;
    }

    public final void ail(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final avl cbn() {
        return this.gsc;
    }

    public final void aab(avl avl2) {
        this.gsc = avl2;
    }

    public final SFGUID cbo() {
        return this.gpc;
    }

    public final void aim(SFGUID sFGUID) {
        this.gpc = sFGUID;
    }

    public boolean equals(Object object) {
        assert (this.GUID != null);
        if (object instanceof avk) {
            avk avk2 = (avk)object;
            return this.GUID.equals(avk2.cbm());
        }
        return false;
    }

    public final SFGUID cbp() {
        assert (this.gsc != null);
        return this.gsc.cbq().cbs().cbm();
    }
}

