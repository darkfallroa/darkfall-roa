// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class bvs {
    private float Probability;
    private int ngo;
    private int ngp;
    private int ngq;
    private int zlk = 1;
    private static Random RandomGenerator = new Random();

    public nhz fbu() {
        if (RandomGenerator.nextFloat() > this.Probability) {
            return null;
        }
        if (this.ngo > this.ngp) {
            assert (false);
            return null;
        }
        if (this.ngo == 0 && this.ngp == 0) {
            assert (false);
            return null;
        }
        if (this.ngo < 0) {
            assert (false);
            return null;
        }
        if (this.ngp < 0) {
            assert (false);
            return null;
        }
        nhz nhz2 = new nhz();
        nhz2.bszv = this.ngq;
        if (this.ngo == this.ngp) {
            nhz2.bszw = this.ngo;
            return nhz2;
        }
        int n = this.ngo + RandomGenerator.nextInt(this.ngp - this.ngo + 1);
        if (n <= 0) {
            return null;
        }
        nhz2.bszw = n;
        return nhz2;
    }

    public final float fbv() {
        return this.Probability;
    }

    public final void ags(float f) {
        this.Probability = f;
    }

    public final int fbw() {
        return this.ngo;
    }

    public final void ayl(int n) {
        this.ngo = n;
    }

    public final int fbx() {
        return this.ngp;
    }

    public final void aym(int n) {
        this.ngp = n;
    }

    public final int fby() {
        return this.ngq;
    }

    public final void ayn(int n) {
        this.ngq = n;
    }

    public final int jqq() {
        return this.zlk;
    }

    public final void ces(int n) {
        this.zlk = n;
    }
}

