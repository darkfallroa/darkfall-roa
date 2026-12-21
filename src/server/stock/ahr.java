// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ahr {
    private Class ObjectClass;
    private String Name;
    private ezp[] eH;
    private int[] axH;
    private ahr axI;

    public ahr(Class clazz, ahr ahr2, String string, ezp[] ezpArray, int[] nArray) {
        assert (ezpArray != null);
        ahr.a(string, ezpArray, ahr2 == null ? 0 : ahr2.getPropertyCount());
        assert (nArray == null || nArray.length == ezpArray.length + (ahr2 == null ? 0 : ahr2.getPropertyCount()));
        this.ObjectClass = clazz;
        this.axI = ahr2;
        this.Name = string;
        this.eH = ezpArray;
        this.axH = nArray;
    }

    public cz wf() {
        try {
            return (cz)this.ObjectClass.newInstance();
        }
        catch (Exception exception) {
            return new cz(this);
        }
    }

    public final String getName() {
        return this.Name;
    }

    public boolean a(ahr ahr2) {
        if (ahr2 == this) {
            return true;
        }
        if (this.axI == null) {
            return false;
        }
        return this.axI.a(ahr2);
    }

    public final int getPropertyCount() {
        int n2 = this.eH.length;
        if (this.axI != null) {
            n2 += this.axI.getPropertyCount();
        }
        return n2;
    }

    public final ezp dM(int n2) {
        int n3 = n2;
        if (this.axI != null && (n3 -= this.axI.getPropertyCount()) < 0) {
            return this.axI.dM(n2);
        }
        return this.eH[n3];
    }

    public final int bX(String string) {
        int n2 = this.getPropertyCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!string.equalsIgnoreCase(this.dM(i2).getPropertyName())) continue;
            return i2;
        }
        return -1;
    }

    public final int[] wg() {
        return this.axH;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SFLogicObjectGenericClass: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append("Name=");
        stringBuilder.append(this.Name);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static void a(String string, ezp[] ezpArray, int n2) {
        for (int i2 = 0; i2 < ezpArray.length; ++i2) {
            assert (ezpArray[i2].Br() == i2 + n2) : "object: '" + string + "' " + "property: '" + ezpArray[i2].getPropertyName() + "' " + "found ID: " + ezpArray[i2].Br() + " " + "expected ID: " + i2;
            assert (ezpArray[i2].getPropertyName().length() > 0) : string + " " + i2 + " " + ezpArray[i2].getPropertyName();
            assert (ezpArray[i2].getPropertyName().indexOf(32) == -1) : string + " " + i2 + " " + ezpArray[i2].getPropertyName();
            for (int i3 = 0; i3 < i2; ++i3) {
                assert (!ezpArray[i3].getPropertyName().equalsIgnoreCase(ezpArray[i2].getPropertyName())) : string + " " + i3 + " " + ezpArray[i3].getPropertyName() + " " + i2 + " " + ezpArray[i2].getPropertyName();
            }
        }
    }
}

