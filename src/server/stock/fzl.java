// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fzl {
    protected SFGUID gO = null;
    protected SFGUID vj = null;
    protected int Type = 0;
    protected boolean haP = false;

    public SFGUID cC() {
        return this.gO;
    }

    public void l(SFGUID sFGUID) {
        this.gO = sFGUID;
    }

    public SFGUID alC() {
        return this.vj;
    }

    public void hD(SFGUID sFGUID) {
        this.vj = sFGUID;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public boolean aZC() {
        return this.haP;
    }

    public void jQ(boolean bl2) {
        this.haP = bl2;
    }

    public boolean d(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        return this.gO.equals(sFGUID) && this.vj.equals(sFGUID2) && this.Type == n2;
    }

    public boolean equals(Object object) {
        if (object instanceof fzl) {
            fzl fzl2 = (fzl)object;
            return this.d(fzl2.cC(), fzl2.alC(), fzl2.getType());
        }
        assert (false) : "Object is not a SFAccessControlEntry! It's a " + object.getClass().getName();
        return false;
    }
}

