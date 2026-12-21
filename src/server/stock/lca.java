// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lca {
    public boolean[] aYJ = null;
    public boolean dDN = false;
    public SFGUID TargetObjectGUID = null;
    public SFGUID IU = null;
    public int TargetResourceType = 0;
    public SFVector3 TargetPosition = null;
    public int dBD = 0;
    public int dBE = 0;
    public boolean hS = false;
    public SFVector3 brV = null;
    public jei brW = null;
    public double hT = 0.0;
    public ldt[] aGP = null;

    public boolean i(boolean[] blArray) {
        assert (this.aYJ != null);
        assert (blArray != null);
        assert (this.aYJ.length == blArray.length);
        int n2 = this.aYJ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.aYJ[i2] == blArray[i2]) continue;
            return true;
        }
        return false;
    }

    public String ckq() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.aYJ[0]) {
            stringBuilder.append(" Forward");
        }
        if (this.aYJ[1]) {
            stringBuilder.append(" Backward");
        }
        if (this.aYJ[2]) {
            stringBuilder.append(" Left");
        }
        if (this.aYJ[3]) {
            stringBuilder.append(" Right");
        }
        return stringBuilder.toString();
    }

    public void reset() {
        this.aYJ = null;
        this.dDN = false;
        this.TargetObjectGUID = null;
        this.IU = null;
        this.TargetResourceType = 0;
        this.TargetPosition = null;
        this.dBD = 0;
        this.dBE = 0;
        this.hS = false;
        this.brV = null;
        this.brW = null;
        this.hT = 0.0;
        this.aGP = null;
    }
}

