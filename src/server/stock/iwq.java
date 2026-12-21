// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

public class iwq {
    public SFVector2[] jkD;

    public iwq(int n2) {
        assert (n2 > 2);
        this.jkD = new SFVector2[n2];
        for (int i2 = 0; i2 < this.jkD.length; ++i2) {
            this.jkD[i2] = new SFVector2();
        }
    }

    public iwq(SFVector2[] sFVector2Array) {
        assert (sFVector2Array.length > 2);
        this.jkD = new SFVector2[sFVector2Array.length];
        System.arraycopy(sFVector2Array, 0, this.jkD, 0, sFVector2Array.length);
    }

    public iwq(SFVector2 sFVector2, SFVector2 sFVector22) {
        this.jkD = new SFVector2[4];
        this.jkD[0] = new SFVector2(sFVector2);
        this.jkD[1] = new SFVector2(sFVector2.x, sFVector22.y);
        this.jkD[2] = new SFVector2(sFVector22);
        this.jkD[3] = new SFVector2(sFVector22.x, sFVector2.y);
    }

    public final boolean bLc() {
        return true;
    }

    public final boolean bLd() {
        return true;
    }

    public final boolean h(SFVector2 sFVector2) {
        assert (this.bLc());
        assert (this.bLd());
        boolean bl2 = false;
        int n2 = 0;
        int n3 = this.jkD.length - 1;
        while (n2 < this.jkD.length) {
            if (this.jkD[n2].y <= sFVector2.y && sFVector2.y < this.jkD[n3].y && (this.jkD[n3].y - this.jkD[n2].y) * (sFVector2.x - this.jkD[n2].x) < (this.jkD[n3].x - this.jkD[n2].x) * (sFVector2.y - this.jkD[n2].y) || this.jkD[n3].y <= sFVector2.y && sFVector2.y < this.jkD[n2].y && (this.jkD[n3].y - this.jkD[n2].y) * (sFVector2.x - this.jkD[n2].x) > (this.jkD[n3].x - this.jkD[n2].x) * (sFVector2.y - this.jkD[n2].y)) {
                bl2 = !bl2;
            }
            n3 = n2++;
        }
        return bl2;
    }

    public final cdx a(int n2, SFVector2 sFVector2) {
        assert (this.bLc());
        assert (this.bLd());
        assert (this.h(sFVector2));
        return new cdx(this.jkD[n2], this.jkD[n2 + 1 < this.jkD.length ? n2 + 1 : 0], sFVector2);
    }

    public final int a(SFVector2 sFVector2, SFVector2 sFVector22) {
        assert (this.bLc());
        assert (this.bLd());
        assert (this.h(sFVector2));
        assert (this.h(sFVector22));
        for (int i2 = 0; i2 < this.jkD.length; ++i2) {
            cdx cdx2 = this.a(i2, sFVector22);
            if (!cdx2.h(sFVector2)) continue;
            return i2;
        }
        assert (false);
        return -1;
    }
}

