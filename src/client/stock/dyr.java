// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class dyr
extends SFObject {
    private int RelationType = 0;
    private SFGUID gym = null;
    private SFGUID gyn = null;

    public dyr() {
        this.ObjectType = 37;
    }

    public dyr(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        this.RelationType = n;
        this.gym = sFGUID;
        this.gyn = sFGUID2;
        this.ObjectType = 37;
    }

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n) {
        assert (this.RelationType == 0);
        this.RelationType = n;
    }

    public SFGUID ccb() {
        return this.gym;
    }

    public void aiq(SFGUID sFGUID) {
        assert (this.gym == null);
        this.gym = sFGUID;
    }

    public SFGUID ccc() {
        return this.gyn;
    }

    public void air(SFGUID sFGUID) {
        assert (this.gyn == null);
        this.gyn = sFGUID;
    }

    public final int keu() {
        return dyv.cgp(this.RelationType);
    }

    @Override
    public void reset() {
        this.RelationType = 0;
        this.gym = null;
        this.gyn = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRelationBase: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" Type=");
        stringBuilder.append(this.RelationType);
        if (this.gym != null) {
            stringBuilder.append(" StartPoint=");
            stringBuilder.append(this.gym);
        } else {
            stringBuilder.append(" StartPoint=null");
        }
        if (this.gyn != null) {
            stringBuilder.append(" EndPoint=");
            stringBuilder.append(this.gyn);
        } else {
            stringBuilder.append(" EndPoint=null");
        }
        return stringBuilder.toString();
    }
}

