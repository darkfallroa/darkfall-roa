// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hxf
extends ild {
    private int AttributeType = 0;
    private int iEx = 0;

    public int DY() {
        return this.AttributeType;
    }

    public void fU(int n2) {
        this.AttributeType = n2;
    }

    public int byT() {
        return this.iEx;
    }

    public void Bo(int n2) {
        this.iEx = n2;
    }

    @Override
    public ild akU() {
        hxf hxf2 = new hxf();
        hxf2.id(this.iVx);
        hxf2.fU(this.AttributeType);
        hxf2.Bo(this.iEx);
        return hxf2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFXPHeirAttribute: InheritancePortion=");
        stringBuilder.append(this.iVx);
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.getAttributeName(this.AttributeType));
        stringBuilder.append("' AdvancementRateAttributeType='");
        stringBuilder.append(this.getAttributeName(this.iEx));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private String getAttributeName(int n2) {
        return nc.bg(n2);
    }
}

