// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dxz {
    protected SFGUID aok = null;
    protected SFGUID ssa = null;
    protected int Type = 0;
    protected boolean aamj = false;

    public SFGUID aej() {
        return this.aok;
    }

    public void aal(SFGUID sFGUID) {
        this.aok = sFGUID;
    }

    public SFGUID ess() {
        return this.ssa;
    }

    public void bfa(SFGUID sFGUID) {
        this.ssa = sFGUID;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public boolean kdx() {
        return this.aamj;
    }

    public void auz(boolean bl) {
        this.aamj = bl;
    }

    public boolean aai(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        return this.aok.equals(sFGUID) && this.ssa.equals(sFGUID2) && this.Type == n;
    }

    public boolean equals(Object object) {
        if (object instanceof dxz) {
            dxz dxz2 = (dxz)object;
            return this.aai(dxz2.aej(), dxz2.ess(), dxz2.getType());
        }
        assert (false) : "Object is not a SFAccessControlEntry! It's a " + object.getClass().getName();
        return false;
    }
}

