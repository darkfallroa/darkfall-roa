// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cc {
    private int dh = -1;
    private String[] di = null;

    public int aQ() {
        return this.dh;
    }

    public void p(int n2) {
        assert (n2 >= 0);
        this.dh = n2;
    }

    public String[] aR() {
        return this.di;
    }

    public void a(String[] stringArray) {
        assert (stringArray != null);
        this.di = stringArray;
    }

    public boolean b(String[] stringArray) {
        assert (this.di != null);
        if (stringArray == null) {
            return false;
        }
        if (this.di.length != stringArray.length) {
            return false;
        }
        int n2 = this.di.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.di[i2].equalsIgnoreCase(stringArray[i2])) continue;
            return false;
        }
        return true;
    }

    public cc aS() {
        cc cc2 = new cc();
        this.a(cc2);
        return cc2;
    }

    public boolean equals(Object object) {
        cc cc2;
        assert (this.dh >= 0);
        assert (this.di != null);
        return object instanceof cc && (cc2 = (cc)object).aQ() == this.dh && cc2.b(this.di);
    }

    public String[] aT() {
        assert (this.dh >= 0);
        assert (this.di != null);
        String[] stringArray = new String[this.di.length];
        System.arraycopy(this.di, 0, stringArray, 0, this.di.length);
        return stringArray;
    }

    public String toString() {
        assert (this.dh >= 0);
        assert (this.di != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMaterialItem: MaterialID=");
        stringBuilder.append(this.dh);
        stringBuilder.append(" TextureNames=[");
        int n2 = this.di.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.di[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected void a(cc cc2) {
        assert (this.di != null);
        cc2.p(this.dh);
        cc2.a(this.aT());
    }
}

