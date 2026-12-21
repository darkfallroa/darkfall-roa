// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ft
implements Comparable {
    public int ResourceType = 0;
    public int jW = 0;
    public boolean jX = false;
    public int jY = 0;
    public dsy[] jZ = null;
    public int ka = 0;

    public int compareTo(Object object) {
        if (object instanceof ft) {
            ft ft2 = (ft)object;
            if (this.jY < ft2.jY) {
                return -1;
            }
            if (this.jY > ft2.jY) {
                return 1;
            }
            return this.getResourceName().compareTo(ft2.getResourceName());
        }
        dkh.c(5, "SFEquipmentItem", "compareTo() Invalid object: " + object.getClass().getName());
        assert (false);
        return 1;
    }

    public ft ef() {
        ft ft2 = new ft();
        ft2.ResourceType = this.ResourceType;
        ft2.jW = this.jW;
        ft2.jX = this.jX;
        ft2.jY = this.jY;
        if (this.jZ != null) {
            dsy[] dsyArray = new dsy[this.jZ.length];
            int n2 = this.jZ.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                dsyArray[i2] = this.jZ[i2].FE();
            }
            ft2.jZ = dsyArray;
        }
        return ft2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  ");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("  ");
        stringBuilder.append(this.jW);
        if (this.jX) {
            stringBuilder.append("   (attached)");
        }
        stringBuilder.append("  ");
        stringBuilder.append(this.jY);
        return stringBuilder.toString();
    }
}

