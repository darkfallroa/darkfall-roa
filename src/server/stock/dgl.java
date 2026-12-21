// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dgl {
    public final int ResourceType;
    public final int jW;

    public dgl(int n2, int n3) {
        this.ResourceType = n2;
        this.jW = n3;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceVendorInfo: Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        return stringBuilder.toString();
    }
}

