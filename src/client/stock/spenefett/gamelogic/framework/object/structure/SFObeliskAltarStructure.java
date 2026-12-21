// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.structure.SFBuildingStructure;
import spenefett.gamelogic.framework.object.structure.SFObeliskAltarStructure$AltarStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFObeliskAltarStructure
extends SFBuildingStructure {
    private SFObeliskAltarStructure$AltarStatus yrv = SFObeliskAltarStructure$AltarStatus.INVULNERABLE;
    private double lnr = 0.0;
    private final double yrw = 180.0;
    private SFGUID yrx = null;
    private exe yry = null;
    private double yrz = 0.0;
    private boolean lon = false;
    private final double ysa = 1800.0;
    private dqm ysb;
    public static final int ysc = 1;
    private SFGUID ysd = null;

    @Override
    public void jiv() {
        super.jiv();
        this.yrv = SFObeliskAltarStructure$AltarStatus.INVULNERABLE;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 18751: {
                this.aaa((exe)sFMessageBase);
                return true;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                return true;
            }
            case 18753: {
                this.aaa((exg)sFMessageBase);
                return true;
            }
            case 19458: {
                this.aab((eqk)sFMessageBase);
                return true;
            }
            case 30724: {
                this.aaa((gcp)sFMessageBase);
                return true;
            }
        }
        return super.aaa(sFMessageBase, cgf2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18751: {
                this.aaa((exe)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 18753: {
                this.aaa((exg)sFMessageBase);
                break;
            }
            case 19458: {
                this.aab((eqk)sFMessageBase);
                break;
            }
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            case 30724: {
                this.aaa((gcp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cqy() {
        super.cqy();
        if (this.lon) {
            this.lon = false;
        }
        if (this.ysb != null) {
            this.ysb.cqy();
        }
    }

    private void aaa(exe exe2) {
        this.yrx = exe2.boo();
        if (!this.aab(exe2)) {
            return;
        }
        this.yry = exe2;
        this.aac(exe2);
    }

    private boolean aab(exe exe2) {
        if (this.yry != null) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_FAILED_GENERIC);
            this.bcn(exe2.aej());
            return false;
        }
        if (this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.CHALLENGE_COUNTING_DOWN)) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_FAILED_ALREADY_COUNTING_DOWN);
            this.bcn(exe2.aej());
            return false;
        }
        if (this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.VULNERABLE)) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_FAILED_ALREADY_VULNERABLE);
            this.bcn(exe2.aej());
            return false;
        }
        if (this.kwf.eca()) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_FAILED_ACTIVITY_WINDOW);
            this.bcn(exe2.aej());
            return false;
        }
        if (!this.jjb()) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_FAILED_NO_OBELISK);
            this.bcn(exe2.aej());
            return false;
        }
        return true;
    }

    private void aac(exe exe2) {
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), exe2.boo());
        fwz2.ResourceType = SFResourceConstants.vaz;
        fwz2.gjm = 1;
        this.MessageDelegator.abd(fwz2);
    }

    private void aaa(fxa fxa2) {
        if (!fxa2.aikt) {
            this.bcn(this.yrx);
        } else {
            this.bco(this.yry.aej());
        }
    }

    private void bcn(SFGUID sFGUID) {
        this.yrx = null;
        exf exf2 = this.bcq(sFGUID);
        exf2.avg(false);
        this.MessageDelegator.abd(exf2);
    }

    private void bco(SFGUID sFGUID) {
        this.yrv = SFObeliskAltarStructure$AltarStatus.CHALLENGE_COUNTING_DOWN;
        this.jjg();
        this.lnr = this.MessageDelegator.fcs().TotalTime;
        this.bcp(sFGUID);
        String string = this.kwf.dxa();
        nlg[] nlgArray = new nlg[]{new nly("Obelisk Altar"), new nly(string)};
        this.aay(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_ISSUED, nlgArray);
        this.yry = null;
    }

    private void bcp(SFGUID sFGUID) {
        exf exf2 = this.bcq(sFGUID);
        exf2.avg(true);
        this.MessageDelegator.abd(exf2);
    }

    private void aaa(exg exg2) {
        SFGUID sFGUID = exg2.boo();
        if (!this.jjb()) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_USE_NO_OBELISK, sFGUID);
            return;
        }
        if (!this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.VULNERABLE)) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_USE_NOT_VULNERABLE, sFGUID);
            return;
        }
        bmj bmj2 = this.kwc.dzg();
        int n = bmj2.dyr();
        this.aan(n, bmj2.dyq(), sFGUID);
        this.jjm();
        String string = this.kwf.dxa();
        this.aaz(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_USE_OBELISK_STOLEN, new nlg[]{new nly(string)});
        this.aao(n, bmj2.dyq(), sFGUID);
    }

    private void aan(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID2);
        fww2.ResourceTypes = new int[]{n};
        fww2.ahtg = new int[]{1};
        fww2.aikp = false;
        afm[] afmArray = new afm[1];
        afw afw2 = new afw();
        afw2.setType(4065);
        afw2.aae(sFGUID);
        afmArray[0] = afw2;
        fww2.aiko = new afn[]{new afn(afmArray)};
        this.MessageDelegator.abd(fww2);
    }

    private void aao(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(2);
        gcs2.avr(sFGUID);
        gcs2.avt(sFGUID2);
        gcs2.aeg(this.getPosition());
        gcs2.aai(n);
        gcs2.avs(this.dxr().dzm());
        this.MessageDelegator.abd(gcs2);
    }

    private SFVector3 getPosition() {
        return this.gbc().gdz().gaw();
    }

    @Override
    public void aab(eqk eqk2) {
        super.aab(eqk2);
        if (this.jjb()) {
            this.jix();
            this.jja();
            this.yrv = SFObeliskAltarStructure$AltarStatus.INVULNERABLE;
        } else {
            this.jiz();
        }
    }

    @Override
    public void jiw() {
        super.jiw();
        if (this.jjb()) {
            this.jix();
        } else {
            this.jiy();
        }
    }

    private void jix() {
        if (this.ysb == null) {
            this.ysb = new dqm(this);
            this.ysb.setMessageDelegator(this.MessageDelegator);
            this.ysb.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ysb);
            if (this.isEnabled()) {
                this.ysb.jkt();
            } else {
                this.ysb.cqy();
            }
        }
        this.ysb.cdf(this.jjc().dyr());
        this.ccy(this.jjc().dyr());
        this.afh(4066, this.jjl().dyr());
    }

    private void jiy() {
        if (this.ysb != null) {
            this.MessageDelegator.aoi(this.ysb.getGUID());
        }
        this.jjj();
        this.afh(4066, -1);
    }

    private void jiz() {
        if (this.jjb()) {
            return;
        }
        this.ccx(-2);
    }

    private void jja() {
        bmj bmj2 = this.jjc();
        if (bmj2 == null) {
            return;
        }
        int n = bmj2.dyr();
        this.ccx(n);
    }

    private void ccx(int n) {
        gco gco2 = (gco)this.MessageDelegator.aap(30723, this.getGUID(), net.bpau);
        gco2.avs(this.dxr().dzm());
        gco2.aai(n);
        this.MessageDelegator.abd(gco2);
    }

    private void aaa(gcp gcp2) {
        if (!gcp2.dwj()) {
            this.jjm();
            nhv.acz("SFObeliskAltarStructure", String.format("Obelisk manager failed to find an obelisk for this altar (%s). Destroying addon.", this.dxr().dzm()));
            return;
        }
        nhv.acv("SFObeliskAltarStructure", String.format("About to set obelisk GUID [%s] to altar [%s]", gcp2.bok(), this.dxr().dzm()));
        if (this.jjc() != null) {
            this.jjc().ajz(gcp2.bok());
        }
    }

    private boolean jjb() {
        bmj bmj2 = this.jjl();
        if (bmj2 == null) {
            return false;
        }
        if (bmj2.dyr() == -1) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(bmj2.dyr(), SFResourceConstants.vfy);
    }

    private bmj jjc() {
        if (!this.jjb()) {
            return null;
        }
        return this.jjl();
    }

    private exf bcq(SFGUID sFGUID) {
        return (exf)this.MessageDelegator.aap(18752, this.getGUID(), sFGUID);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.jjd()) {
            this.aca(sFGameTime);
            if (this.aby(sFGameTime)) {
                this.jje();
            }
        } else if (this.lon) {
            this.acb(sFGameTime);
            if (this.abz(sFGameTime)) {
                this.lon = false;
                this.jjf();
                if (this.ysb != null) {
                    this.ysb.jkt();
                }
            }
        }
    }

    private boolean jjd() {
        return this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.CHALLENGE_COUNTING_DOWN);
    }

    private boolean aby(SFGameTime sFGameTime) {
        return sFGameTime.TotalTime - this.lnr >= 180.0;
    }

    private boolean abz(SFGameTime sFGameTime) {
        return sFGameTime.TotalTime - this.yrz >= 1800.0;
    }

    private void jje() {
        this.yrv = SFObeliskAltarStructure$AltarStatus.VULNERABLE;
        this.jjg();
        String string = this.kwf.dxa();
        nlg[] nlgArray = new nlg[]{new nly("Obelisk Altar"), new nly(string)};
        this.aay(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CHALLENGER_CHALLENGE_COUNTDOWN_FINISHED, nlgArray);
        this.yrx = null;
        this.jjh();
    }

    private void jjf() {
        this.yrv = SFObeliskAltarStructure$AltarStatus.INVULNERABLE;
        this.jjg();
    }

    private void jjg() {
        this.afh(4069, this.yrv.ordinal());
    }

    @Override
    public SFCityElementAddOnAdditionValidationResult dyk() {
        if (this.lon) {
            return SFCityElementAddOnAdditionValidationResult.ALTAR_IS_RESTORING;
        }
        if (this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.CHALLENGE_COUNTING_DOWN)) {
            return SFCityElementAddOnAdditionValidationResult.ALTAR_IS_BEING_CHALLENGED;
        }
        if (this.yrv.equals((Object)SFObeliskAltarStructure$AltarStatus.VULNERABLE)) {
            return SFCityElementAddOnAdditionValidationResult.ALTAR_IS_VULNERABLE;
        }
        if (this.jjb()) {
            return SFCityElementAddOnAdditionValidationResult.ALTAR_ALREADY_HAS_AN_OBELISK;
        }
        return super.dyk();
    }

    private void jjh() {
        this.abf(352, -1.0f);
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        boolean bl = this.isEnabled();
        super.aaa(sFPhysicalObject, afu2);
        if (!bl && this.isEnabled()) {
            this.yrz = this.MessageDelegator.fcs().TotalTime;
            this.lon = true;
        }
    }

    private void aca(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime - this.lnr;
        double d2 = 180.0 - d;
        this.abf(4067, (float)d2);
    }

    private void acb(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime - this.yrz;
        double d2 = 1800.0 - d;
        this.abf(4068, (float)d2);
    }

    private SFGUID jji() {
        SFCityServer sFCityServer = this.dxv();
        if (sFCityServer == null) {
            return null;
        }
        return sFCityServer.dxf();
    }

    private void aaj(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.aay(sFChatConstants$ChatNotificationType, new nlg[0]);
    }

    private void aay(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        this.aaa(sFChatConstants$ChatNotificationType, nlgArray, this.yrx);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFGUID sFGUID) {
        this.aaa(sFChatConstants$ChatNotificationType, new nlg[0], sFGUID);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray, SFGUID sFGUID) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaz(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        SFGUID sFGUID = this.jji();
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(gse gse2) {
        if (gse2.hqo() == 1) {
            this.ysd = gse2.hjp;
        }
    }

    private void ccy(int n) {
        SFPhysicalObject sFPhysicalObject = this.gbc();
        String string = SFGamelogicInfo.sby().dww(n);
        if (this.ysd != null) {
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.aro(string);
        gsk2.TargetObjectGUID = sFPhysicalObject.gwd();
        gsk2.TargetPosition = sFPhysicalObject.gdz().gaw();
        gsk2.SourceRotation = sFPhysicalObject.gdz().gay();
        gsk2.IgnoreSubscriberGUID = null;
        gsk2.setDuration(-2.0);
        gsk2.ayt(true);
        gsk2.blt(1);
        this.MessageDelegator.abd(gsk2);
    }

    private void jjj() {
        if (this.ysd == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = this.ysd;
        this.MessageDelegator.abd(gsm2);
        this.ysd = null;
    }

    @Override
    public void dyf() {
        if (this.jjb()) {
            this.aab(this.jjc());
            this.jjj();
            this.jjm();
        }
        super.dyf();
    }

    private void aab(bmj bmj2) {
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(6);
        gcs2.avr(bmj2.dyq());
        gcs2.aeg(this.getPosition());
        gcs2.aai(bmj2.dyr());
        gcs2.avs(this.dxr().dzm());
        this.MessageDelegator.abd(gcs2);
    }
}

