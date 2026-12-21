// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gax {
    public String ev = null;
    public far[] hcd = null;
    public int hce = -1;
    public int hcf = -1;
    public far hcg = null;

    public gbo bai() {
        gbo gbo2 = new gbo();
        gbo2.ev = this.ev;
        ble[] bleArray = new ble[this.hcd.length];
        int n2 = bleArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            bleArray[i2] = new ble();
            bleArray[i2].cl = this.hcd[i2].cl;
            bleArray[i2].cCJ = this.hcd[i2].cCJ;
            bleArray[i2].JK = 5;
            bleArray[i2].NF = 6;
            bleArray[i2].cCK = this.hcd[i2].cCK;
            bleArray[i2].cCL = this.hcd[i2].cCL;
            if (!bleArray[i2].cCJ) continue;
            gbo2.hcP = bleArray[i2];
        }
        gbo2.hcO = bleArray;
        return gbo2;
    }

    public gax baj() {
        gax gax2 = new gax();
        gax2.ev = this.ev;
        far[] farArray = new far[this.hcd.length];
        int n2 = farArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            farArray[i2] = this.hcd[i2].aLI();
        }
        gax2.hcd = farArray;
        gax2.hcg = this.hcg;
        return gax2;
    }

    public far bak() {
        if (this.hce <= 0) {
            dkh.c(5, "SFCollisionSchemeInfoMonster", "getActiveMapping() ActiveCollisionSchemeID is invalid.");
            return null;
        }
        int n2 = this.hcd.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.hcd[i2].cl != this.hce) continue;
            return this.hcd[i2];
        }
        return null;
    }

    public far vb(int n2) {
        if (this.hcd == null) {
            dkh.c(5, "SFCollisionSchemeInfoMonster", "getCollisionSchemeMapping() CollisionSchemeMappings array is null.");
            return null;
        }
        int n3 = this.hcd.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.hcd[i2].cl != n2) continue;
            return this.hcd[i2];
        }
        return null;
    }

    public far bal() {
        return this.vb(1);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeInfoMonster: MeshFile='");
        stringBuilder.append(this.ev);
        stringBuilder.append("' CollisionSchemeMappingCount=");
        stringBuilder.append(this.hcd.length);
        return stringBuilder.toString();
    }
}

