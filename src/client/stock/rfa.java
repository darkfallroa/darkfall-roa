// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

class rfa
extends bcf {
    private static final String cmgf = "m_Mage_Totem_Mana_Missile";
    private static final float cmgg = 35.0f;
    private static final double cmgh = 3.0;
    private static final float cmgi = 0.5f;
    private static final String cmgj = "se_spell_lesser_magic_charging_totem";
    private static final double cmgk = 1.0;
    private static final double cmgl = 2.0;
    private static final float cmgm = -0.2f;
    private static final float cmgn = 1.146f;
    private static final float cmgo = 1.75f;
    private static final float cmgp = -2.2055001f;
    private static final double cmgq = 0.4;
    private static final float cmgr = 50.0f;
    private static final double cmgs = 1.0;
    private static final double cmgt = 0.896;
    private static final double cmgu = 0.75;
    private static final double cmgv = 0.159;
    private final Map cmgw = ner.rzk();
    private double cmgx;
    private double cmgy;
    private boolean cmgz;
    private double cmha;
    private double cmhb;

    private static void cis(String string) {
        nhv.aav(5, "TOTEMDIAG", string);
    }

    private String bum(SFGUID sFGUID) {
        bgn bgn2 = (bgn)this.idf.get(sFGUID);
        if (bgn2 == null) {
            return "no towerTarget";
        }
        SFGUID sFGUID2 = bgn2.wow();
        if (sFGUID2 == null) {
            return "physicalGUID=null (not resolved yet)";
        }
        css css2 = this.bus(sFGUID);
        if (css2 == null) {
            return "physicalGUID=" + String.valueOf(sFGUID2) + " but objectSpaceManager lookup gave no creature";
        }
        diz diz2 = css2.had();
        if (diz2 == null) {
            return "creature=" + css2.getClass().getSimpleName() + " skillManager=null";
        }
        return "creature=" + css2.getClass().getSimpleName() + " ST_PARRY=" + SFSkillConstants.wdz + " parryRunning=" + diz2.bzl(SFSkillConstants.wdz) + " ST_SHIELD_SKILLS=" + SFSkillConstants.wdj + " shieldRunning=" + diz2.bzl(SFSkillConstants.wdj);
    }

    protected rfa(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, SFPhysicalObject sFPhysicalObject) {
        super(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
        rfa.cis("constructed: deltaPos=" + String.valueOf(sFVector3) + " radius=" + sFAIGuardTowerInfo.getRadius() + " resType=" + (sFPhysicalObject == null ? "?" : String.valueOf(sFPhysicalObject.getResourceType())));
    }

    @Override
    public void aaa(bge bge2) {
        if (bge2 instanceof bft) {
            bft bft2 = (bft)bge2;
            if (bft2.dld()) {
                this.buo(bft2.dkn());
            } else {
                this.bun(bft2.dkn());
            }
            return;
        }
        if (bge2 instanceof bfq) {
            bfq bfq2 = (bfq)bge2;
            this.bun(bfq2.dkn());
        }
    }

    private void bun(SFGUID sFGUID) {
        if (sFGUID == null || !this.ida.add(sFGUID)) {
            rfa.cis("startTracking " + String.valueOf(sFGUID) + ": already tracked or null");
            return;
        }
        bgn bgn2 = (bgn)this.idf.get(sFGUID);
        rfa.cis("startTracking " + String.valueOf(sFGUID) + ": added, towerTarget=" + (bgn2 == null ? "null" : bgn2.getClass().getSimpleName()));
        if (bgn2 instanceof bgj) {
            bgn2.dqc();
            ((bgj)bgn2).dnz();
        }
    }

    private void buo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.ida.remove(sFGUID);
        bgn bgn2 = (bgn)this.idf.get(sFGUID);
        if (bgn2 instanceof bgj) {
            bgn2.dqd();
            ((bgj)bgn2).doa();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime != null) {
            if (sFGameTime.TotalTime >= this.cmhb) {
                this.cmhb = sFGameTime.TotalTime + 2.0;
                rfa.cis("tick: pos=" + String.valueOf(this.ide) + " radius=" + this.icz.getRadius() + " killSet=" + this.ida.size() + " potentialTargets=" + this.idf.size() + " visible=" + this.idi.size() + " shotsInFlight=" + this.cmgw.size());
            }
            this.aly(sFGameTime.TotalTime);
            this.alw(sFGameTime.TotalTime);
        }
        super.doTick(sFGameTime);
    }

    @Override
    protected void cqt() {
        this.idi.clear();
        boolean bl = this.cmgy > 0.0 && this.icy >= this.cmgy;
        boolean bl2 = false;
        for (SFGUID sFGUID : this.ida) {
            bgn bgn2 = (bgn)this.idf.get(sFGUID);
            if (bgn2 == null) {
                rfa.cis("candidate " + String.valueOf(sFGUID) + ": NO towerTarget in PotentialTargets");
                continue;
            }
            SFVector3 sFVector3 = new SFVector3();
            float f = bgn2.aai(this.ide, sFVector3);
            rfa.cis("candidate " + String.valueOf(sFGUID) + ": distance=" + f + " radius=" + this.icz.getRadius() + " parrying=" + this.bur(sFGUID) + " | " + this.bum(sFGUID));
            if (f < 0.0f || f > this.icz.getRadius() || !this.bur(sFGUID)) continue;
            if (!this.buq(sFGUID)) {
                rfa.cis("candidate " + String.valueOf(sFGUID) + ": below health floor, not shooting");
                continue;
            }
            if (!bl) continue;
            rfa.cis("candidate " + String.valueOf(sFGUID) + ": FIRING");
            this.idi.put(sFGUID, false);
            SFGUID sFGUID2 = this.aaa(bgn2, sFGUID);
            if (sFGUID2 != null) {
                this.cmgw.put(sFGUID2, new rfb(sFGUID, this.icy + this.wns()));
            }
            bl2 = true;
        }
        if (bl2) {
            this.alx(this.icy);
        }
    }

    private SFGUID aaa(bgn bgn2, SFGUID sFGUID) {
        SFVector3 sFVector3 = bgn2.fuw();
        if (sFVector3 == null) {
            return null;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.y += SFResourceConstants.bsu(bgn2.getResourceType()) - 1.2f;
        cku cku2 = this.wno();
        if (cku2 == null) {
            rfa.cis("missile info 'm_Mage_Totem_Mana_Missile' is missing from missileinfolist.xml - cannot fire");
            return null;
        }
        SFVector3 sFVector33 = this.all(sFVector32);
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.subtract(sFVector33);
        if (sFVector34.length() <= 0.001f) {
            return null;
        }
        sFVector34.normalize();
        SFVector3 sFVector35 = new SFVector3(0.0f, 0.0f, 1.0f);
        cky cky2 = new cky();
        SFGUID sFGUID2 = this.MessageDelegator.azx(net.boxo);
        cky2.setGUID(sFGUID2);
        cky2.avl(this.GUID);
        cky2.amm(this.bup(sFGUID));
        cky2.apa(0);
        cky2.abx(1.0f);
        cky2.bev(cku2.getType());
        cky2.aec(sFVector33);
        cky2.aaq(nir.aaq(sFVector35, sFVector34));
        cky2.aed(sFVector35);
        cky2.aei(this.MessageDelegator.fcs().TotalTime);
        cky2.bwt(false);
        if (this.idd != null && this.idd.gdz() != null) {
            cky2.aaj(new SFGUID[]{this.idd.gdz().gau()});
        }
        this.MessageDelegator.aaa(cky2);
        return sFGUID2;
    }

    private int bup(SFGUID sFGUID) {
        css css2 = this.bus(sFGUID);
        if (!(css2 instanceof cux)) {
            return 0;
        }
        diz diz2 = css2.had();
        if (!(diz2 instanceof djf)) {
            return 0;
        }
        try {
            return ((djf)diz2).axt();
        }
        catch (RuntimeException runtimeException) {
            return 0;
        }
    }

    private cku wno() {
        Object v = SFGamelogicInfo.sci().get(cmgf);
        return v instanceof cku ? (cku)v : null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 14081) {
            this.aad((gbc)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void alw(double d) {
        if (!this.wnp()) {
            if (this.cmha <= 0.0) {
                this.cmha = d;
            }
            if (d - this.cmha >= 1.0) {
                this.cmgz = false;
                this.cmgx = 0.0;
                this.cmgy = 0.0;
            }
            return;
        }
        this.cmha = 0.0;
        if (!this.cmgz) {
            this.cmgz = true;
            this.alx(d);
        }
        if (this.cmgx > 0.0 && d >= this.cmgx) {
            this.cmgx = 0.0;
            this.wnq();
        }
    }

    private void alx(double d) {
        this.cmgx = d + 1.0;
        this.cmgy = d + 1.0 + 2.0;
    }

    private boolean wnp() {
        for (SFGUID sFGUID : this.ida) {
            float f;
            bgn bgn2 = (bgn)this.idf.get(sFGUID);
            if (bgn2 == null || (f = bgn2.aai(this.ide, new SFVector3())) < 0.0f || f > this.icz.getRadius() || !this.bur(sFGUID) || !this.buq(sFGUID)) continue;
            return true;
        }
        return false;
    }

    private boolean buq(SFGUID sFGUID) {
        css css2 = this.bus(sFGUID);
        if (css2 == null || css2.gvx() == null) {
            return false;
        }
        return css2.gvx().adf(352) > 50.0f;
    }

    private void wnq() {
        Object v = SFGamelogicInfo.scb().get(cmgj);
        if (!(v instanceof Integer)) {
            return;
        }
        int n = (Integer)v;
        if (n <= 0) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.ays(true);
        gsk2.aix(null);
        SFVector3 sFVector3 = new SFVector3(this.ide);
        sFVector3.y += -2.2055001f;
        gsk2.setTargetObjectGUID(null);
        gsk2.adm(sFVector3);
        gsk2.ctm(8);
        gsk2.setDuration(2.4);
        this.MessageDelegator.abd(gsk2);
    }

    private SFVector3 all(SFVector3 sFVector3) {
        double d;
        double d2;
        double d3;
        double d4;
        SFVector3 sFVector32 = new SFVector3(this.ide);
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(this.ide);
        if (sFVector33.length() <= 1.0E-4f) {
            return sFVector32;
        }
        nir nir2 = this.wnr();
        SFVector3 sFVector34 = sFVector33;
        if (nir2 != null) {
            nir nir3 = new nir(nir2);
            nir3.shp();
            sFVector34 = nir3.akc(new SFVector3(sFVector33));
        }
        if ((d4 = Math.sqrt((d3 = (double)sFVector34.x / 0.896) * d3 + (d2 = (double)sFVector34.y / 0.75) * d2 + (d = (double)sFVector34.z / 0.159) * d)) <= 1.0E-4) {
            return sFVector32;
        }
        float f = (float)(1.0 / d4);
        sFVector34.x *= f;
        sFVector34.y *= f;
        sFVector34.z *= f;
        sFVector32.add(nir2 == null ? sFVector34 : nir2.akc(sFVector34));
        return sFVector32;
    }

    private nir wnr() {
        if (this.idd == null || this.idd.gdz() == null) {
            return null;
        }
        return this.idd.gdz().gax();
    }

    private double wns() {
        cku cku2 = this.wno();
        float f = 35.0f;
        if (cku2 != null && cku2.ghj() > 0.0f) {
            f = cku2.ghj();
        }
        float f2 = this.icz.getRadius();
        if (cku2 != null && cku2.ghl() > 0.0f) {
            f2 = cku2.ghl();
        }
        return (double)(f2 / f) + 3.0;
    }

    private void aly(double d) {
        if (this.cmgw.isEmpty()) {
            return;
        }
        Iterator iterator = this.cmgw.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            rfb rfb2 = (rfb)entry.getValue();
            if (rfb2 != null && !(d >= rfb2.cmhd)) continue;
            rfa.cis("shot " + String.valueOf(entry.getKey()) + " never reported - written off, no damage");
            iterator.remove();
        }
    }

    private void aad(gbc gbc2) {
        rfb rfb2 = (rfb)this.cmgw.remove(gbc2.aej());
        if (rfb2 == null) {
            return;
        }
        if (gbc2.agbd != 2) {
            rfa.cis("missile from shot at " + String.valueOf(rfb2.cmhc) + " hit nothing (notification " + gbc2.agbd + ") - no damage");
            return;
        }
        SFGUID sFGUID = gbc2.dho;
        if (sFGUID == null || this.bus(sFGUID) == null) {
            rfa.cis("missile from shot at " + String.valueOf(rfb2.cmhc) + " hit " + String.valueOf(sFGUID) + ", which is not a tracked player - no damage");
            return;
        }
        this.aaa(sFGUID, gbc2.lbs());
    }

    private boolean bur(SFGUID sFGUID) {
        css css2 = this.bus(sFGUID);
        if (css2 == null) {
            return false;
        }
        diz diz2 = css2.had();
        return diz2 != null && diz2.bzl(SFSkillConstants.wdz);
    }

    private css bus(SFGUID sFGUID) {
        if (this.MessageDelegator == null || sFGUID == null) {
            return null;
        }
        bgn bgn2 = (bgn)this.idf.get(sFGUID);
        if (bgn2 == null) {
            return null;
        }
        SFGUID sFGUID2 = bgn2.wow();
        if (sFGUID2 == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID2);
        return sFObject instanceof css ? (css)sFObject : null;
    }

    private void aaa(SFGUID sFGUID, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        css css2 = this.bus(sFGUID);
        if (!(css2 instanceof cux)) {
            return;
        }
        cux cux2 = (cux)css2;
        boolean bl = this.abe(cux2);
        if (bl && this.abd(cux2)) {
            if (cux2.bes() == null) {
                return;
            }
            rfa.cis("missile absorbed by " + String.valueOf(sFGUID));
            cux2.bes().aaa(SFSkillConstants.wdz, this.idd.getResourceType(), this.ide);
            return;
        }
        rfa.cis("missile NOT blocked by " + String.valueOf(sFGUID) + " (facing=" + bl + " hitLocation=" + String.valueOf((Object)sFSkillConstants$HitLocationTypes) + ") - applying damage");
        this.aab(sFGUID, this.aaa(sFSkillConstants$HitLocationTypes, bl));
    }

    private SFSkillConstants$HitLocationTypes aaa(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, boolean bl) {
        if (sFSkillConstants$HitLocationTypes == SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT || sFSkillConstants$HitLocationTypes == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK) {
            return sFSkillConstants$HitLocationTypes;
        }
        return bl ? SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT : SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK;
    }

    private boolean abd(cux cux2) {
        diz diz2 = cux2.had();
        if (diz2 == null || !diz2.bzl(SFSkillConstants.wdz)) {
            return false;
        }
        cdx cdx2 = (cdx)cux2.hag().fgb();
        if (cdx2 == null) {
            return false;
        }
        cdi cdi2 = cdx2.aaj(SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        return cdi2 != null && !cux2.hag().fpa();
    }

    private void aab(SFGUID sFGUID, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo = this.wnt();
        if (sFAIGuardTowerAttackInfo == null || this.idd == null) {
            return;
        }
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = this.idc;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = this.idd.getGUID();
        fnp2.hjl = this.idd.getResourceType();
        fnp2.hjm = SFSkillConstants.wgx;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = sFAIGuardTowerAttackInfo.cfg();
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
        fnp2.hjo = 1;
        fnp2.EffectType = sFAIGuardTowerAttackInfo.dll();
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = new SFVector3(this.ide);
        this.MessageDelegator.abf(fnp2);
    }

    private SFAIGuardTowerAttackInfo wnt() {
        if (this.icz == null) {
            return null;
        }
        for (SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo : this.icz.dlq()) {
            if (sFAIGuardTowerAttackInfo == null) continue;
            return sFAIGuardTowerAttackInfo;
        }
        return null;
    }

    private boolean abe(cux cux2) {
        cjc cjc2 = cux2.gdz();
        if (cjc2 == null || cjc2.gax() == null || cjc2.gav() == null) {
            return false;
        }
        SFVector3 sFVector3 = cjc2.gav();
        float f = this.ide.x - sFVector3.x;
        float f2 = this.ide.z - sFVector3.z;
        float f3 = (float)Math.sqrt(f * f + f2 * f2);
        if (f3 <= 1.0E-4f) {
            return false;
        }
        SFVector3 sFVector32 = cjc2.gax().akc(dlq.xlr);
        float f4 = (float)Math.sqrt(sFVector32.x * sFVector32.x + sFVector32.z * sFVector32.z);
        if (f4 <= 1.0E-4f) {
            return false;
        }
        return (sFVector32.x * f + sFVector32.z * f2) / (f4 * f3) >= 0.5f;
    }

    @Override
    public boolean aag(Set set2) {
        return this.wnu();
    }

    @Override
    public boolean aah(Set set2) {
        return this.wnu();
    }

    @Override
    public boolean aai(Set set2) {
        return this.wnu();
    }

    @Override
    public boolean aja(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public boolean ajb(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public boolean ajc(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public void cra() {
        this.wnu();
    }

    @Override
    public void crb() {
        this.wnu();
    }

    @Override
    public void crc() {
        this.wnu();
    }

    @Override
    public SFGUID auz() {
        this.wnu();
        return null;
    }

    @Override
    public boolean ajd(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public boolean aje(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public boolean ajf(SFGUID sFGUID) {
        return this.wnu();
    }

    @Override
    public void ahp(SFGUID sFGUID) {
        this.wnu();
    }

    @Override
    public void aaa(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.wnu();
    }

    @Override
    public void afx(boolean bl) {
    }

    private boolean wnu() {
        return false;
    }
}

