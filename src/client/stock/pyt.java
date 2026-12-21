// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class pyt
extends pyp {
    protected SFGUID cbyl;
    protected SFGUID cbym;
    final /* synthetic */ pyo cbyn;

    public String toString() {
        return " change selection from " + String.valueOf(this.cbyl) + " to " + String.valueOf(this.cbym);
    }

    public pyt(pyo pyo2, SFGUID sFGUID) {
        this.cbyn = pyo2;
        super(pyo2);
        this.cbyl = sFGUID;
    }

    @Override
    public void uia() {
        this.cbyn.bxkw.abb(this.cbym);
    }

    @Override
    public void uib() {
        this.cbyn.bxkw.abb(this.cbyl);
    }

    @Override
    public void uic() {
        this.cbym = SFWorldbuilderGlobals.zvd;
        nhv.aav(0, "SFUndoSelect", "Finalize action " + String.valueOf(this.cbyl) + " to " + String.valueOf(this.cbym));
    }

    @Override
    public boolean bny(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (this.cbyl != null && sFGUID.equals(this.cbyl)) {
            this.cbyl = null;
        }
        if (this.cbym != null && sFGUID.equals(this.cbym)) {
            this.cbym = null;
        }
        return true;
    }
}

