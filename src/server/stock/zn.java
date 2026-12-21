// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class zn {
    public final SFGUID bp;
    public final SFVector3 Position;
    public final int ResourceType;
    public boolean aat = true;
    public SFGUID aau = null;
    public double Vn = 0.0;
    public int aav = 0;
    public int aaw = 0;
    public SFGUID[] aax = null;
    public int aay = 0;
    public int aaz = 0;
    public SFGUID[] aaA = null;

    public zn(SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        this.bp = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n2;
    }

    public boolean qF() {
        if (this.aav > 0) {
            return false;
        }
        if (this.aaw > 0) {
            return false;
        }
        if (this.aay > 0) {
            return false;
        }
        return this.aaz <= 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAreaTargetInfo: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

