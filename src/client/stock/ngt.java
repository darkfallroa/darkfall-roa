// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ngt {
    public SFGUID GUID;
    public SFGUID saj;
    public int ResourceType;
    public SFVector3 Position;
    public float avy;
    public SFGUID nla = null;

    public ngt sgb() {
        ngt ngt2 = new ngt();
        ngt2.GUID = this.GUID;
        ngt2.saj = this.saj;
        ngt2.ResourceType = this.ResourceType;
        ngt2.Position = new SFVector3(this.Position);
        ngt2.avy = this.avy;
        return ngt2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLineSweepSensorHit: OwnerGUID=");
        stringBuilder.append(this.saj);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

