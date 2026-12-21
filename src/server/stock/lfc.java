// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class lfc {
    public SFGUID bp = null;
    public SFGUID aau = null;
    public SFGUID[] apW = null;
    public SFVector3 Position = null;
    public int ResourceType = 0;
    public double kWN = 0.0;
    public double kWO = 0.0;
    public boolean aat = false;
    public boolean kWP = false;
    public int bu = -1;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensoredObjectInfo: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.aau);
        stringBuilder.append(" ModifierGUIDs=");
        if (this.apW == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.apW.length);
        }
        stringBuilder.append(" Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Resource='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("' AreaEnterTime=");
        stringBuilder.append(this.kWN);
        return stringBuilder.toString();
    }

    public String jK() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensoredObjectInfo: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        if (this.aau != null) {
            stringBuilder.append(" PhysicalObjectGUID=");
            stringBuilder.append(this.aau);
        }
        stringBuilder.append(" Resource='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

