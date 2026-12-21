// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.structure.SFObeliskAltarStructure;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class bme {
    private SFCityServer kvl = null;
    private ekm MessageDelegator = null;
    private Map kvm = ner.rzk();
    private Map kvn = ner.rzk();
    private Map kvo = ner.rzk();
    private Map cjnu = null;

    public bme(SFCityServer sFCityServer, ekm ekm2) {
        this.kvl = sFCityServer;
        this.MessageDelegator = ekm2;
    }

    public void cleanUp() {
    }

    public void dxj() {
        this.dxk();
    }

    public void aaa(dqd dqd2, List list) {
        List list2 = this.aaa(dqd2.adf(), list);
        if (this.kvm.containsKey(dqd2)) {
            assert (false);
            this.aaa(dqd2);
        }
        this.kvm.put(dqd2, list2);
        Map map2 = ner.rzk();
        int n = list2.size();
        for (int i = 0; i < n; ++i) {
            bbk bbk2 = (bbk)list2.get(i);
            if (!bbk2.coe()) continue;
            this.kvl.aai(bbk2.cdo(), bbk2.cod());
        }
        this.dxk();
    }

    private List aaa(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating, List list) {
        ArrayList<bbk> arrayList = new ArrayList<bbk>();
        if (sFGamelogicInfo$TileRating == null) {
            return arrayList;
        }
        for (bbk bbk2 : list) {
            SFTileRatingConstraint sFTileRatingConstraint = bbk2.cog();
            switch (sFTileRatingConstraint) {
                case None: {
                    arrayList.add(bbk2);
                    nhv.acv("SFCityAttributeBonusManager", "No constraint");
                    break;
                }
                case Lawful: {
                    if (sFGamelogicInfo$TileRating.isLawful()) {
                        arrayList.add(bbk2);
                        nhv.acv("SFCityAttributeBonusManager", "Lawful constraint met");
                        break;
                    }
                    nhv.acv("SFCityAttributeBonusManager", "Lawful constraint not met");
                    break;
                }
                case Lawless: {
                    if (sFGamelogicInfo$TileRating.isLawless()) {
                        arrayList.add(bbk2);
                        nhv.acv("SFCityAttributeBonusManager", "Lawless constraint met");
                        break;
                    }
                    nhv.acv("SFCityAttributeBonusManager", "Lawless constraint not met");
                }
            }
        }
        return arrayList;
    }

    public void aaa(dqd dqd2) {
        List list = (List)this.kvm.remove(dqd2);
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            bbk bbk2 = (bbk)list.get(i);
            if (!bbk2.coe()) continue;
            this.kvl.aah(bbk2.cdo(), bbk2.cod());
        }
        this.dxk();
    }

    private void dxk() {
        Object object;
        Map.Entry entry22;
        this.kvn.clear();
        this.kvo.clear();
        Map map2 = ner.rzk();
        Map map3 = ner.rzk();
        for (Map.Entry entry22 : this.kvm.entrySet()) {
            dqd dqd2 = (dqd)entry22.getKey();
            object = dqd2 != null && dqd2.gwy() != null ? dqd2.gwy().uko() : null;
            int n = object != null && pzk.ulb() != null ? (int)pzk.ulb().abf(this.kvl.getGUID(), (String)object) : -1;
            boolean bl = dqd2 instanceof SFObeliskAltarStructure;
            for (bbk object2 : (List)entry22.getValue()) {
                if (object2.coe()) continue;
                if (object2.cof()) {
                    if (bl) {
                        this.aaa(map3, object2.cdo(), object2.cod());
                        continue;
                    }
                    this.aaa(this.kvo, object2.cdo(), object2.cod());
                    continue;
                }
                this.aaa(this.kvn, object2.cdo(), object2.cod());
                this.aaa(map2, object2.cdo(), n);
            }
        }
        this.abu(map3);
        Object object3 = new int[this.kvo.size()];
        entry22 = (Map.Entry)new float[this.kvo.size()];
        int n = 0;
        for (Map.Entry entry3 : this.kvo.entrySet()) {
            object3[n] = (Integer)entry3.getKey();
            entry22[n] = ((Float)entry3.getValue()).floatValue();
            ++n;
        }
        if (this.kvl.dxf() != null) {
            object = new int[this.kvn.size()];
            float[] fArray = new float[this.kvn.size()];
            int[] nArray = new int[this.kvn.size()];
            n = 0;
            for (Map.Entry entry : this.kvn.entrySet()) {
                object[n] = (Integer)entry.getKey();
                fArray[n] = ((Float)entry.getValue()).floatValue();
                Integer n2 = (Integer)map2.get(entry.getKey());
                nArray[n] = n2 != null ? n2 : -1;
                ++n;
            }
            ewe ewe2 = (ewe)this.MessageDelegator.aap(18699, this.kvl.getGUID(), this.kvl.dxf());
            ewe2.als(this.kvl.getGUID());
            ewe2.abm((int[])object);
            ewe2.aah(fArray);
            ewe2.ccqz = nArray;
            ewe2.abl((int[])object3);
            ewe2.aag((float[])entry22);
            ewe2.ckf(2);
            this.MessageDelegator.abd(ewe2);
        } else if (this.kvl.eaf()) {
            object = (SFGUID)net.bpav.get((Object)this.kvl.eae());
            gmu gmu2 = (gmu)this.MessageDelegator.aap(30986, this.kvl.getGUID(), (SFGUID)object);
            gmu2.nok = (int[])object3;
            gmu2.ajlj = (float[])entry22;
            gmu2.lms = this.kvl.getGUID();
            this.MessageDelegator.abd(gmu2);
        }
    }

    public void vtp() {
        if (this.cjnu != null && !this.cjnu.isEmpty()) {
            this.abu(this.cjnu);
        }
    }

    private void abu(Map map2) {
        this.cjnu = map2;
        if (net.cdvn == null) {
            return;
        }
        int[] nArray = new int[map2.size()];
        float[] fArray = new float[map2.size()];
        int n = 0;
        for (Map.Entry entry : map2.entrySet()) {
            nArray[n] = (Integer)entry.getKey();
            fArray[n] = ((Float)entry.getValue()).floatValue();
            ++n;
        }
        qwp qwp2 = (qwp)this.MessageDelegator.aap(34818, this.kvl.getGUID(), net.cdvn);
        qwp2.lms = this.kvl.getGUID();
        qwp2.lbi = this.kvl.dxa();
        qwp2.nok = nArray;
        qwp2.ajlj = fArray;
        this.MessageDelegator.abd(qwp2);
    }

    private void aaa(Map map2, int n, float f) {
        if (map2.containsKey(n)) {
            if (((Float)map2.get(n)).floatValue() < f) {
                map2.remove(n);
                map2.put(n, Float.valueOf(f));
            }
        } else {
            map2.put(n, Float.valueOf(f));
        }
    }

    private void aaa(Map map2, int n, int n2) {
        if (map2.containsKey(n)) {
            if ((Integer)map2.get(n) < n2) {
                map2.remove(n);
                map2.put(n, n2);
            }
        } else {
            map2.put(n, n2);
        }
    }
}

