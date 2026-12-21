// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class igo
implements Cloneable {
    public hb iQE;
    public hb iQF;
    public double iQG;
    public double iQH;
    public float iQI = 1.0f;

    public final Object clone() {
        igo igo2 = (igo)super.clone();
        if (this.iQE != null) {
            igo2.iQE = (hb)this.iQE.clone();
        }
        if (this.iQF != null) {
            igo2.iQF = (hb)this.iQF.clone();
        }
        return igo2;
    }
}

