// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kpy
extends krg {
    protected SFGUID kGw = null;
    protected SFGUID kGx = null;

    public SFGUID ceb() {
        return this.kGw;
    }

    public void md(SFGUID sFGUID) {
        this.kGw = sFGUID;
    }

    public SFGUID cec() {
        return this.kGx;
    }

    public void me(SFGUID sFGUID) {
        this.kGx = sFGUID;
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof krg) {
            kpy kpy2 = (kpy)object;
            if (this.ks < kpy2.getLevel()) {
                return -1;
            }
            if (this.ks == kpy2.getLevel()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFMessagePermission! It's a " + object.getClass().getName();
        return -1;
    }
}

