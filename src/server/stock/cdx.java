// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

public class cdx
extends iwq {
    public cdx() {
        super(3);
    }

    public cdx(SFVector2[] sFVector2Array) {
        super(sFVector2Array);
        assert (sFVector2Array.length == 3);
    }

    public cdx(SFVector2 sFVector2, SFVector2 sFVector22, SFVector2 sFVector23) {
        super(new SFVector2[]{sFVector2, sFVector22, sFVector23});
    }

    public float acg() {
        double d2 = this.jkD[0].distanceLength(this.jkD[1]);
        double d3 = this.jkD[1].distanceLength(this.jkD[2]);
        double d4 = this.jkD[2].distanceLength(this.jkD[0]);
        double d5 = (d2 + d3 + d4) / 2.0;
        float f2 = (float)Math.sqrt(d5 * (d5 - d2) * (d5 - d3) * (d5 - d4));
        float f3 = this.ach();
        assert (f2 > f3 - 1.0f && f2 < f3 + 1.0f);
        return f2;
    }

    public float ach() {
        float f2 = this.jkD[0].x;
        float f3 = this.jkD[0].y;
        float f4 = this.jkD[1].x;
        float f5 = this.jkD[1].y;
        float f6 = this.jkD[2].x;
        float f7 = this.jkD[2].y;
        return Math.abs(f4 * f3 - f2 * f5 + (f6 * f5 - f4 * f7) + (f2 * f7 - f6 * f3)) / 2.0f;
    }
}

