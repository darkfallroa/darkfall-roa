// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzc
extends dyw {
    private int gpt = -1;

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    @Override
    public dyw kew() {
        assert (this.gpt >= 0);
        assert (this.qnu != null);
        dzc dzc2 = new dzc();
        dzc2.alc(this.gpt);
        dzc2.bgu(this.qnt);
        dzc2.aar(this.grd());
        return dzc2;
    }

    @Override
    public boolean equals(Object object) {
        dzc dzc2;
        return object instanceof dzc && (dzc2 = (dzc)object).grl() == this.gpt && dzc2.gra() == this.qnt && this.aas(dzc2.grb());
    }

    @Override
    public dyx kex() {
        assert (this.gpt >= 0);
        assert (this.qnt >= 0);
        if (this.aaqj == null) {
            this.aaqj = new dyx(this.gpt, this.qnt);
        }
        return this.aaqj;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubsetMaterial: SubsetID=");
        stringBuilder.append(this.gpt);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.qnt);
        int n = this.qnu.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append(" TextureName[");
            stringBuilder.append(i);
            stringBuilder.append("]='");
            stringBuilder.append(this.qnu[i]);
            stringBuilder.append(this.qnu[i]);
            if (i >= this.qnu.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }
}

