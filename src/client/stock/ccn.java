// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class ccn {
    public final int ogp;
    private float cxp = 0.0f;

    public ccn(int n) {
        assert (n > 0);
        this.ogp = n;
    }

    public void ahc(float f) {
        this.cxp += f;
    }

    public float cod() {
        return this.cxp;
    }

    public void adq(float f) {
        this.cxp = f;
    }

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.ogp);
    }

    public void reset() {
        this.cxp = 0.0f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeSum: Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' Value=");
        stringBuilder.append(this.cxp);
        return stringBuilder.toString();
    }
}

