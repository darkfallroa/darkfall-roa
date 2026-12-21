// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dyt {
    private Map aapa = ner.rzk();
    private Map aapb = ner.rzk();
    private Map aapc = ner.rzk();
    private dyu aapd = null;
    private final List aape = ner.rzj();

    public final void aaa(dyu dyu2) {
        this.aapd = dyu2;
    }

    public SFMessageBase abk(SFMessageBase sFMessageBase) {
        this.aape.clear();
        this.aab(sFMessageBase.ess(), this.aape);
        if (this.aape.size() > 0) {
            int n = this.aape.size();
            for (int i = 0; i < n; ++i) {
                dyr dyr2 = (dyr)this.aape.get(i);
                SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
                if (sFMessageBase2 == null) continue;
                sFMessageBase2.bga(sFMessageBase.ess());
                sFMessageBase2.aal(this.aapd.kev());
                sFMessageBase2.bfa(dyr2.ccb());
                this.aaa(sFMessageBase2);
            }
        }
        return sFMessageBase;
    }

    public SFMessageBase abl(SFMessageBase sFMessageBase) {
        this.aape.clear();
        this.aab(sFMessageBase.aej(), this.aape);
        if (this.aape.size() > 0) {
            int n = this.aape.size();
            for (int i = 0; i < n; ++i) {
                dyr dyr2 = (dyr)this.aape.get(i);
                SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
                if (sFMessageBase2 == null) {
                    return null;
                }
                sFMessageBase2.bga(sFMessageBase.ess());
                sFMessageBase2.aal(this.aapd.kev());
                sFMessageBase2.bfa(dyr2.ccb());
                this.aaa(sFMessageBase2);
            }
        }
        return sFMessageBase;
    }

    public boolean bfe(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.aapc.containsKey(sFGUID);
    }

    public void ade(List list) {
        assert (list != null);
        if (this.aapc.isEmpty()) {
            return;
        }
        Iterator iterator = this.aapc.values().iterator();
        while (iterator.hasNext()) {
            list.add((dyr)iterator.next());
        }
    }

    public void aab(SFGUID sFGUID, List list) {
        assert (sFGUID != null);
        assert (list != null);
        List list2 = (List)this.aapb.get(sFGUID);
        if (list2 != null) {
            int n = list2.size();
            for (int i = 0; i < n; ++i) {
                dyr dyr2 = (dyr)this.aapc.get(list2.get(i));
                list.add(dyr2);
            }
        }
    }

    public dyr bff(SFGUID sFGUID) {
        assert (sFGUID != null);
        return (dyr)this.aapc.get(sFGUID);
    }

    public dyr acj(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.aapa.containsKey(sFGUID) && this.aapb.containsKey(sFGUID2)) {
            List list = (List)this.aapa.get(sFGUID);
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                dyr dyr2 = (dyr)this.aapc.get(list.get(i));
                if (!dyr2.ccc().equals(sFGUID2)) continue;
                return dyr2;
            }
        }
        return null;
    }

    public void aac(SFGUID sFGUID, List list) {
        assert (sFGUID != null);
        assert (list != null);
        List list2 = (List)this.aapa.get(sFGUID);
        if (list2 != null) {
            int n = list2.size();
            for (int i = 0; i < n; ++i) {
                dyr dyr2 = (dyr)this.aapc.get(list2.get(i));
                list.add(dyr2);
            }
        }
    }

    public void adc(SFGUID sFGUID) {
        dyr dyr2;
        int n;
        int n2;
        if (this.aapa.containsKey(sFGUID)) {
            this.aape.clear();
            this.aac(sFGUID, this.aape);
            n2 = this.aape.size();
            for (n = 0; n < n2; ++n) {
                dyr2 = (dyr)this.aape.get(n);
                this.bfg(dyr2.getGUID());
            }
        }
        if (this.aapb.containsKey(sFGUID)) {
            this.aape.clear();
            this.aab(sFGUID, this.aape);
            n2 = this.aape.size();
            for (n = 0; n < n2; ++n) {
                dyr2 = (dyr)this.aape.get(n);
                this.bfg(dyr2.getGUID());
            }
        }
    }

    public void aab(gnk gnk2) {
        switch (gnk2.kor()) {
            case 769: {
                this.aaa((gnj)gnk2);
                break;
            }
            case 771: {
                this.aaa((gnq)gnk2);
                break;
            }
            case 772: {
                this.aaa((gnm)gnk2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void removeRelation(dyr dyr2) {
        this.bfg(dyr2.getGUID());
    }

    protected void addRelation(dyr dyr2) {
        List<SFGUID> list;
        if (dyr2 == null) {
            return;
        }
        if (this.aapc.containsKey(dyr2.getGUID())) {
            return;
        }
        if (this.aapa.containsKey(dyr2.ccb())) {
            list = (List)this.aapa.get(dyr2.ccb());
            if (list.contains(dyr2.getGUID())) {
                return;
            }
            list.add(dyr2.getGUID());
        } else {
            list = ner.rzj();
            list.add(dyr2.getGUID());
            this.aapa.put(dyr2.ccb(), list);
        }
        if (this.aapb.containsKey(dyr2.ccc())) {
            list = (List)this.aapb.get(dyr2.ccc());
            if (list.contains(dyr2.getGUID())) {
                return;
            }
            list.add(dyr2.getGUID());
        } else {
            list = ner.rzj();
            list.add(dyr2.getGUID());
            this.aapb.put(dyr2.ccc(), list);
        }
        this.aapc.put(dyr2.getGUID(), dyr2);
        this.aapd.aag(dyr2);
    }

    private void aac(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        dyr dyr2 = this.aapd.aad(n, sFGUID, sFGUID2, sFGUID3);
        if (dyr2 == null) {
            return;
        }
        this.addRelation(dyr2);
    }

    private void aaa(gnj gnj2) {
        if (gnj2.gyn == null) {
            return;
        }
        if (gnj2.gyn.getOSGUID().equals(this.aapd.kev())) {
            this.aac(gnj2.RelationType, gnj2.RelationGUID, gnj2.gym, gnj2.gyn);
        } else {
            SFGUID sFGUID = gnj2.gyn.getOSGUID();
            gnj2.bfa(sFGUID);
            this.aaa((SFMessageBase)gnj2);
        }
    }

    private void aaa(gnm gnm2) {
        Object object;
        SFGUID sFGUID = gnm2.gym;
        SFGUID sFGUID2 = gnm2.gyn;
        if (sFGUID != null && sFGUID2 == null) {
            this.aape.clear();
            this.aac(sFGUID, this.aape);
        } else if (sFGUID == null && sFGUID2 != null) {
            this.aape.clear();
            this.aab(sFGUID2, this.aape);
        } else if (sFGUID != null && sFGUID2 != null) {
            object = this.acj(sFGUID, sFGUID2);
            if (object != null) {
                this.aape.clear();
                this.aape.add(object);
            }
        } else {
            this.aape.clear();
        }
        object = (gnn)this.aap(773, gnm2.aej(), gnm2.ess());
        if (!this.aape.isEmpty()) {
            ((gnn)object).ajma = this.aape.toArray(new dyr[0]);
        }
        this.aaa((SFMessageBase)object);
    }

    private void aaa(gnq gnq2) {
        dyr dyr2;
        SFGUID sFGUID = gnq2.gym;
        SFGUID sFGUID2 = gnq2.gyn;
        if (sFGUID != null && sFGUID2 == null) {
            this.aape.clear();
            this.aac(sFGUID, this.aape);
            for (int i = 0; i < this.aape.size(); ++i) {
                this.bfg(((dyr)this.aape.get(i)).getGUID());
            }
        } else if (sFGUID == null && sFGUID2 != null) {
            this.aape.clear();
            this.aab(sFGUID2, this.aape);
            for (int i = 0; i < this.aape.size(); ++i) {
                this.bfg(((dyr)this.aape.get(i)).getGUID());
            }
        } else if (sFGUID != null && sFGUID2 != null && (dyr2 = this.acj(sFGUID, sFGUID2)) != null) {
            this.bfg(dyr2.getGUID());
        }
    }

    private void bfg(SFGUID sFGUID) {
        List list;
        dyr dyr2 = (dyr)this.aapc.remove(sFGUID);
        if (dyr2 == null) {
            return;
        }
        if (this.aapa.containsKey(dyr2.ccb()) && (list = (List)this.aapa.get(dyr2.ccb())).contains(dyr2.getGUID())) {
            list.remove(dyr2.getGUID());
        }
        if (this.aapb.containsKey(dyr2.ccc()) && (list = (List)this.aapb.get(dyr2.ccc())).contains(dyr2.getGUID())) {
            list.remove(dyr2.getGUID());
        }
        this.aapd.aah(dyr2);
    }

    private SFMessageBase aap(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.aapd.aap(n, sFGUID, sFGUID2);
    }

    private void aaa(SFMessageBase sFMessageBase) {
        this.aapd.aaa(sFMessageBase);
    }
}

