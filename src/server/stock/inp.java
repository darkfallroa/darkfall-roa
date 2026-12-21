// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class inp
extends cyw {
    private int lh = -1;

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

    @Override
    public cyw ame() {
        assert (this.lh >= 0);
        assert (this.di != null);
        inp inp2 = new inp();
        inp2.dK(this.lh);
        inp2.p(this.dh);
        inp2.a(this.aT());
        return inp2;
    }

    @Override
    public boolean equals(Object object) {
        inp inp2;
        return object instanceof inp && (inp2 = (inp)object).wc() == this.lh && inp2.aQ() == this.dh && this.b(inp2.aR());
    }

    @Override
    public dzu amf() {
        assert (this.lh >= 0);
        assert (this.dh >= 0);
        if (this.ehN == null) {
            this.ehN = new dzu(this.lh, this.dh);
        }
        return this.ehN;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubsetMaterial: SubsetID=");
        stringBuilder.append(this.lh);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.dh);
        int n2 = this.di.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(" TextureName[");
            stringBuilder.append(i2);
            stringBuilder.append("]='");
            stringBuilder.append(this.di[i2]);
            stringBuilder.append(this.di[i2]);
            if (i2 >= this.di.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }
}

