// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nff
extends SFVector3 {
    public static nff bqu(String string) {
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        sFVector3.normalize();
        return new nff(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public nff() {
        super(1.0f, 0.0f, 0.0f);
    }

    public nff(float f, float f2, float f3) {
        super(f, f2, f3);
        assert (this.isNormalized());
    }

    public nff(SFVector3 sFVector3) {
        super(sFVector3);
        assert (this.isNormalized());
    }
}

