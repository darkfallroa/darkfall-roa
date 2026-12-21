// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddp {
    public int grs = 0;
    public boolean twn = false;
    public String two = null;
    public String twp = null;

    public ddp ifm() {
        ddp ddp2 = new ddp();
        ddp2.grs = this.grs;
        ddp2.twn = this.twn;
        ddp2.two = this.two;
        ddp2.twp = this.twp;
        return ddp2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeMappingMonster: ID=");
        stringBuilder.append(this.grs);
        stringBuilder.append(" DefaultScheme=");
        stringBuilder.append(this.twn);
        stringBuilder.append(" StaticCollisionScheme='");
        stringBuilder.append(this.two);
        stringBuilder.append("' DynamicCollisionSchemeName='");
        stringBuilder.append(this.twp);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

