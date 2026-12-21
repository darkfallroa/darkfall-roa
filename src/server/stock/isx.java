// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class isx
extends qq {
    protected SFGUID jfM;
    protected SFGUID jfN;
    final /* synthetic */ lvd LC;

    public String toString() {
        return " change selection from " + this.jfM + " to " + this.jfN;
    }

    public isx(lvd lvd2, SFGUID sFGUID) {
        this.LC = lvd2;
        super(lvd2, null);
        this.jfM = sFGUID;
    }

    @Override
    public void perform() {
        lvd.c(this.LC).dd(this.jfN);
    }

    @Override
    public void mm() {
        lvd.c(this.LC).dd(this.jfM);
    }

    @Override
    public void mn() {
        this.jfN = act.agr;
        dkh.c(0, "SFUndoSelect", "Finalize action " + this.jfM + " to " + this.jfN);
    }

    @Override
    public boolean Y(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (this.jfM != null && sFGUID.equals(this.jfM)) {
            this.jfM = null;
        }
        if (this.jfN != null && sFGUID.equals(this.jfN)) {
            this.jfN = null;
        }
        return true;
    }
}

