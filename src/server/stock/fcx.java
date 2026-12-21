// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fcx {
    public SFVector3 fWU;
    public SFVector3 fWV;

    public void aZ(SFVector3 sFVector3) {
        if (sFVector3.x < this.fWU.x) {
            this.fWU.x = sFVector3.x;
        }
        if (sFVector3.y < this.fWU.y) {
            this.fWU.y = sFVector3.y;
        }
        if (sFVector3.z < this.fWU.z) {
            this.fWU.z = sFVector3.z;
        }
        if (sFVector3.x > this.fWV.x) {
            this.fWV.x = sFVector3.x;
        }
        if (sFVector3.y > this.fWV.y) {
            this.fWV.y = sFVector3.y;
        }
        if (sFVector3.z > this.fWV.z) {
            this.fWV.z = sFVector3.z;
        }
    }
}

