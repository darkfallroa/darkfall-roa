// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public abstract class gmv
extends gct {
    private List htZ = kvs.Il(1);
    private List hua = kvs.Il(1);
    protected Map hub = kvs.cgz();
    protected Map huc = kvs.cgz();
    private int hud = 14593;
    private int hue = -1;

    public gmv(int n2) {
        super(n2);
    }

    public final List bgl() {
        return this.htZ;
    }

    public final List bgm() {
        return this.hua;
    }

    public final boolean wD(int n2) {
        if (n2 < 160) {
            return false;
        }
        return this.huc.containsKey(n2);
    }

    @Override
    public void a(int n2, int n3, List list) {
        if (this.hue > 0 && this.hue <= n3) {
            return;
        }
        ejp ejp2 = (ejp)this.htZ.get(n2);
        if (ejp2 == null) {
            return;
        }
        int n4 = ejp2.foL.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            all all2;
            int n5;
            fui fui2;
            Integer n6 = (Integer)ejp2.foL.get(i2);
            Integer n7 = (Integer)this.huc.get(n6);
            if (n7 <= n3 || (fui2 = this.wE(n5 = n6.intValue())) == null || (all2 = fui2.cl(n3)) == null) continue;
            list.add(all2);
        }
    }

    @Override
    public void b(int n2, int n3, List list) {
        if (this.hue > 0 && this.hue <= n3) {
            return;
        }
        ejp ejp2 = (ejp)this.hua.get(n2);
        if (ejp2 == null) {
            return;
        }
        int n4 = ejp2.foL.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            all all2;
            int n5;
            fui fui2;
            Integer n6 = (Integer)ejp2.foL.get(i2);
            Integer n7 = (Integer)this.huc.get(n6);
            if (n7 <= n3 || (fui2 = this.wE(n5 = n6.intValue())) == null || (all2 = fui2.cl(n3)) == null) continue;
            list.add(all2);
        }
    }

    protected final void a(fui fui2) {
        assert (fui2 != null);
        assert (fui2.aPj() > 0);
        if (this.hub.containsKey(fui2.aWz())) {
            return;
        }
        if (!this.a(fui2.aWy(), fui2.aPj())) {
            return;
        }
        this.hub.put(fui2.aWz(), fui2);
    }

    protected final boolean d(Integer n2) {
        assert (n2 != null);
        return this.hub.containsKey(n2);
    }

    protected final fui wE(int n2) {
        assert (n2 > 0);
        return (fui)this.hub.get(n2);
    }

    protected final int bgn() {
        return ++this.hud;
    }

    protected final fui b(fui fui2) {
        assert (fui2 != null);
        assert (fui2.aPj() > 0);
        if (!this.hub.containsKey(fui2.aWz())) {
            return null;
        }
        if (!this.b(fui2.aWy(), fui2.aPj())) {
            return null;
        }
        return (fui)this.hub.remove(fui2.aWz());
    }

    protected final void e(Integer n2) {
        assert (n2 != null);
        assert (this.huc.containsKey(n2));
        this.huc.remove(n2);
    }

    @Override
    protected final void tJ(int n2) {
        Integer n3 = new Integer(n2);
        for (fui fui2 : this.hub.values()) {
            this.a(fui2.aWz(), n3);
        }
    }

    protected final void a(Integer n2, Integer n3) {
        assert (n2 != null);
        assert (n3 != null);
        assert (n2 >= 160);
        this.huc.put(n2, n3);
        int n4 = n3;
        if (n4 <= this.hue) {
            return;
        }
        this.hue = n4;
    }

    private boolean a(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n2) {
        assert (this.hdN != null);
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n2 > 0);
        kjw kjw2 = this.hdN.a(sFStateObjectConstants$EventPropertyTypes);
        if (kjw2 != null) {
            int n3 = kjw2.dG;
            if (n3 < 0 || n3 >= this.htZ.size()) {
                return false;
            }
            ejp ejp2 = (ejp)this.htZ.get(n3);
            if (ejp2 == null) {
                return false;
            }
            ejp2.foL.add(n2);
            return true;
        }
        gfa gfa2 = this.hdN.c(sFStateObjectConstants$EventPropertyTypes, n2);
        if (gfa2 != null) {
            int n4 = gfa2.dG;
            if (n4 < 0 || n4 >= this.hua.size()) {
                return false;
            }
            ejp ejp3 = (ejp)this.hua.get(n4);
            if (ejp3 == null) {
                return false;
            }
            ejp3.foL.add(n2);
            return true;
        }
        if (this.hdN.ciP()) {
            return false;
        }
        ejp ejp4 = (ejp)this.htZ.get(0);
        if (ejp4 == null) {
            return false;
        }
        ejp4.foL.add(n2);
        return true;
    }

    private boolean b(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n2) {
        assert (this.hdN != null);
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n2 > 0);
        kjw kjw2 = this.hdN.a(sFStateObjectConstants$EventPropertyTypes);
        if (kjw2 != null) {
            int n3 = kjw2.dG;
            ejp ejp2 = (ejp)this.htZ.get(n3);
            if (ejp2 == null) {
                return false;
            }
            ejp2.foL.remove(new Integer(n2));
            return true;
        }
        gfa gfa2 = this.hdN.c(sFStateObjectConstants$EventPropertyTypes, n2);
        if (gfa2 != null) {
            int n4 = gfa2.dG;
            ejp ejp3 = (ejp)this.hua.get(n4);
            if (ejp3 == null) {
                return false;
            }
            ejp3.foL.remove(new Integer(n2));
            return true;
        }
        if (this.hdN.ciP()) {
            return false;
        }
        ejp ejp4 = (ejp)this.htZ.get(0);
        if (ejp4 == null) {
            return false;
        }
        ejp4.foL.remove(new Integer(n2));
        return true;
    }
}

