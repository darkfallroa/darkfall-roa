// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bsz {
    private Map cOW = kvs.cgz();
    private Map cOX = kvs.cgz();
    private Map cOY = kvs.cgz();
    private ato cOZ = null;
    private final List cPa = kvs.cgy();

    public final void a(ato ato2) {
        this.cOZ = ato2;
    }

    public SFMessageBase r(SFMessageBase sFMessageBase) {
        this.cPa.clear();
        this.a(sFMessageBase.alC(), this.cPa);
        if (this.cPa.size() > 0) {
            int n2 = this.cPa.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                abg abg2 = (abg)this.cPa.get(i2);
                SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
                if (sFMessageBase2 == null) continue;
                sFMessageBase2.lF(sFMessageBase.alC());
                sFMessageBase2.l(this.cOZ.DV());
                sFMessageBase2.hD(abg2.rG());
                this.a(sFMessageBase2);
            }
        }
        return sFMessageBase;
    }

    public SFMessageBase s(SFMessageBase sFMessageBase) {
        this.cPa.clear();
        this.a(sFMessageBase.cC(), this.cPa);
        if (this.cPa.size() > 0) {
            int n2 = this.cPa.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                abg abg2 = (abg)this.cPa.get(i2);
                SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
                if (sFMessageBase2 == null) {
                    return null;
                }
                sFMessageBase2.lF(sFMessageBase.alC());
                sFMessageBase2.l(this.cOZ.DV());
                sFMessageBase2.hD(abg2.rG());
                this.a(sFMessageBase2);
            }
        }
        return sFMessageBase;
    }

    public boolean dG(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.cOY.containsKey(sFGUID);
    }

    public void Q(List list) {
        assert (list != null);
        if (this.cOY.isEmpty()) {
            return;
        }
        Iterator iterator = this.cOY.values().iterator();
        while (iterator.hasNext()) {
            list.add(iterator.next());
        }
    }

    public void a(SFGUID sFGUID, List list) {
        assert (sFGUID != null);
        assert (list != null);
        List list2 = (List)this.cOX.get(sFGUID);
        if (list2 != null) {
            int n2 = list2.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                abg abg2 = (abg)this.cOY.get(list2.get(i2));
                list.add(abg2);
            }
        }
    }

    public abg dH(SFGUID sFGUID) {
        assert (sFGUID != null);
        return (abg)this.cOY.get(sFGUID);
    }

    public abg r(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.cOW.containsKey(sFGUID) && this.cOX.containsKey(sFGUID2)) {
            List list = (List)this.cOW.get(sFGUID);
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                abg abg2 = (abg)this.cOY.get(list.get(i2));
                if (!abg2.rH().equals(sFGUID2)) continue;
                return abg2;
            }
        }
        return null;
    }

    public void b(SFGUID sFGUID, List list) {
        assert (sFGUID != null);
        assert (list != null);
        List list2 = (List)this.cOW.get(sFGUID);
        if (list2 != null) {
            int n2 = list2.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                abg abg2 = (abg)this.cOY.get(list2.get(i2));
                list.add(abg2);
            }
        }
    }

    public void dI(SFGUID sFGUID) {
        abg abg2;
        int n2;
        int n3;
        if (this.cOW.containsKey(sFGUID)) {
            this.cPa.clear();
            this.b(sFGUID, this.cPa);
            n3 = this.cPa.size();
            for (n2 = 0; n2 < n3; ++n2) {
                abg2 = (abg)this.cPa.get(n2);
                this.dJ(abg2.getGUID());
            }
        }
        if (this.cOX.containsKey(sFGUID)) {
            this.cPa.clear();
            this.a(sFGUID, this.cPa);
            n3 = this.cPa.size();
            for (n2 = 0; n2 < n3; ++n2) {
                abg2 = (abg)this.cPa.get(n2);
                this.dJ(abg2.getGUID());
            }
        }
    }

    public void d(blv blv2) {
        switch (blv2.caC()) {
            case 769: {
                this.a((das)blv2);
                break;
            }
            case 771: {
                this.a((fzd)blv2);
                break;
            }
            case 772: {
                this.a((eiy)blv2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void removeRelation(abg abg2) {
        this.dJ(abg2.getGUID());
    }

    protected void addRelation(abg abg2) {
        List<SFGUID> list;
        if (abg2 == null) {
            return;
        }
        if (this.cOY.containsKey(abg2.getGUID())) {
            return;
        }
        if (this.cOW.containsKey(abg2.rG())) {
            list = (List)this.cOW.get(abg2.rG());
            if (list.contains(abg2.getGUID())) {
                return;
            }
            list.add(abg2.getGUID());
        } else {
            list = kvs.cgy();
            list.add(abg2.getGUID());
            this.cOW.put(abg2.rG(), list);
        }
        if (this.cOX.containsKey(abg2.rH())) {
            list = (List)this.cOX.get(abg2.rH());
            if (list.contains(abg2.getGUID())) {
                return;
            }
            list.add(abg2.getGUID());
        } else {
            list = kvs.cgy();
            list.add(abg2.getGUID());
            this.cOX.put(abg2.rH(), list);
        }
        this.cOY.put(abg2.getGUID(), abg2);
        this.cOZ.d(abg2);
    }

    private void b(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        abg abg2 = this.cOZ.a(n2, sFGUID, sFGUID2, sFGUID3);
        if (abg2 == null) {
            return;
        }
        this.addRelation(abg2);
    }

    private void a(das das2) {
        if (das2.wd == null) {
            return;
        }
        if (das2.wd.getOSGUID().equals(this.cOZ.DV())) {
            this.b(das2.RelationType, das2.RelationGUID, das2.wc, das2.wd);
        } else {
            SFGUID sFGUID = das2.wd.getOSGUID();
            das2.hD(sFGUID);
            this.a((SFMessageBase)das2);
        }
    }

    private void a(eiy eiy2) {
        Object object;
        SFGUID sFGUID = eiy2.wc;
        SFGUID sFGUID2 = eiy2.wd;
        if (sFGUID != null && sFGUID2 == null) {
            this.cPa.clear();
            this.b(sFGUID, this.cPa);
        } else if (sFGUID == null && sFGUID2 != null) {
            this.cPa.clear();
            this.a(sFGUID2, this.cPa);
        } else if (sFGUID != null && sFGUID2 != null) {
            object = this.r(sFGUID, sFGUID2);
            if (object != null) {
                this.cPa.clear();
                this.cPa.add(object);
            }
        } else {
            this.cPa.clear();
        }
        object = (uv)this.a(773, eiy2.cC(), eiy2.alC());
        if (!this.cPa.isEmpty()) {
            ((uv)object).Tb = this.cPa.toArray(new abg[0]);
        }
        this.a((SFMessageBase)object);
    }

    private void a(fzd fzd2) {
        abg abg2;
        SFGUID sFGUID = fzd2.wc;
        SFGUID sFGUID2 = fzd2.wd;
        if (sFGUID != null && sFGUID2 == null) {
            this.cPa.clear();
            this.b(sFGUID, this.cPa);
            for (int i2 = 0; i2 < this.cPa.size(); ++i2) {
                this.dJ(((abg)this.cPa.get(i2)).getGUID());
            }
        } else if (sFGUID == null && sFGUID2 != null) {
            this.cPa.clear();
            this.a(sFGUID2, this.cPa);
            for (int i3 = 0; i3 < this.cPa.size(); ++i3) {
                this.dJ(((abg)this.cPa.get(i3)).getGUID());
            }
        } else if (sFGUID != null && sFGUID2 != null && (abg2 = this.r(sFGUID, sFGUID2)) != null) {
            this.dJ(abg2.getGUID());
        }
    }

    private void dJ(SFGUID sFGUID) {
        List list;
        abg abg2 = (abg)this.cOY.remove(sFGUID);
        if (abg2 == null) {
            return;
        }
        if (this.cOW.containsKey(abg2.rG()) && (list = (List)this.cOW.get(abg2.rG())).contains(abg2.getGUID())) {
            list.remove(abg2.getGUID());
        }
        if (this.cOX.containsKey(abg2.rH()) && (list = (List)this.cOX.get(abg2.rH())).contains(abg2.getGUID())) {
            list.remove(abg2.getGUID());
        }
        this.cOZ.e(abg2);
    }

    private SFMessageBase a(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.cOZ.a(n2, sFGUID, sFGUID2);
    }

    private void a(SFMessageBase sFMessageBase) {
        this.cOZ.a(sFMessageBase);
    }
}

