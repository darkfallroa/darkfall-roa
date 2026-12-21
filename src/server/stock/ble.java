// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ble {
    public int cl = 0;
    public boolean cCJ = false;
    public int JK = 0;
    public int NF = 0;
    public String cCK = null;
    public String cCL = null;

    public ble Ru() {
        ble ble2 = new ble();
        ble2.cl = this.cl;
        ble2.cCJ = this.cCJ;
        ble2.JK = this.JK;
        ble2.NF = this.NF;
        ble2.cCK = this.cCK;
        ble2.cCL = this.cCL;
        return ble2;
    }

    public String Rv() {
        return bwm.N(this.JK, this.NF);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeMapping: ID=");
        stringBuilder.append(this.cl);
        stringBuilder.append(" ModeValue='");
        stringBuilder.append(this.Rv());
        stringBuilder.append("' StaticCollisionScheme='");
        stringBuilder.append(this.cCK);
        stringBuilder.append("' DynamicCollisionSchemeName='");
        stringBuilder.append(this.cCL);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

