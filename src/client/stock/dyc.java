// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dyc
extends dyd {
    protected SFGUID aamt = null;
    protected SFGUID aamu = null;

    public SFGUID kea() {
        return this.aamt;
    }

    public void bfb(SFGUID sFGUID) {
        this.aamt = sFGUID;
    }

    public SFGUID keb() {
        return this.aamu;
    }

    public void bfc(SFGUID sFGUID) {
        this.aamu = sFGUID;
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof dyd) {
            dyc dyc2 = (dyc)object;
            if (this.aamw < dyc2.kec()) {
                return -1;
            }
            if (this.aamw == dyc2.kec()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFMessagePermission! It's a " + object.getClass().getName();
        return -1;
    }
}

