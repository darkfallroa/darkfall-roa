// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class oyx {
    SFVector3 bzdl = null;
    SFVector3 bzdm = null;
    static final /* synthetic */ boolean bzdn;
    final /* synthetic */ oyh bzdo;

    public oyx(oyh oyh2, SFVector3 sFVector3, SFVector3 sFVector32) {
        this.bzdo = oyh2;
        this.bzdl = sFVector3;
        this.bzdm = sFVector32;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (!bzdn && !(object instanceof oyx)) {
            throw new AssertionError((Object)("incorrect type ->" + String.valueOf(object.getClass())));
        }
        oyx oyx2 = (oyx)object;
        return this.bzdl.equalsEpsilon(oyx2.bzdl, this.bzdo.bcfp) && this.bzdm.equalsEpsilon(oyx2.bzdm, this.bzdo.bcfp) || this.bzdl.equalsEpsilon(oyx2.bzdm, this.bzdo.bcfp) && this.bzdm.equalsEpsilon(oyx2.bzdl, this.bzdo.bcfp);
    }

    public int hashCode() {
        return (int)(this.bzdl.x + this.bzdm.x);
    }

    static {
        bzdn = !oyh.class.desiredAssertionStatus();
    }
}

