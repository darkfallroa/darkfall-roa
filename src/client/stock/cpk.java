// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class cpk {
    private int gpt = 0;
    private cpj[] qod = null;

    public final int gru() {
        return this.gpt;
    }

    public final void bgy(int n) {
        this.gpt = n;
    }

    public final cpj[] grv() {
        return this.qod;
    }

    public final void aab(cpj[] cpjArray) {
        this.qod = cpjArray;
    }

    public boolean equals(Object object) {
        assert (this.qod != null);
        if (object instanceof cpk) {
            cpk cpk2 = (cpk)object;
            if (this.gpt != cpk2.gru()) {
                return false;
            }
            if (this.qod.length != cpk2.grv().length) {
                return false;
            }
            SFGUID sFGUID = this.qod[0].gri().GUID;
            SFGUID sFGUID2 = cpk2.grv()[0].gri().GUID;
            assert (sFGUID != null);
            assert (sFGUID2 != null);
            return sFGUID.equals(sFGUID2);
        }
        assert (false);
        return false;
    }

    public void reset() {
        this.gpt = 0;
        this.qod = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": SubsetID=");
        stringBuilder.append(this.gpt);
        stringBuilder.append(" MaterialShaderCount=");
        if (this.qod == null) {
            stringBuilder.append("0");
        } else {
            stringBuilder.append(this.qod.length);
        }
        return stringBuilder.toString();
    }

    public final boolean aac(cpj cpj2) {
        if (this.qod == null) {
            return false;
        }
        if (cpj2 == null) {
            return false;
        }
        int n = this.qod.length;
        for (int i = 0; i < n; ++i) {
            if (this.qod[i].gra() != cpj2.gra()) continue;
            cpj cpj3 = this.qod[i];
            this.qod[i] = cpj2;
            return true;
        }
        return false;
    }

    public final cpb grw() {
        assert (this.qod != null);
        assert (this.qod.length > 0);
        cpb cpb2 = this.qod[0].gri();
        assert (cpb2 != null);
        return cpb2;
    }

    public final cpj bgz(int n) {
        assert (this.qod != null);
        if (n < 0) {
            return null;
        }
        int n2 = this.qod.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qod[i].gra() != n) continue;
            return this.qod[i];
        }
        return null;
    }

    public final String bha(int n) {
        assert (this.qod != null);
        assert (n >= 0);
        if (this.qod[0].grg().gty()) {
            return this.qod[0].grg().gtz();
        }
        int n2 = this.qod.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qod[i].gra() != n) continue;
            return this.qod[i].grg().gtz();
        }
        return null;
    }
}

