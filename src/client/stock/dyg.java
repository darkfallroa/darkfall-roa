// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dyg
extends dyd {
    protected SFGUID eer = null;
    protected SFGUID eeq = null;
    protected int ObjectType = -1;
    protected int dhv = -1;

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFGUID ked() {
        return this.eeq;
    }

    public void bfd(SFGUID sFGUID) {
        this.eeq = sFGUID;
    }

    public int ccj() {
        return this.ObjectType;
    }

    public void amu(int n) {
        this.ObjectType = n;
    }

    public int caz() {
        return this.dhv;
    }

    public void aly(int n) {
        this.dhv = n;
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof dyg) {
            dyg dyg2 = (dyg)object;
            if (this.aamw < dyg2.kec()) {
                return -1;
            }
            if (this.aamw == dyg2.kec()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFSubscriptionPermission! It's a " + object.getClass().getName();
        return -1;
    }
}

