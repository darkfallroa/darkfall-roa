// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cpi {
    private int qnt = -1;
    private String[] qnu = null;

    public int gra() {
        return this.qnt;
    }

    public void bgu(int n) {
        assert (n >= 0);
        this.qnt = n;
    }

    public String[] grb() {
        return this.qnu;
    }

    public void aar(String[] stringArray) {
        assert (stringArray != null);
        this.qnu = stringArray;
    }

    public boolean aas(String[] stringArray) {
        assert (this.qnu != null);
        if (stringArray == null) {
            return false;
        }
        if (this.qnu.length != stringArray.length) {
            return false;
        }
        int n = this.qnu.length;
        for (int i = 0; i < n; ++i) {
            if (this.qnu[i].equalsIgnoreCase(stringArray[i])) continue;
            return false;
        }
        return true;
    }

    public cpi grc() {
        cpi cpi2 = new cpi();
        this.aaa(cpi2);
        return cpi2;
    }

    public boolean equals(Object object) {
        cpi cpi2;
        assert (this.qnt >= 0);
        assert (this.qnu != null);
        return object instanceof cpi && (cpi2 = (cpi)object).gra() == this.qnt && cpi2.aas(this.qnu);
    }

    public String[] grd() {
        assert (this.qnt >= 0);
        assert (this.qnu != null);
        String[] stringArray = new String[this.qnu.length];
        System.arraycopy(this.qnu, 0, stringArray, 0, this.qnu.length);
        return stringArray;
    }

    public String toString() {
        assert (this.qnt >= 0);
        assert (this.qnu != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMaterialItem: MaterialID=");
        stringBuilder.append(this.qnt);
        stringBuilder.append(" TextureNames=[");
        int n = this.qnu.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.qnu[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected void aaa(cpi cpi2) {
        assert (this.qnu != null);
        cpi2.bgu(this.qnt);
        cpi2.aar(this.grd());
    }
}

