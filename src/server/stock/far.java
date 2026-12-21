// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class far {
    public int cl = 0;
    public boolean cCJ = false;
    public String cCK = null;
    public String cCL = null;

    public far aLI() {
        far far2 = new far();
        far2.cl = this.cl;
        far2.cCJ = this.cCJ;
        far2.cCK = this.cCK;
        far2.cCL = this.cCL;
        return far2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeMappingMonster: ID=");
        stringBuilder.append(this.cl);
        stringBuilder.append(" DefaultScheme=");
        stringBuilder.append(this.cCJ);
        stringBuilder.append(" StaticCollisionScheme='");
        stringBuilder.append(this.cCK);
        stringBuilder.append("' DynamicCollisionSchemeName='");
        stringBuilder.append(this.cCL);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

