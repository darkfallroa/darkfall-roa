// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

public class nlb
extends nio {
    public nlb() {
        super(3);
    }

    public nlb(SFVector2[] sFVector2Array) {
        super(sFVector2Array);
        assert (sFVector2Array.length == 3);
    }

    public nlb(SFVector2 sFVector2, SFVector2 sFVector22, SFVector2 sFVector23) {
        super(new SFVector2[]{sFVector2, sFVector22, sFVector23});
    }

    public float slu() {
        double d = this.btma[0].distanceLength(this.btma[1]);
        double d2 = this.btma[1].distanceLength(this.btma[2]);
        double d3 = this.btma[2].distanceLength(this.btma[0]);
        double d4 = (d + d2 + d3) / 2.0;
        float f = (float)Math.sqrt(d4 * (d4 - d) * (d4 - d2) * (d4 - d3));
        float f2 = this.slv();
        assert (f > f2 - 1.0f && f < f2 + 1.0f);
        return f;
    }

    public float slv() {
        float f = this.btma[0].x;
        float f2 = this.btma[0].y;
        float f3 = this.btma[1].x;
        float f4 = this.btma[1].y;
        float f5 = this.btma[2].x;
        float f6 = this.btma[2].y;
        return Math.abs(f3 * f2 - f * f4 + (f5 * f4 - f3 * f6) + (f * f6 - f5 * f2)) / 2.0f;
    }
}

