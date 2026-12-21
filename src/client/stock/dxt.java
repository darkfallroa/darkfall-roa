// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dxt {
    public SFGUID dgi = null;
    public SFGUID dgh = null;
    public SFGUID dgk = null;
    public SFGUID eiy = null;
    public SFGUID dho = null;
    public SFGUID aadg = null;
    public SFGUID odg = null;
    public int aadh = 0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPlayerDataBackup: PlayerObjectGUID=");
        stringBuilder.append(this.eiy);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" SessionObjectGUID=");
        stringBuilder.append(this.dgi);
        return stringBuilder.toString();
    }
}

