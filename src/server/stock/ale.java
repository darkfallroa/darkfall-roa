// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class ale {
    public int TZ = 0;
    public SFGUID OB = null;
    public int ResourceType = 0;
    public String FirstName = null;
    public String LastName = null;
    public String K = null;
    public String aFl = null;
    public lzk aFm = null;
    public SFColorRGBA Color = null;
    public int kS = 0;
    public float Ld = 0.0f;
    public float Le = 0.0f;
    public ass aFn = null;
    public boolean jE = false;

    public final boolean ys() {
        if (this.FirstName == null) {
            return false;
        }
        if (this.LastName == null) {
            return false;
        }
        if (this.aFm == null) {
            return false;
        }
        if (this.Color == null) {
            return false;
        }
        if (this.Ld <= 0.0f) {
            return false;
        }
        if (this.Le < this.Ld) {
            return false;
        }
        return this.aFn.baY != null;
    }

    public bqy yt() {
        assert (this.jE);
        bqy bqy2 = new bqy();
        bqy2.OB = this.OB;
        bqy2.baY = this.aFn.baY;
        if (this.K != null && this.aFl != null) {
            bqy2.cLK = new lns(this.K);
            bqy2.cLL = new lns(this.aFl);
        }
        bqy2.cLM = this.aFm;
        bqy2.Color = this.Color;
        bqy2.kS = this.kS;
        bqy2.Ld = this.Ld;
        bqy2.Le = this.Le;
        return bqy2;
    }
}

