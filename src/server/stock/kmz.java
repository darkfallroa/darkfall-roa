// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kmz
extends SFVector3 {
    public static kmz qw(String string) {
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        sFVector3.normalize();
        return new kmz(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public kmz() {
        super(1.0f, 0.0f, 0.0f);
    }

    public kmz(float f2, float f3, float f4) {
        super(f2, f3, f4);
        assert (this.isNormalized());
    }

    public kmz(SFVector3 sFVector3) {
        super(sFVector3);
        assert (this.isNormalized());
    }
}

