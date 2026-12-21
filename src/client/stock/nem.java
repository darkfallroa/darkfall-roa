// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nem {
    public SFVector3 bopt;
    public SFVector3 bopu;

    public void ajd(SFVector3 sFVector3) {
        if (sFVector3.x < this.bopt.x) {
            this.bopt.x = sFVector3.x;
        }
        if (sFVector3.y < this.bopt.y) {
            this.bopt.y = sFVector3.y;
        }
        if (sFVector3.z < this.bopt.z) {
            this.bopt.z = sFVector3.z;
        }
        if (sFVector3.x > this.bopu.x) {
            this.bopu.x = sFVector3.x;
        }
        if (sFVector3.y > this.bopu.y) {
            this.bopu.y = sFVector3.y;
        }
        if (sFVector3.z > this.bopu.z) {
            this.bopu.z = sFVector3.z;
        }
    }
}

