// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedVillageControlPointConfig;
import spenefett.gamelogic.framework.object.rewardgenerator.SFRewardSourceType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class czp
extends cgf
implements bss,
dua,
dub {
    public static final String sxs = "SFPlayerVillageDamageBasedChallengeManager";
    public static final int sxt = 0;
    public static final int sxu = 1;
    public static final int sxv = 2;
    private static final float sxw = 100.0f;
    private static final int sxx = 0;
    private final csj sxy;
    private dud sxz;
    private dtu sya;
    private dtz syb;
    private daa syc;
    private float syd = 10.0f;
    private int sye = 4;
    private float syf = 100000.0f;
    private int syg = -1;
    private double syh = Double.MIN_VALUE;
    private final List syi = new ArrayList(SFGamelogicInfo.sdz().getDamageNotificationThresholds());
    private float syj = 100.0f;
    private int syk = 1;
    private int syl = 0;
    private duc sym;
    private SFGUID syn = null;
    private final float syo;
    private final ndk syp = new czq(this);
    private duc syq;
    private dfi syr;
    private Long sys = -1L;
    private double syt = 1.0;
    private static final double syu = 86400.0;
    private List syv = ner.rzj();
    private SFGUID syw = null;
    private String syx = "";

    public czp(csj csj2, int n) {
        this.sxy = csj2;
        SFPlayerVillageType sFPlayerVillageType = csj2.gzk().getVillageType();
        SFDamageBasedVillageControlPointConfig sFDamageBasedVillageControlPointConfig = SFGamelogicInfo.sdz().getControlPointConfigByType(sFPlayerVillageType);
        if (sFDamageBasedVillageControlPointConfig != null) {
            this.syd = sFDamageBasedVillageControlPointConfig.getHealthRegenerationPerSecond();
            this.sye = sFDamageBasedVillageControlPointConfig.getHealthRegenerationFrequency();
            this.syf = sFDamageBasedVillageControlPointConfig.getMaxHealth();
        }
        this.syo = this.syf * (SFGamelogicInfo.sdz().getPhaseTwoHealthPercentageThreshold() / 100.0f);
        Collections.sort(this.syi);
        if (n >= 0) {
            this.syt = 1.0 / (86400.0 / (double)n);
        }
        nhv.aav(2, sxs, String.format("SFPlayerVillageDamageBasedChallengeManager() Village %s has an interval multiplier of %f based on a vulnerability length of %d seconds", csj2.gzm(), this.syt, n));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gse gse2) {
        if (gse2.hqo() == 0) {
            this.syn = gse2.hjp;
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        nhv.acv(sxs, "initialize() initializing");
        this.fbo();
        this.ajp(true);
        this.sxy.gwl().aaa(this);
        this.hwn();
        if (this.sxy.ehz()) {
            this.hwa();
        }
    }

    public void hwa() {
        this.syk = 1;
        this.syj = 100.0f;
        nhv.acv(sxs, "enterVulnerableState()");
        if (this.syr == null) {
            this.hwc();
        }
        this.ajp(false);
        this.fbo();
        if (this.syb == null) {
            this.syb = new dtz();
            this.syb.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.syb);
        }
        this.syc = new daa();
        this.sya = new dtu(this.syb.getGUID(), this.syc, SFGamelogicInfo.sdz().getDamageEventExpirationThresholdSeconds(), SFGamelogicInfo.sdz().getChallengeDamageLogEndGracePeriodSeconds());
        this.sya.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sya);
        this.syc.aaa(this.syp);
        if (this.syq == null) {
            this.syq = new duc(1.0 / (double)this.sye, this, 0);
            this.syq.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.syq);
        }
    }

    public void hwb() {
        nhv.acv(sxs, "enterInactiveState()");
        this.syk = 1;
        this.syj = 100.0f;
        this.hwm();
        this.fbo();
        this.ajp(true);
        if (this.sym != null) {
            this.sym.stop();
            this.sym = null;
        }
        if (this.syq != null) {
            this.syq.stop();
            this.syq = null;
        }
        if (this.syc != null) {
            this.syc = null;
        }
        if (this.syr != null) {
            this.MessageDelegator.aoi(this.syr.getGUID());
            this.syr = null;
        }
    }

    private void hwc() {
        List list = this.sxy.gzk().hvp().hxt();
        ArrayList arrayList = ner.dwb(list.size());
        for (dak dak2 : list) {
            arrayList.add(dak2.afd(dak2.hzi() * this.syt));
        }
        this.syr = new dfi(arrayList, SFRewardSourceType.Village, this.sxy.gzm(), SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_OTHER_PLAYER_REWARDS_CREATED, null);
        this.syr.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.syr);
        this.hwf();
    }

    public boolean hwd() {
        return true;
    }

    void hwe() {
        daj daj2 = this.syc.hyi();
        Set set2 = daj2.hzd();
        nhv.acv(sxs, "onDamageTrackerFinished() " + set2.size() + " winners");
        SFGUID sFGUID = this.syw;
        SFGUID sFGUID2 = daj2.hze();
        boolean bl = sFGUID2 != null && sFGUID2.equals(sFGUID);
        nmc nmc2 = new nmc(this.sxy.gzm());
        this.aae(sFGUID2 != null ? SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_CAPTURED_GLOBAL : SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_CAPTURED_BY_PARTY_GLOBAL, nmc2);
        Set set3 = ner.rzl();
        Set set4 = ner.rzl();
        for (Object object : set2) {
            set4.add(((dty)object).boo());
        }
        for (Object object : this.syv) {
            set3.add(((dfj)object).eut());
        }
        if (sFGUID != null && !bl) {
            this.aai(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_LOST_CLAN, nmc2);
        } else if (sFGUID == null) {
            for (Object object : this.syv) {
                if (set4.contains(((dfj)object).eut())) continue;
                this.aae(((dfj)object).eut(), SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_LOST, nmc2);
            }
        }
        if (sFGUID2 != null) {
            this.aai(sFGUID2, bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_RE_CAPTURED_CLAN : SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_CAPTURED_CLAN, nmc2);
        } else {
            Iterator iterator = set4.iterator();
            while (iterator.hasNext()) {
                Object object;
                this.aae((SFGUID)object, set3.contains(object = (SFGUID)iterator.next()) ? SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_RE_CAPTURED : SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_CAPTURED, nmc2);
            }
        }
        this.syv.clear();
        this.syw = sFGUID2;
        this.syx = "";
        this.sxy.abu(this.syw, 0);
        for (Object object : set2) {
            dfj dfj2 = new dfj(((dty)object).boo(), ((dty)object).euy());
            this.syv.add(dfj2);
        }
        this.hwf();
        this.sys = this.MessageDelegator.kbz().getTimeInMillis();
        if (this.sxz != null) {
            this.sxz.jod();
        }
        this.sxz = new dud(SFGamelogicInfo.sdz().getOwnershipDurationSeconds(), this, 1);
        this.sxz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sxz);
        this.syg = -1;
        this.syh = Double.MIN_VALUE;
        this.syc = null;
        this.hwa();
        this.sxy.gzn();
    }

    private void hwf() {
        if (this.syr == null) {
            nhv.acz(sxs, "updateLootGeneratorOwners() Attempted to update loot generator owners, but there is no loot generator!");
            return;
        }
        this.syr.iig();
        for (dfj dfj2 : this.syv) {
            this.syr.aaa(dfj2);
        }
    }

    private void hwg() {
        this.fbo();
    }

    private void ajp(boolean bl) {
        nhv.acv(sxs, this.hwo() + "setupInfiniteHealthBlocker() Entered");
        aga aga2 = this.hwh();
        if (aga2 == null) {
            return;
        }
        if (bl) {
            nhv.acv(sxs, this.hwo() + "setupInfiniteHealthBlocker() Making VCP immune to damage");
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            nhv.acv(sxs, this.hwo() + "setupInfiniteHealthBlocker() Making VCP vulnerable to damage");
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void fbo() {
        nhv.acv(sxs, this.hwo() + "restoreHealthToMax() Entered");
        aga aga2 = this.hwh();
        if (aga2 == null) {
            return;
        }
        aga2.acd(true);
        aga2.aoy();
        nhv.acv(sxs, this.hwo() + "restoreHealthToMax() Completed");
    }

    private aga hwh() {
        if (this.sxy.gvz() == null) {
            nhv.acz(sxs, this.hwo() + "getHealthAttributeOrElseNull() null attribute manager");
            return null;
        }
        afu afu2 = this.sxy.gvz().adb(352);
        if (!(afu2 instanceof aga)) {
            nhv.acz(sxs, this.hwo() + "getHealthAttributeOrElseNull() expected SFModifiableFloatAttribute, but was something else");
            return null;
        }
        return (aga)afu2;
    }

    @Override
    public void aac(float f, SFGUID sFGUID, boolean bl) {
        nhv.acv(sxs, String.format(this.hwo() + "notifyDamageDone() %s dealt %f damage. Last hit: %b", sFGUID, Float.valueOf(f), bl));
        if (this.sya == null) {
            nhv.acz(sxs, this.hwo() + "notifyDamageDone() null damage event log");
            return;
        }
        if (this.syc == null) {
            nhv.acz(sxs, this.hwo() + "notifyDamageDone() null damage tracker");
            return;
        }
        this.sya.aaa(sFGUID, f, bl, this.MessageDelegator.fcs().TotalTime);
        if (bl) {
            this.hwg();
        }
        this.ajs(f);
        if (this.syk == 1) {
            aga aga2 = this.hwh();
            if (aga2 == null) {
                return;
            }
            if (aga2.aom() + f < this.syo) {
                this.hwi();
            }
        }
    }

    private void hwi() {
        this.syk = 2;
        this.syj = SFGamelogicInfo.sdz().getPhaseTwoHealthPercentageThreshold();
        this.ajp(true);
        if (this.sym != null) {
            nhv.acz(sxs, "beginPhaseTwo() Entering phase two, but invuln countdown timer already existed!");
            this.sym.stop();
        }
        if (this.syv.isEmpty()) {
            this.syl = 0;
            this.hwl();
            return;
        }
        this.syl = SFGamelogicInfo.sdz().getPhaseTwoInvulnerabilityDurationSeconds();
        this.hwj();
        nmc nmc2 = new nmc(this.sxy.gzm());
        nls nls2 = new nls(this.syl);
        if (this.syw != null) {
            this.aas(SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_SHIELDED, nmc2, nls2);
        } else {
            for (SFGUID sFGUID : this.hwr()) {
                this.aae(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_SHIELDED, nmc2, nls2);
            }
        }
        this.sym = new duc(1.0, this, 2);
        this.sym.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sym);
    }

    private void hwj() {
        cjc cjc2 = this.sxy.gdz();
        if (cjc2 == null) {
            return;
        }
        SFVector3 sFVector3 = cjc2.gaw().createCopy();
        sFVector3.add(new SFVector3(0.0f, 2.0f, 0.0f));
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("vcp_shield_start");
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = this.sxy.gwd();
        gsk2.TargetPosition = sFVector3;
        gsk2.ayt(true);
        gsk2.blt(0);
        this.MessageDelegator.abd(gsk2);
    }

    private void hwk() {
        cjc cjc2 = this.sxy.gdz();
        if (cjc2 == null) {
            return;
        }
        SFVector3 sFVector3 = cjc2.gaw().createCopy();
        sFVector3.add(new SFVector3(0.0f, 2.0f, 0.0f));
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("vcp_shield_end");
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = this.sxy.gwd();
        gsk2.TargetPosition = sFVector3;
        gsk2.ayt(false);
        this.MessageDelegator.abd(gsk2);
    }

    private void hwl() {
        this.syk = 3;
        this.ajp(false);
        nmc nmc2 = new nmc(this.sxy.gzm());
        if (this.syw != null) {
            this.aas(SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_SHIELD_LOST, nmc2);
        } else {
            for (SFGUID sFGUID : this.hwr()) {
                this.aae(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_SHIELD_LOST, nmc2);
            }
        }
    }

    private void ajs(float f) {
        SFGUID[] sFGUIDArray = this.hwr();
        if (sFGUIDArray.length == 0 && this.syw == null) {
            return;
        }
        aga aga2 = this.hwh();
        if (aga2 == null) {
            nhv.acz(sxs, "sendDamageNotificationsIfApplicable() null health attribute");
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.syh;
        float f2 = (aga2.aom() + f) / this.syf;
        int n = (int)(f2 * 100.0f);
        for (Integer n2 : this.syi) {
            if (n > n2) continue;
            if (d < (double)SFGamelogicInfo.sdz().getDamageNotificationCooldownSeconds() && this.syg <= n2) {
                return;
            }
            this.syg = n2;
            this.syh = this.MessageDelegator.fcs().TotalTime;
            nmc nmc2 = new nmc(this.sxy.gzm());
            nls nls2 = new nls(n2);
            if (this.syw != null) {
                this.aas(SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_HEALTH_THRESHOLD_CLAN, nmc2, nls2);
            } else {
                for (SFGUID sFGUID : sFGUIDArray) {
                    this.aae(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_HEALTH_THRESHOLD, nmc2, nls2);
                }
            }
            return;
        }
    }

    private void aas(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        this.aai(this.syw, sFChatConstants$ChatNotificationType, nlgArray);
    }

    private void aai(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
        euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj3.aaf(sFChatConstants$ChatNotificationType);
        euj3.agbe = nlgArray;
        gsz gsz2 = (gsz)this.MessageDelegator.aap(3599, this.GUID, net.bpgk);
        gsz2.ajud = euj3;
        gsz2.esz = sFGUID;
        this.MessageDelegator.abd(gsz2);
    }

    @Override
    public void aha(int n) {
        if (n == 0) {
            aga aga2 = this.hwh();
            if (aga2 == null) {
                return;
            }
            float f = aga2.aom() + this.syd / (float)this.sye;
            float f2 = this.syf * this.syj / 100.0f;
            aga2.aak(Math.min(f, f2));
        } else if (n == 2) {
            --this.syl;
            if (this.syl == 0) {
                this.sym.stop();
                this.sym = null;
                this.hwm();
                this.hwk();
                this.hwl();
            }
            this.sxy.gyx();
        } else {
            nhv.acz(sxs, this.hwo() + "onInterval() Unhandled timer tag " + n);
        }
    }

    private void hwm() {
        if (this.syn == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = this.syn;
        this.MessageDelegator.abd(gsm2);
        this.syn = null;
    }

    @Override
    public void agz(int n) {
        if (n == 1) {
            this.sxz = null;
            this.hwt();
        } else {
            nhv.acz(sxs, this.hwo() + "onTimerFinished() Unhandled timer tag " + n);
        }
    }

    private void hwn() {
        nhv.acv(sxs, this.hwo() + "setMaxHp() Entered");
        aga aga2 = this.hwh();
        if (aga2 == null) {
            nhv.acz(sxs, this.hwo() + "setMaxHp() null health attribute");
            return;
        }
        afu afu2 = aga2.aor();
        if (afu2 == null) {
            nhv.acz(sxs, this.hwo() + "setMaxHp() null max health attribute");
            return;
        }
        afu afu3 = ((aga)afu2).aor();
        if (afu3 == null) {
            nhv.acz(sxs, this.hwo() + "setMaxHp() null max max health attribute");
            return;
        }
        afu3.aak(this.syf);
        afu2.aak(this.syf);
        nhv.acv(sxs, this.hwo() + "setMaxHp() New max health set: " + this.syf);
    }

    private String hwo() {
        String string = this.sxy.gzm();
        return String.format("%s (%s)", new Object[]{string, this.sxy.gzk().getVillageType()});
    }

    public Long hwp() {
        return this.sys;
    }

    public void aac(csi csi2) {
        if (csi2.raa.length == 0) {
            return;
        }
        this.sys = csi2.qzy;
        this.syw = csi2.ngk;
        for (int i = 0; i < csi2.raa.length; ++i) {
            this.syv.add(new dfj(csi2.raa[i], csi2.rab[i]));
        }
        this.hwf();
        long l = this.sys + (long)SFGamelogicInfo.sdz().getOwnershipDurationSeconds() * 1000L - System.currentTimeMillis();
        double d = l / 1000L;
        nhv.acv(sxs, "restoreOwnersFromPersistence() Expiration (minutes): " + d / 60.0);
        this.sxz = new dud(d, this, 1);
        this.sxz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sxz);
    }

    public double hwq() {
        if (this.sxz == null) {
            return -1.0;
        }
        return this.sxz.fyr() - this.MessageDelegator.fcs().TotalTime;
    }

    public SFGUID[] hwr() {
        List list = this.syv;
        SFGUID[] sFGUIDArray = new SFGUID[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            sFGUIDArray[i] = ((dfj)list.get(i)).eut();
        }
        return sFGUIDArray;
    }

    public String[] hws() {
        List list = this.syv;
        String[] stringArray = new String[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            stringArray[i] = ((dfj)list.get(i)).getName();
        }
        return stringArray;
    }

    private void hwt() {
        nmc nmc2 = new nmc(this.sxy.gzm());
        if (this.syw != null) {
            this.aas(SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_OWNERSHIP_EXPIRED, nmc2);
        } else {
            for (dfj dfj2 : this.syv) {
                this.aae(dfj2.eut(), SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_VILLAGE_CONTROL_POINT_OWNERSHIP_EXPIRED, nmc2);
            }
        }
        this.syv.clear();
        this.syw = null;
        if (this.syr != null) {
            this.hwf();
        }
        this.sys = -1L;
        this.sxy.abu(this.syw, 1);
        this.sxy.gzn();
    }

    private void aae(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    public int hwu() {
        if (this.syk != 2) {
            return 0;
        }
        return this.syl;
    }

    public SFGUID hwv() {
        return this.syw;
    }
}

