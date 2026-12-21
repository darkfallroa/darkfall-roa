// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class nlt
extends nlg {
    private final nlg[] buba;

    protected nlt() {
        this.buba = null;
    }

    public nlt(nlg ... nlgArray) {
        this.buba = new nlg[nlgArray.length];
        for (int i = 0; i < this.buba.length; ++i) {
            this.buba[i] = nlgArray[i];
        }
    }

    public nlt(List list) {
        this.buba = new nlg[list.size()];
        for (int i = 0; i < this.buba.length; ++i) {
            this.buba[i] = (nlg)list.get(i);
        }
    }

    @Override
    public String fjh() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.buba.length; ++i) {
            stringBuilder.append(this.buba[i].fjh());
        }
        return stringBuilder.toString();
    }

    public boolean aaa(nlt nlt2) {
        if (this.buba.length != nlt2.buba.length) {
            return false;
        }
        for (int i = 0; i < this.buba.length; ++i) {
            if (this.buba[i].aal(nlt2.buba[i])) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        assert (false);
        if (object instanceof nlt) {
            return this.aaa((nlt)object);
        }
        return super.equals(object);
    }

    public final int aab(nlt nlt2) {
        int n = Math.min(this.buba.length, nlt2.buba.length);
        for (int i = 0; i < n; ++i) {
            int n2 = this.buba[i].aak(nlt2.buba[i]);
            if (n2 == 0) continue;
            return n2;
        }
        return this.buba.length - nlt2.buba.length;
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nlt) {
            return this.aab((nlt)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

