// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyw {
    protected int qnt = 0;
    protected String[] qnu = null;
    protected dyx aaqj = null;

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
        this.qnu = stringArray;
    }

    public boolean aas(String[] stringArray) {
        assert (this.qnu != null);
        assert (stringArray != null);
        if (this.qnu.length != stringArray.length) {
            return false;
        }
        for (int i = 0; i < this.qnu.length; ++i) {
            if (this.qnu[i].equalsIgnoreCase(stringArray[i])) continue;
            return false;
        }
        return true;
    }

    public dyw kew() {
        assert (this.qnu != null);
        dyw dyw2 = new dyw();
        dyw2.bgu(this.qnt);
        dyw2.aar(this.grd());
        return dyw2;
    }

    public boolean equals(Object object) {
        dyw dyw2;
        return object instanceof dyw && (dyw2 = (dyw)object).gra() == this.qnt && this.aas(dyw2.grb());
    }

    public dyx kex() {
        assert (this.qnt >= 0);
        if (this.aaqj == null) {
            this.aaqj = new dyx(this.qnt);
        }
        return this.aaqj;
    }

    public String[] grd() {
        assert (this.qnu != null);
        String[] stringArray = new String[this.qnu.length];
        System.arraycopy(this.qnu, 0, stringArray, 0, this.qnu.length);
        return stringArray;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubsetMaterial: MaterialID=" + this.qnt);
        for (int i = 0; i < this.qnu.length; ++i) {
            stringBuilder.append(" TextureName[" + i + "]='" + this.qnu[i] + "'");
            if (i >= this.qnu.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }
}

