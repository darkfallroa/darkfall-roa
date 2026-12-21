// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kza {
    public SFGUID acH = null;
    public SFGUID my = null;
    public SFGUID acJ = null;
    public SFGUID OB = null;
    public SFGUID bp = null;
    public SFGUID hCs = null;
    public SFGUID aNO = null;
    public int eqa = 0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPlayerDataBackup: PlayerObjectGUID=");
        stringBuilder.append(this.OB);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" SessionObjectGUID=");
        stringBuilder.append(this.acH);
        return stringBuilder.toString();
    }
}

