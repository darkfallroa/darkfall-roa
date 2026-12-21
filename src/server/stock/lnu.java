// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lnu {
    public final int AttributeType;
    private float ake = 0.0f;

    public lnu(int n2) {
        assert (n2 > 0);
        this.AttributeType = n2;
    }

    public void kb(float f2) {
        this.ake += f2;
    }

    public float getValue() {
        return this.ake;
    }

    public void setValue(float f2) {
        this.ake = f2;
    }

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public void reset() {
        this.ake = 0.0f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeSum: Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' Value=");
        stringBuilder.append(this.ake);
        return stringBuilder.toString();
    }
}

