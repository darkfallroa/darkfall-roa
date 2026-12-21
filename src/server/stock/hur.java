// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hur
extends krg {
    protected SFGUID bT = null;
    protected SFGUID mv = null;
    protected int ObjectType = -1;
    protected int tj = -1;

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFGUID bxw() {
        return this.mv;
    }

    public void jn(SFGUID sFGUID) {
        this.mv = sFGUID;
    }

    public int getObjectType() {
        return this.ObjectType;
    }

    public void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    public int aPj() {
        return this.tj;
    }

    public void th(int n2) {
        this.tj = n2;
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof hur) {
            hur hur2 = (hur)object;
            if (this.ks < hur2.getLevel()) {
                return -1;
            }
            if (this.ks == hur2.getLevel()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFSubscriptionPermission! It's a " + object.getClass().getName();
        return -1;
    }
}

