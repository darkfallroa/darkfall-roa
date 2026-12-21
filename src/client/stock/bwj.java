// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bwj {
    public final SFGUID nkw;
    public final SFVector3 nkx;
    public final int nky;
    public boolean nkz = true;
    public SFGUID nla = null;
    public double njm = 0.0;
    public int nlb = 0;
    public int nlc = 0;
    public SFGUID[] nld = null;
    public int nle = 0;
    public int nlf = 0;
    public SFGUID[] nlg = null;

    public bwj(SFGUID sFGUID, SFVector3 sFVector3, int n) {
        this.nkw = sFGUID;
        this.nkx = sFVector3;
        this.nky = n;
    }

    public boolean fdl() {
        if (this.nlb > 0) {
            return false;
        }
        if (this.nlc > 0) {
            return false;
        }
        if (this.nle > 0) {
            return false;
        }
        return this.nlf <= 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAreaTargetInfo: MeshObjectGUID=");
        stringBuilder.append(this.nkw);
        stringBuilder.append(" Position=");
        stringBuilder.append(this.nkx);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.nky));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

