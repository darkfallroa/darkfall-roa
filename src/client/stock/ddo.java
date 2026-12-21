// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class ddo {
    public int grs = 0;
    public boolean twn = false;
    public int hdp = 0;
    public int hdt = 0;
    public String two = null;
    public String twp = null;

    public ddo ifk() {
        ddo ddo2 = new ddo();
        ddo2.grs = this.grs;
        ddo2.twn = this.twn;
        ddo2.hdp = this.hdp;
        ddo2.hdt = this.hdt;
        ddo2.two = this.two;
        ddo2.twp = this.twp;
        return ddo2;
    }

    public String ifl() {
        return SFObjectStateConstants.add(this.hdp, this.hdt);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCollisionSchemeMapping: ID=");
        stringBuilder.append(this.grs);
        stringBuilder.append(" ModeValue='");
        stringBuilder.append(this.ifl());
        stringBuilder.append("' StaticCollisionScheme='");
        stringBuilder.append(this.two);
        stringBuilder.append("' DynamicCollisionSchemeName='");
        stringBuilder.append(this.twp);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

