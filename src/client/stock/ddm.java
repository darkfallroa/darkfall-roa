// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddm {
    public String qno = null;
    public ddo[] twh = null;
    public int twi = -1;
    public int twj = -1;
    public ddo twk = null;

    public ddm ife() {
        ddm ddm2 = new ddm();
        ddm2.qno = this.qno;
        ddo[] ddoArray = new ddo[this.twh.length];
        int n = ddoArray.length;
        for (int i = 0; i < n; ++i) {
            ddoArray[i] = this.twh[i].ifk();
        }
        ddm2.twh = ddoArray;
        ddm2.twk = this.twk;
        return ddm2;
    }

    public ddo iff() {
        if (this.twi < 0 || this.twi >= this.twh.length) {
            nhv.aav(5, "SFCollisionSchemeInfo", "getActiveMapping() ActiveCollisionSchemeID is invalid.");
            return null;
        }
        return this.twh[this.twi];
    }

    public ddo bpw(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFCollisionSchemeInfo", "getMappingForLifeMode() LifeMode is invalid.");
            return null;
        }
        if (this.twh == null) {
            nhv.aav(5, "SFCollisionSchemeInfo", "getMappingForLifeMode() CollisionSchemeMappings array is null.");
            return null;
        }
        int n2 = this.twh.length;
        for (int i = 0; i < n2; ++i) {
            if (this.twh[i].hdp != 3 || this.twh[i].hdt != n) continue;
            return this.twh[i];
        }
        return null;
    }

    public ddo bpx(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFCollisionSchemeInfo", "getMappingForPostureMode() PostureMode is invalid.");
            return null;
        }
        if (this.twh == null) {
            nhv.aav(5, "SFCollisionSchemeInfo", "getMappingForPostureMode() CollisionSchemeMappings array is null.");
            return null;
        }
        int n2 = this.twh.length;
        for (int i = 0; i < n2; ++i) {
            if (this.twh[i].hdp != 5 || this.twh[i].hdt != n) continue;
            return this.twh[i];
        }
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeInfo: MeshFile='");
        stringBuilder.append(this.qno);
        stringBuilder.append("' CollisionSchemeMappingCount=");
        stringBuilder.append(this.twh.length);
        return stringBuilder.toString();
    }
}

