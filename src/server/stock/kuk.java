// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class kuk
extends hbe {
    private final hbe[] kKW;

    protected kuk() {
        this.kKW = null;
    }

    public kuk(hbe ... hbeArray) {
        this.kKW = new hbe[hbeArray.length];
        for (int i2 = 0; i2 < this.kKW.length; ++i2) {
            this.kKW[i2] = hbeArray[i2];
        }
    }

    public kuk(List list) {
        this.kKW = new hbe[list.size()];
        for (int i2 = 0; i2 < this.kKW.length; ++i2) {
            this.kKW[i2] = (hbe)list.get(i2);
        }
    }

    @Override
    public String h() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < this.kKW.length; ++i2) {
            stringBuilder.append(this.kKW[i2].h());
        }
        return stringBuilder.toString();
    }

    public boolean a(kuk kuk2) {
        if (this.kKW.length != kuk2.kKW.length) {
            return false;
        }
        for (int i2 = 0; i2 < this.kKW.length; ++i2) {
            if (this.kKW[i2].k(kuk2.kKW[i2])) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        assert (false);
        if (object instanceof kuk) {
            return this.a((kuk)object);
        }
        return super.equals(object);
    }

    public final int b(kuk kuk2) {
        int n2 = Math.min(this.kKW.length, kuk2.kKW.length);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = this.kKW[i2].j(kuk2.kKW[i2]);
            if (n3 == 0) continue;
            return n3;
        }
        return this.kKW.length - kuk2.kKW.length;
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof kuk) {
            return this.b((kuk)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

