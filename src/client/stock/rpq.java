// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rpq {
    final cjc cpni;
    final int cpnj;

    rpq(cjc cjc2, int n) {
        this.cpni = cjc2;
        this.cpnj = n;
    }

    public cjc xke() {
        return this.cpni;
    }

    public int xkf() {
        return this.cpnj;
    }

    public SFGUID gau() {
        return this.cpni.gau();
    }

    public boolean gas() {
        return this.cpni.gas();
    }

    public SFVector3 getPosition() {
        return this.cpni.gaw();
    }

    public float abt(float f, float f2, float f3) {
        SFVector3 sFVector3 = this.cpni.gaw();
        if (sFVector3 == null) {
            return Float.POSITIVE_INFINITY;
        }
        float f4 = sFVector3.x - f;
        float f5 = sFVector3.y - f2;
        float f6 = sFVector3.z - f3;
        return f4 * f4 + f5 * f5 + f6 * f6;
    }

    public String toString() {
        return (this.cpnj == 2 ? "ring " : "altar ") + String.valueOf(this.cpni.getGUID()) + " at " + String.valueOf(this.cpni.gaw());
    }
}

