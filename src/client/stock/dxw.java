// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dxw {
    public SFGUID ivp = null;
    public SFGUID aals = null;
    public SFVector3 Position = null;
    public float dnw = 0.0f;
    public els aalt = null;

    public dxw(dxv dxv2) {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpawnPointInfo: SpawnPointGUID=");
        stringBuilder.append(this.ivp);
        stringBuilder.append(" AOIGUID=");
        stringBuilder.append(this.aals);
        stringBuilder.append(" Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" AOIRadius=");
        stringBuilder.append(this.dnw);
        return stringBuilder.toString();
    }
}

