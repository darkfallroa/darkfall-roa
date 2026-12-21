// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cyw {
    protected int dh = 0;
    protected String[] di = null;
    protected dzu ehN = null;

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
        this.di = stringArray;
    }

    public boolean b(String[] stringArray) {
        assert (this.di != null);
        assert (stringArray != null);
        if (this.di.length != stringArray.length) {
            return false;
        }
        for (int i2 = 0; i2 < this.di.length; ++i2) {
            if (this.di[i2].equalsIgnoreCase(stringArray[i2])) continue;
            return false;
        }
        return true;
    }

    public cyw ame() {
        assert (this.di != null);
        cyw cyw2 = new cyw();
        cyw2.p(this.dh);
        cyw2.a(this.aT());
        return cyw2;
    }

    public boolean equals(Object object) {
        cyw cyw2;
        return object instanceof cyw && (cyw2 = (cyw)object).aQ() == this.dh && this.b(cyw2.aR());
    }

    public dzu amf() {
        assert (this.dh >= 0);
        if (this.ehN == null) {
            this.ehN = new dzu(this.dh);
        }
        return this.ehN;
    }

    public String[] aT() {
        assert (this.di != null);
        String[] stringArray = new String[this.di.length];
        System.arraycopy(this.di, 0, stringArray, 0, this.di.length);
        return stringArray;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubsetMaterial: MaterialID=" + this.dh);
        for (int i2 = 0; i2 < this.di.length; ++i2) {
            stringBuilder.append(" TextureName[" + i2 + "]='" + this.di[i2] + "'");
            if (i2 >= this.di.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }
}

