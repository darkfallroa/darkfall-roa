// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bbq {
    public SFGUID aHs = null;
    public SFGUID bvE = null;
    public SFVector3 Position = null;
    public float bvF = 0.0f;
    public amd bvG = null;
    final /* synthetic */ ipe bvH;

    public bbq(ipe ipe2) {
        this.bvH = ipe2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpawnPointInfo: SpawnPointGUID=");
        stringBuilder.append(this.aHs);
        stringBuilder.append(" AOIGUID=");
        stringBuilder.append(this.bvE);
        stringBuilder.append(" Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" AOIRadius=");
        stringBuilder.append(this.bvF);
        return stringBuilder.toString();
    }
}

