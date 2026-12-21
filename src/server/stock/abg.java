// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class abg
extends kof {
    private int RelationType = 0;
    private SFGUID wc = null;
    private SFGUID wd = null;

    public abg() {
        this.ObjectType = 37;
    }

    public abg(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        this.RelationType = n2;
        this.wc = sFGUID;
        this.wd = sFGUID2;
        this.ObjectType = 37;
    }

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n2) {
        assert (this.RelationType == 0);
        this.RelationType = n2;
    }

    public SFGUID rG() {
        return this.wc;
    }

    public void aI(SFGUID sFGUID) {
        assert (this.wc == null);
        this.wc = sFGUID;
    }

    public SFGUID rH() {
        return this.wd;
    }

    public void aJ(SFGUID sFGUID) {
        assert (this.wd == null);
        this.wd = sFGUID;
    }

    public final int rI() {
        return hnt.zT(this.RelationType);
    }

    @Override
    public void reset() {
        this.RelationType = 0;
        this.wc = null;
        this.wd = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRelationBase: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" Type=");
        stringBuilder.append(this.RelationType);
        if (this.wc != null) {
            stringBuilder.append(" StartPoint=");
            stringBuilder.append(this.wc);
        } else {
            stringBuilder.append(" StartPoint=null");
        }
        if (this.wd != null) {
            stringBuilder.append(" EndPoint=");
            stringBuilder.append(this.wd);
        } else {
            stringBuilder.append(" EndPoint=null");
        }
        return stringBuilder.toString();
    }
}

