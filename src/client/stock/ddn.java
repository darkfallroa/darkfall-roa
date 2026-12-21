// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddn {
    public String qno = null;
    public ddp[] twl = null;
    public int twi = -1;
    public int twj = -1;
    public ddp twm = null;

    public ddm ifg() {
        ddm ddm2 = new ddm();
        ddm2.qno = this.qno;
        ddo[] ddoArray = new ddo[this.twl.length];
        int n = ddoArray.length;
        for (int i = 0; i < n; ++i) {
            ddoArray[i] = new ddo();
            ddoArray[i].grs = this.twl[i].grs;
            ddoArray[i].twn = this.twl[i].twn;
            ddoArray[i].hdp = 5;
            ddoArray[i].hdt = 6;
            ddoArray[i].two = this.twl[i].two;
            ddoArray[i].twp = this.twl[i].twp;
            if (!ddoArray[i].twn) continue;
            ddm2.twk = ddoArray[i];
        }
        ddm2.twh = ddoArray;
        return ddm2;
    }

    public ddn ifh() {
        ddn ddn2 = new ddn();
        ddn2.qno = this.qno;
        ddp[] ddpArray = new ddp[this.twl.length];
        int n = ddpArray.length;
        for (int i = 0; i < n; ++i) {
            ddpArray[i] = this.twl[i].ifm();
        }
        ddn2.twl = ddpArray;
        ddn2.twm = this.twm;
        return ddn2;
    }

    public ddp ifi() {
        if (this.twi <= 0) {
            nhv.aav(5, "SFCollisionSchemeInfoMonster", "getActiveMapping() ActiveCollisionSchemeID is invalid.");
            return null;
        }
        int n = this.twl.length;
        for (int i = 0; i < n; ++i) {
            if (this.twl[i].grs != this.twi) continue;
            return this.twl[i];
        }
        return null;
    }

    public ddp bpy(int n) {
        if (this.twl == null) {
            nhv.aav(5, "SFCollisionSchemeInfoMonster", "getCollisionSchemeMapping() CollisionSchemeMappings array is null.");
            return null;
        }
        int n2 = this.twl.length;
        for (int i = 0; i < n2; ++i) {
            if (this.twl[i].grs != n) continue;
            return this.twl[i];
        }
        return null;
    }

    public ddp ifj() {
        return this.bpy(1);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeInfoMonster: MeshFile='");
        stringBuilder.append(this.qno);
        stringBuilder.append("' CollisionSchemeMappingCount=");
        stringBuilder.append(this.twl.length);
        return stringBuilder.toString();
    }
}

