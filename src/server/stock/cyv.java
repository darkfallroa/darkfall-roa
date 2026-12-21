// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cyv {
    public SFGUID GUID;
    public SFGUID eQ;
    public int ResourceType;
    public SFVector3 Position;
    public float lB;
    public SFGUID aau = null;

    public cyv amd() {
        cyv cyv2 = new cyv();
        cyv2.GUID = this.GUID;
        cyv2.eQ = this.eQ;
        cyv2.ResourceType = this.ResourceType;
        cyv2.Position = new SFVector3(this.Position);
        cyv2.lB = this.lB;
        return cyv2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLineSweepSensorHit: OwnerGUID=");
        stringBuilder.append(this.eQ);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

