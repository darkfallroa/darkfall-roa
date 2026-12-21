// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public class cig {
    public Set dFE = kvs.cgC();
    public float dFF = -1.0f;
    public float dFG = -1.0f;
    public float dFH = -1.0f;
    public float dFI = -1.0f;
    public int dFJ = 100;
    public int Type = 0;

    public Object clone() {
        cig cig2 = new cig();
        cig2.dFE.addAll(this.dFE);
        cig2.dFF = this.dFF;
        cig2.dFG = this.dFG;
        cig2.dFH = this.dFH;
        cig2.dFI = this.dFI;
        cig2.dFJ = this.dFJ;
        cig2.Type = this.Type;
        return cig2;
    }
}

