// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ltj {
    public final int ResourceType;
    private dsy[] jZ = null;

    public ltj(int n2) {
        this.ResourceType = n2;
    }

    public dsy[] ey() {
        return this.jZ;
    }

    public void a(dsy[] dsyArray) {
        assert (dsyArray != null);
        assert (dsyArray.length > 0);
        this.jZ = dsyArray;
    }

    public dsy js(int n2) {
        if (n2 <= 0) {
            return null;
        }
        int n3 = this.jZ.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jZ[i2].getType() != n2) continue;
            return this.jZ[i2];
        }
        return null;
    }

    public efr jt(int n2) {
        dsy dsy2 = this.js(n2);
        if (dsy2 == null) {
            return null;
        }
        if (dsy2 instanceof efr) {
            return (efr)dsy2;
        }
        return null;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        assert (this.jZ != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceAttributeInfo: Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' AttributeCount=");
        stringBuilder.append(this.jZ.length);
        return stringBuilder.toString();
    }
}

