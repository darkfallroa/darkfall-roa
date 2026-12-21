// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class dgm {
    private float Probability;
    private int eqB;
    private int eqC;
    private int eqD;
    private static Random eqE = new Random();

    public gms apB() {
        if (eqE.nextFloat() > this.Probability) {
            return null;
        }
        if (this.eqB > this.eqC) {
            assert (false);
            return null;
        }
        if (this.eqB == 0 && this.eqC == 0) {
            assert (false);
            return null;
        }
        if (this.eqB < 0) {
            assert (false);
            return null;
        }
        if (this.eqC < 0) {
            assert (false);
            return null;
        }
        gms gms2 = new gms();
        gms2.fGI = this.eqD;
        if (this.eqB == this.eqC) {
            gms2.fGJ = this.eqB;
            return gms2;
        }
        int n2 = (int)((float)(this.eqC - this.eqB) * eqE.nextFloat());
        if (n2 <= 0) {
            return null;
        }
        gms2.fGJ = n2;
        return gms2;
    }

    public final float apC() {
        return this.Probability;
    }

    public final void eO(float f2) {
        this.Probability = f2;
    }

    public final int apD() {
        return this.eqB;
    }

    public final void nJ(int n2) {
        this.eqB = n2;
    }

    public final int apE() {
        return this.eqC;
    }

    public final void nK(int n2) {
        this.eqC = n2;
    }

    public final int apF() {
        return this.eqD;
    }

    public final void nL(int n2) {
        this.eqD = n2;
    }
}

