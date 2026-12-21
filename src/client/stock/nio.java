// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

public class nio {
    public SFVector2[] btma;

    public nio(int n) {
        assert (n > 2);
        this.btma = new SFVector2[n];
        for (int i = 0; i < this.btma.length; ++i) {
            this.btma[i] = new SFVector2();
        }
    }

    public nio(SFVector2[] sFVector2Array) {
        assert (sFVector2Array.length > 2);
        this.btma = new SFVector2[sFVector2Array.length];
        System.arraycopy(sFVector2Array, 0, this.btma, 0, sFVector2Array.length);
    }

    public nio(SFVector2 sFVector2, SFVector2 sFVector22) {
        this.btma = new SFVector2[4];
        this.btma[0] = new SFVector2(sFVector2);
        this.btma[1] = new SFVector2(sFVector2.x, sFVector22.y);
        this.btma[2] = new SFVector2(sFVector22);
        this.btma[3] = new SFVector2(sFVector22.x, sFVector2.y);
    }

    public final boolean shf() {
        return true;
    }

    public final boolean shg() {
        return true;
    }

    public final boolean aap(SFVector2 sFVector2) {
        assert (this.shf());
        assert (this.shg());
        boolean bl = false;
        int n = 0;
        int n2 = this.btma.length - 1;
        while (n < this.btma.length) {
            if (this.btma[n].y <= sFVector2.y && sFVector2.y < this.btma[n2].y && (this.btma[n2].y - this.btma[n].y) * (sFVector2.x - this.btma[n].x) < (this.btma[n2].x - this.btma[n].x) * (sFVector2.y - this.btma[n].y) || this.btma[n2].y <= sFVector2.y && sFVector2.y < this.btma[n].y && (this.btma[n2].y - this.btma[n].y) * (sFVector2.x - this.btma[n].x) > (this.btma[n2].x - this.btma[n].x) * (sFVector2.y - this.btma[n].y)) {
                bl = !bl;
            }
            n2 = n++;
        }
        return bl;
    }

    public final nlb aaa(int n, SFVector2 sFVector2) {
        assert (this.shf());
        assert (this.shg());
        assert (this.aap(sFVector2));
        return new nlb(this.btma[n], this.btma[n + 1 < this.btma.length ? n + 1 : 0], sFVector2);
    }

    public final int aaa(SFVector2 sFVector2, SFVector2 sFVector22) {
        assert (this.shf());
        assert (this.shg());
        assert (this.aap(sFVector2));
        assert (this.aap(sFVector22));
        for (int i = 0; i < this.btma.length; ++i) {
            nlb nlb2 = this.aaa(i, sFVector22);
            if (!nlb2.aap(sFVector2)) continue;
            return i;
        }
        assert (false);
        return -1;
    }
}

