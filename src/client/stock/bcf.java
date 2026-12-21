// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class bcf
extends cgf
implements bci,
bgf,
cgj {
    private static boolean icn = true;
    private static final float ico = (float)SFAIConstants.aaf(1.0, 2.0);
    protected static final int icp = 1;
    protected static final int icq = 0;
    private final Map icr = ner.rzk();
    private bgg ics;
    private boolean ict;
    private SFGUID icu = null;
    private SFGUID dhk = null;
    private boolean icv;
    private boolean icw;
    private final rey cmfz = new rey();
    private float svb = 0.0f;
    protected boolean icx = false;
    protected double icy;
    protected final SFAIGuardTowerInfo icz;
    protected final Set ida = ner.rzl();
    protected final Set idb = ner.rzl();
    protected final SFGUID idc;
    protected final SFPhysicalObject idd;
    protected final SFVector3 ide;
    protected final Map idf = ner.rzk();
    protected boolean idg = true;
    protected SFGuardTowerKOSPolicy idh = SFGuardTowerKOSPolicy.KillOnlyEnemies;
    protected Map idi = ner.rzk();
    protected Set idj = ner.rzl();
    protected Set idk = ner.rzl();
    protected static Set idl = ner.rzl();
    protected static Set idm = ner.rzl();
    protected static Set idn = ner.rzl();

    public static final void afu(boolean bl) {
        icn = bl;
    }

    protected bcf(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, SFPhysicalObject sFPhysicalObject) {
        int n;
        this.ide = sFVector3;
        this.idd = sFPhysicalObject;
        this.icz = sFAIGuardTowerInfo;
        this.idc = this.idd.gwd();
        this.ObjectType = 103;
        if (idm.isEmpty()) {
            for (n = 0; n < bmc.kve.length; ++n) {
                idm.add(bmc.kve[n].toLowerCase());
            }
        }
        if (idl.isEmpty()) {
            for (n = 0; n < bmc.kvd.length; ++n) {
                idl.add(bmc.kvd[n].toLowerCase());
            }
        }
        if (idn.isEmpty()) {
            for (n = 0; n < bmc.kvc.length; ++n) {
                idn.add(bmc.kvc[n].toLowerCase());
            }
        }
        this.setActive(false);
    }

    @Override
    public boolean aae(Set set2) {
        this.cqv();
        return this.idb.addAll(set2);
    }

    @Override
    public boolean aiy(SFGUID sFGUID) {
        this.cqv();
        return this.idb.add(sFGUID);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        for (bgn bgn2 : this.idf.values()) {
            bgn2.aab(this);
        }
        this.icr.clear();
        this.ida.clear();
        this.idb.clear();
        this.idf.clear();
        this.idi.clear();
    }

    @Override
    public void cqi() {
        this.cqv();
        this.idb.clear();
    }

    @Override
    public void cqj() {
        this.cqs();
        this.selfDestruct();
    }

    @Override
    public void cqk() {
        this.cqs();
        this.idi.clear();
        this.idf.clear();
        this.ida.clear();
        this.icv = false;
        this.setActive(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!icn) {
            return;
        }
        this.icy = sFGameTime.TotalTime;
        if (this.idh == SFGuardTowerKOSPolicy.NeverAttack) {
            return;
        }
        if (this.ict) {
            this.cqu();
        }
        if (this.ida.isEmpty()) {
            return;
        }
        if (this.ics.acn(this.icy)) {
            this.cqt();
            for (Map.Entry entry : this.icr.entrySet()) {
                if (entry.getValue() == null || ((Set)entry.getValue()).isEmpty()) continue;
                Set set2 = (Set)entry.getValue();
                this.aaf(set2);
            }
        }
    }

    private void aaf(Set set2) {
        SFGUID[] sFGUIDArray2;
        ArrayList arrayList = ner.dwb(set2.size());
        for (SFGUID[] sFGUIDArray2 : set2) {
            if (!sFGUIDArray2.cqx() || !sFGUIDArray2.isEnabled()) continue;
            arrayList.add(sFGUIDArray2.cqw());
        }
        if (arrayList.size() <= 0) {
            return;
        }
        SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo = (SFAIGuardTowerAttackInfo)arrayList.get(SFAIConstants.asl(arrayList.size()));
        sFGUIDArray2 = this.aaa(sFAIGuardTowerAttackInfo);
        if (sFGUIDArray2.length == 0) {
            return;
        }
        boolean[] blArray = new boolean[sFGUIDArray2.length];
        for (int i = 0; i < sFGUIDArray2.length; ++i) {
            blArray[i] = (Boolean)this.idi.get(sFGUIDArray2[i]);
        }
        this.aaa(sFAIGuardTowerAttackInfo, sFGUIDArray2, blArray);
    }

    private SFGUID[] aaa(SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo) {
        Set set2 = ner.rzl();
        for (SFGUID sFGUID : this.idi.keySet()) {
            switch (sFAIGuardTowerAttackInfo.dlo()) {
                case ANY: {
                    set2.add(sFGUID);
                    break;
                }
                case LAWFUL: {
                    if (!this.idj.contains(sFGUID)) break;
                    set2.add(sFGUID);
                    break;
                }
                case LAWLESS: {
                    if (!this.idk.contains(sFGUID)) break;
                    set2.add(sFGUID);
                }
            }
        }
        return set2.toArray(new SFGUID[0]);
    }

    @Override
    public void cql() {
        if (this.icv) {
            return;
        }
        if (!this.icw) {
            this.icw = true;
            this.ide.add(this.idd.gdz().gav());
            this.cqr();
        }
        this.cqq();
        this.icv = true;
        this.setActive(true);
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.ide);
    }

    @Override
    public float getRadius() {
        return this.icz.getRadius();
    }

    public SFAIGuardTowerInfo$SFGuardTowerTypes cqm() {
        return this.icz.dlu();
    }

    @Override
    public boolean cqn() {
        return this.icx;
    }

    @Override
    public boolean cqo() {
        return this.icv;
    }

    @Override
    public boolean cqp() {
        return this.idg;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12548: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            return;
        }
        switch (sFResponseBase.roa()) {
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public boolean aiz(SFGUID sFGUID) {
        this.cqv();
        return this.idb.remove(sFGUID);
    }

    @Override
    public void afv(boolean bl) {
        this.cqv();
        this.icx = bl;
    }

    @Override
    public void afw(boolean bl) {
        this.cqv();
        this.idg = bl;
    }

    @Override
    public void ack(float f, float f2) {
        if (this.cmfz.acm(f, f2)) {
            this.wnl();
        }
    }

    @Override
    public String toString() {
        return null;
    }

    private void cqq() {
        if (this.dhk == null) {
            assert (this.icz.getRadius() > 0.0f);
            assert (this.ide != null);
            mml mml2 = (mml)this.MessageDelegator.aae(534);
            mml2.bmgb = true;
            mml2.bmlj = true;
            mml2.bmlk = false;
            mml2.afs = this.GUID;
            mml2.ajnu = true;
            mml2.njs = true;
            mml2.dhk = SFGUID.DUMMY_GUID;
            mml2.bmlh = 0;
            mml2.nkt = ico;
            this.svb = mml2.bmli = this.wnk();
            mml2.bmgz = this.ide;
            this.icu = mml2.GUID;
            this.MessageDelegator.aaa(mml2);
        }
    }

    private void aaa(mtm mtm2) {
        if (this.icu != null && this.icu.equals(mtm2.agm)) {
            this.dhk = mtm2.ple;
            if (!this.icv) {
                this.cqs();
            } else {
                this.wnl();
            }
        } else {
            nhv.aav(5, "SFAIGuardTower", "handleSensorResponse() Unknown SensorResponse");
        }
    }

    private void cqr() {
        this.ics = new bgg(1.0 / (double)this.icz.dlr());
        for (SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo : this.icz.dlq()) {
            SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets = sFAIGuardTowerAttackInfo.dlo();
            if (!this.icr.containsKey((Object)sFAIGuardTowerAttackInfo$ValidTargets)) {
                this.icr.put(sFAIGuardTowerAttackInfo$ValidTargets, ner.rzl());
            }
            ((Set)this.icr.get((Object)sFAIGuardTowerAttackInfo$ValidTargets)).add(new bch(this, sFAIGuardTowerAttackInfo));
        }
    }

    private boolean ari(int n) {
        if (this.idg && n != SFResourceConstants.ucn) {
            return this.icz.ari(n);
        }
        if (this.icx) {
            return SFResourceConstants.ucn == n;
        }
        return false;
    }

    private SFRaceAlliance wip() {
        if (!this.idg) {
            return SFRaceAlliance.UNKNOWN;
        }
        return this.icz.bbc();
    }

    private float aeb(float f) {
        double d = SFAIConstants.dkv();
        int n = 5;
        while ((float)n > 1.0f) {
            double d2 = 0.5 / Math.pow(2.0, n - 2);
            if (d <= d2) {
                return f * (float)n;
            }
            --n;
        }
        return f;
    }

    private void cqs() {
        if (this.dhk != null) {
            mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
            mmm2.bjk(false);
            mmm2.blu(this.GUID);
            mmm2.bll(this.dhk);
            this.MessageDelegator.aaa(mmm2);
            this.dhk = null;
            this.svb = 0.0f;
        }
    }

    private float wnj() {
        String string = SFDarkfallConfig.ajj(this.ide);
        if (string != null && string.toLowerCase().equals("t18")) {
            return 75.0f;
        }
        return this.icz.getRadius();
    }

    private float wnk() {
        return this.cmfz.bff(this.wnj());
    }

    private void wnl() {
        if (this.dhk == null) {
            return;
        }
        float f = this.wnk();
        if (!rey.acl(this.svb, f)) {
            return;
        }
        mmt mmt2 = (mmt)this.MessageDelegator.aae(540);
        mmt2.dhk = this.dhk;
        mmt2.afs = this.GUID;
        mmt2.njs = false;
        mmt2.acom = false;
        mmt2.ajnu = false;
        mmt2.InnerRadius = 0.0f;
        mmt2.bmgc = -1;
        mmt2.OuterRadius = f;
        mmt2.bmgd = -1;
        this.MessageDelegator.aaa(mmt2);
        this.svb = f;
    }

    private void aaa(SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo, SFGUID[] sFGUIDArray, boolean[] blArray) {
        Object object;
        float f = sFAIGuardTowerAttackInfo.cfg();
        String string = SFDarkfallConfig.ajj(this.ide);
        if (this.icz.dlu() == SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY && string != null) {
            object = string.toLowerCase();
            boolean bl = SFGamelogicInfo.brb((String)object).isCapital();
            f *= (float)rez.aad(idm.contains(object), idl.contains(object), bl);
        }
        object = (fnu)this.MessageDelegator.aap(9231, this.GUID, this.MessageDelegator.getGUID());
        ((fnu)object).EffectType = sFAIGuardTowerAttackInfo.dll();
        ((fnu)object).SpecialEffectType = sFAIGuardTowerAttackInfo.dln();
        ((fnu)object).Magnitude = f;
        ((fnu)object).ahux = this.idc;
        ((fnu)object).SourceObjectGUID = this.GUID;
        ((fnu)object).TargetObjectGUID = this.GUID;
        ((fnu)object).hjk = this.GUID;
        ((fnu)object).hig = SFFunctionConstants.nih;
        ((fnu)object).SourcePosition = this.ide;
        ((fnu)object).ahvg = sFGUIDArray;
        ((fnu)object).ahvh = blArray;
        ((fnu)object).hjl = this.idd.getResourceType();
        ((fnu)object).hjm = SFSkillConstants.wgx;
        ((fnu)object).ahvp = rey.bfe(this.cmfz.wnm());
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    protected abstract void cqt();

    protected void aaa(mtn mtn2) {
        Object object;
        SFGUID[] sFGUIDArray = mtn2.bngl;
        SFGUID[] sFGUIDArray2 = mtn2.bngn;
        int[] nArray = mtn2.bnel;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            for (SFGUID sFGUID : sFGUIDArray2) {
                if (this.idf.containsKey(sFGUID) && this.idf.get(sFGUID) != null) {
                    object = (bgn)this.idf.remove(sFGUID);
                    ((bgn)object).cww();
                }
                this.ida.remove(sFGUID);
            }
        }
        if (sFGUIDArray == null) {
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            int n;
            SFGUID sFGUID;
            int n2 = nArray[i];
            if (n2 <= 0 || this.idf.containsKey(sFGUID = sFGUIDArray[i]) || SFDarkfallConfig.sah() && sFGUID.getNodeID() != 3 || !SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ucl) && !SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uci) || SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uco) || (n = this.icz.asq(n2)) == SFResourceConstants.ucn) continue;
            object = net.bmt(sFGUID);
            bgn bgn2 = null;
            SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes = this.cqm();
            switch (sFAIGuardTowerInfo$SFGuardTowerTypes) {
                case NPCCITY: 
                case FACTION: 
                case TUTORIAL: {
                    bgn2 = new bgj(sFGUID, (SFGUID)object, n, this.ari(n));
                    break;
                }
                case CLAN: {
                    bgn2 = new bgk(sFGUID, (SFGUID)object, n, this.ari(n));
                    break;
                }
                default: {
                    assert (false);
                    return;
                }
            }
            bgn2.aaa(this);
            bgn2.aal(this.wip());
            bgn2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(bgn2);
            this.idf.put(sFGUID, bgn2);
        }
    }

    protected void cqu() {
        this.ict = false;
        if (this.idf.isEmpty()) {
            return;
        }
        this.ida.clear();
        Map map2 = ner.dwc(this.idf.size());
        map2.putAll(this.idf);
        this.idf.clear();
        for (bgn bgn2 : map2.values()) {
            if (bgn2 == null) continue;
            SFGUID sFGUID = bgn2.boo();
            int n = bgn2.getResourceType();
            SFGUID sFGUID2 = bgn2.cwn();
            bgn2.cww();
            bgn bgn3 = null;
            if (n == SFResourceConstants.ucn) continue;
            SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes = this.cqm();
            switch (sFAIGuardTowerInfo$SFGuardTowerTypes) {
                case NPCCITY: 
                case FACTION: {
                    bgn3 = new bgj(sFGUID2, sFGUID, n, this.ari(n));
                    break;
                }
                case CLAN: {
                    bgn3 = new bgk(sFGUID2, sFGUID, n, this.ari(n));
                    break;
                }
                default: {
                    assert (false);
                    return;
                }
            }
            bgn3.aaa(this);
            bgn3.aal(this.wip());
            bgn3.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(bgn3);
            this.idf.put(sFGUID2, bgn3);
        }
        map2.clear();
    }

    protected void cqv() {
        this.ict = true;
    }

    @Override
    public void aaa(SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets) {
        Set set2 = (Set)this.icr.get((Object)sFAIGuardTowerAttackInfo$ValidTargets);
        if (set2 == null) {
            return;
        }
        for (bch bch2 : set2) {
            bch2.cqy();
        }
    }

    @Override
    public void aab(SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets) {
        Set set2 = (Set)this.icr.get((Object)sFAIGuardTowerAttackInfo$ValidTargets);
        if (set2 == null) {
            return;
        }
        for (bch bch2 : set2) {
            bch2.cqz();
        }
    }
}

