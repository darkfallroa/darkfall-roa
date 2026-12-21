// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class cfc {
    private Map dCe = kvs.cgz();
    private bry dCf;

    public List aa(int n2, int n3) {
        Map map2 = (Map)this.dCe.get(n2);
        if (map2 == null) {
            return null;
        }
        bsy bsy2 = (bsy)map2.get(n3);
        if (bsy2 == null) {
            return null;
        }
        return bsy2.VS();
    }

    public bsy ab(int n2, int n3) {
        Map map2 = (Map)this.dCe.get(n2);
        if (map2 == null) {
            return null;
        }
        bsy bsy2 = (bsy)map2.get(n3);
        if (bsy2 == null) {
            return null;
        }
        return bsy2;
    }

    public boolean lj(int n2) {
        return this.dCe.containsKey(n2);
    }

    public boolean ac(int n2, int n3) {
        Map map2 = (Map)this.dCe.get(n2);
        if (map2 == null) {
            return false;
        }
        bsy bsy2 = (bsy)map2.get(n3);
        if (bsy2 == null) {
            return false;
        }
        assert (bsy2.br() == n3);
        return true;
    }

    public void a(int n2, bsy bsy2) {
        assert (bsy2 != null);
        Map map2 = (Map)this.dCe.get(n2);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.dCe.put(n2, map2);
        }
        map2.put(bsy2.br(), bsy2);
    }

    public final boolean lk(int n2) {
        return this.dCf.ja(n2);
    }

    public final int jb(int n2) {
        return this.dCf.jb(n2);
    }

    public int ll(int n2) {
        return this.dCf.jc(n2);
    }

    public final bry ade() {
        return this.dCf;
    }

    public final void a(bry bry2) {
        this.dCf = bry2;
    }
}

