// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class cvz {
    private Map rzk = ner.rzk();
    private cwa rzl;

    public List adm(int n, int n2) {
        Map map2 = (Map)this.rzk.get(n);
        if (map2 == null) {
            return null;
        }
        cvy cvy2 = (cvy)map2.get(n2);
        if (cvy2 == null) {
            return null;
        }
        return cvy2.hkd();
    }

    public cvy adn(int n, int n2) {
        Map map2 = (Map)this.rzk.get(n);
        if (map2 == null) {
            return null;
        }
        cvy cvy2 = (cvy)map2.get(n2);
        if (cvy2 == null) {
            return null;
        }
        return cvy2;
    }

    public boolean bkn(int n) {
        return this.rzk.containsKey(n);
    }

    public boolean ado(int n, int n2) {
        Map map2 = (Map)this.rzk.get(n);
        if (map2 == null) {
            return false;
        }
        cvy cvy2 = (cvy)map2.get(n2);
        if (cvy2 == null) {
            return false;
        }
        assert (cvy2.hka() == n2);
        return true;
    }

    public void aaa(int n, cvy cvy2) {
        assert (cvy2 != null);
        Map map2 = (Map)this.rzk.get(n);
        if (map2 == null) {
            map2 = ner.rzk();
            this.rzk.put(n, map2);
        }
        map2.put(cvy2.hka(), cvy2);
    }

    public final boolean bko(int n) {
        return this.rzl.bkr(n);
    }

    public final int bkp(int n) {
        return this.rzl.bkp(n);
    }

    public int bkq(int n) {
        return this.rzl.bks(n);
    }

    public final cwa hke() {
        return this.rzl;
    }

    public final void aaa(cwa cwa2) {
        this.rzl = cwa2;
    }
}

