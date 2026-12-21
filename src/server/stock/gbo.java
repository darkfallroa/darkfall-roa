// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbo {
    public String ev = null;
    public ble[] hcO = null;
    public int hce = -1;
    public int hcf = -1;
    public ble hcP = null;

    public gbo bau() {
        gbo gbo2 = new gbo();
        gbo2.ev = this.ev;
        ble[] bleArray = new ble[this.hcO.length];
        int n2 = bleArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            bleArray[i2] = this.hcO[i2].Ru();
        }
        gbo2.hcO = bleArray;
        gbo2.hcP = this.hcP;
        return gbo2;
    }

    public ble bav() {
        if (this.hce < 0 || this.hce >= this.hcO.length) {
            dkh.c(5, "SFCollisionSchemeInfo", "getActiveMapping() ActiveCollisionSchemeID is invalid.");
            return null;
        }
        return this.hcO[this.hce];
    }

    public ble vd(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCollisionSchemeInfo", "getMappingForLifeMode() LifeMode is invalid.");
            return null;
        }
        if (this.hcO == null) {
            dkh.c(5, "SFCollisionSchemeInfo", "getMappingForLifeMode() CollisionSchemeMappings array is null.");
            return null;
        }
        int n3 = this.hcO.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.hcO[i2].JK != 3 || this.hcO[i2].NF != n2) continue;
            return this.hcO[i2];
        }
        return null;
    }

    public ble ve(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCollisionSchemeInfo", "getMappingForPostureMode() PostureMode is invalid.");
            return null;
        }
        if (this.hcO == null) {
            dkh.c(5, "SFCollisionSchemeInfo", "getMappingForPostureMode() CollisionSchemeMappings array is null.");
            return null;
        }
        int n3 = this.hcO.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.hcO[i2].JK != 5 || this.hcO[i2].NF != n2) continue;
            return this.hcO[i2];
        }
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeInfo: MeshFile='");
        stringBuilder.append(this.ev);
        stringBuilder.append("' CollisionSchemeMappingCount=");
        stringBuilder.append(this.hcO.length);
        return stringBuilder.toString();
    }
}

