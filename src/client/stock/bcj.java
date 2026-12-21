// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

class bcj
extends bcf {
    private final Set idu = ner.rzl();
    private final Set idv = ner.rzl();
    private SFGUID esz;
    private final Set idw = ner.rzl();
    private final Map idx = ner.rzk();
    private final SFVector3 idy = new SFVector3();

    protected bcj(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, SFPhysicalObject sFPhysicalObject) {
        super(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
        this.idg = false;
    }

    @Override
    public boolean aag(Set set2) {
        this.cqv();
        return this.idu.addAll(set2);
    }

    @Override
    public boolean aah(Set set2) {
        this.cqv();
        return this.idv.addAll(set2);
    }

    @Override
    public boolean aai(Set set2) {
        this.cqv();
        return this.idw.addAll(set2);
    }

    @Override
    public boolean aja(SFGUID sFGUID) {
        this.cqv();
        return this.idu.add(sFGUID);
    }

    @Override
    public boolean ajb(SFGUID sFGUID) {
        this.cqv();
        return this.idv.add(sFGUID);
    }

    @Override
    public boolean ajc(SFGUID sFGUID) {
        this.cqv();
        return this.idw.add(sFGUID);
    }

    @Override
    public void cra() {
        this.cqv();
        this.idu.clear();
    }

    @Override
    public void crb() {
        this.cqv();
        this.idv.clear();
    }

    @Override
    public void crc() {
        this.cqv();
        this.idw.clear();
    }

    @Override
    public SFGUID auz() {
        return this.esz;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            return;
        }
        switch (sFResponseBase.roa()) {
            case 4870: {
                this.aaa((mro)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public boolean ajd(SFGUID sFGUID) {
        this.cqv();
        return this.idu.remove(sFGUID);
    }

    @Override
    public boolean aje(SFGUID sFGUID) {
        this.cqv();
        return this.idv.remove(sFGUID);
    }

    @Override
    public boolean ajf(SFGUID sFGUID) {
        this.cqv();
        return this.idw.remove(sFGUID);
    }

    @Override
    public void ahp(SFGUID sFGUID) {
        this.cqv();
        this.esz = sFGUID;
        if (this.esz == null) {
            this.aaa(SFGuardTowerKOSPolicy.NeverAttack);
        }
    }

    @Override
    public void aaa(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.cqv();
        this.idh = sFGuardTowerKOSPolicy;
    }

    @Override
    public void afx(boolean bl) {
    }

    @Override
    public void aaa(bge bge2) {
        if (bge2 instanceof bft) {
            bft bft2 = (bft)bge2;
            if (bft2.dld()) {
                this.ida.remove(bft2.dkn());
            } else {
                this.ida.add(bft2.dkn());
            }
            return;
        }
        if (bge2 instanceof bfr) {
            bfr bfr2 = (bfr)bge2;
            SFGUID sFGUID = bfr2.dkn();
            bgk bgk2 = (bgk)this.idf.get(sFGUID);
            if (bfr2.isGM()) {
                this.aaa(bfr2.dkn(), bgk2);
                return;
            }
            if (this.idb.contains(bfr2.boo())) {
                this.aab(bfr2.dkn(), bgk2);
                return;
            }
            if (this.esz != null && this.esz.equals(bfr2.auz())) {
                this.aaa(bfr2.dkn(), bgk2);
                return;
            }
            if (this.idv.contains(bfr2.auz())) {
                this.aaa(bfr2.dkn(), bgk2);
                return;
            }
            if (this.idu.contains(bfr2.boo())) {
                this.aaa(bfr2.dkn(), bgk2);
                return;
            }
            if (this.idw.contains(bfr2.auz())) {
                this.aab(bfr2.dkn(), bgk2);
                return;
            }
            switch (this.idh) {
                case KillAllButAllies: {
                    this.aab(bfr2.dkn(), bgk2);
                    return;
                }
            }
        }
    }

    private void aaa(SFGUID sFGUID, bgk bgk2) {
        if (this.ida.contains(sFGUID)) {
            this.ida.remove(sFGUID);
            if (bgk2 != null) {
                bgk2.doa();
                bgk2.dqd();
            }
        }
    }

    private void aab(SFGUID sFGUID, bgk bgk2) {
        if (!this.ida.contains(sFGUID)) {
            this.ida.add(sFGUID);
            if (bgk2 != null) {
                bgk2.dqc();
                bgk2.dnz();
            }
        }
    }

    private void aaa(mro mro2) {
        neu[] neuArray = mro2.roh();
        this.idi.clear();
        Map map2 = ner.rzk();
        for (SFGUID sFGUID : this.ida) {
            map2.put(sFGUID, false);
        }
        this.idi.putAll(map2);
        for (neu neu2 : neuArray) {
            SFGUID sFGUID;
            if (this.idx.isEmpty()) break;
            if (neu2.njy.getNodeID() == net.boys.getNodeID()) {
                sFGUID = (SFGUID)this.idx.remove(neu2.bpgz);
                if (sFGUID == null) continue;
                this.idi.remove(sFGUID);
                continue;
            }
            if (SFDarkfallConfig.sah() && neu2.njy.getNodeID() != 3 || neu2.njy.equals(this.idc) || neu2.njy.equals(this.idx.get(neu2.bpgz)) || SFGamelogicInfo.sby().adz(neu2.ResourceType, SFResourceConstants.ucl) || (sFGUID = (SFGUID)this.idx.remove(neu2.bpgz)) == null) continue;
            this.idi.remove(sFGUID);
        }
        this.idx.clear();
    }

    @Override
    protected void cqt() {
        Object object2;
        int n = this.ida.size();
        if (n <= 0) {
            return;
        }
        ArrayList arrayList = ner.dwb(n);
        int n2 = 0;
        for (Object object2 : this.ida) {
            bgn bgn2 = (bgn)this.idf.get(object2);
            if (bgn2 == null) continue;
            ngy ngy2 = new ngy();
            float f = bgn2.aai(this.ide, this.idy);
            if (f < 0.0f) {
                return;
            }
            ngy2.Length = f;
            float f2 = this.idy.length();
            if (nfu.abs(f2, 0.0f)) continue;
            this.idy.x /= f2;
            this.idy.y /= f2;
            this.idy.z /= f2;
            ngy2.Direction = this.idy.createCopy();
            ngy2.avv = this.ide;
            arrayList.add(ngy2);
            this.idx.put(n2++, object2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ngy[] ngyArray = new ngy[arrayList.size()];
        arrayList.toArray(ngyArray);
        object2 = (mhq)this.MessageDelegator.aae(2823);
        int n3 = 30;
        ((mhq)object2).aaa(ngyArray);
        ((mhq)object2).dpp(30);
        ((mfr)object2).blu(this.GUID);
        ((mhj)object2).dpl(0);
        ((mhq)object2).aay(new SFGUID[0]);
        this.MessageDelegator.aaa((mfr)object2);
    }
}

