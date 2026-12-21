// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bwt {
    public SFGUID dho = null;
    public SFGUID nla = null;
    public SFGUID[] nlw = null;
    public SFVector3 Position = null;
    public int ResourceType = 0;
    public double nlx = 0.0;
    public double nly = 0.0;
    public boolean nkz = false;
    public boolean nlz = false;
    public int nhn = -1;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensoredObjectInfo: MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.nla);
        stringBuilder.append(" ModifierGUIDs=");
        if (this.nlw == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.nlw.length);
        }
        stringBuilder.append(" Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Resource='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("' AreaEnterTime=");
        stringBuilder.append(this.nlx);
        return stringBuilder.toString();
    }

    public String fdv() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensoredObjectInfo: MeshObjectGUID=");
        stringBuilder.append(this.dho);
        if (this.nla != null) {
            stringBuilder.append(" PhysicalObjectGUID=");
            stringBuilder.append(this.nla);
        }
        stringBuilder.append(" Resource='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

