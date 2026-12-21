// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.structure.SFBuildingStructure$OperationSubType;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bnh
extends SFCityServer {
    private bne lcp;
    private bnd lcq;
    private dtz lcr;
    private Map lcs = ner.rzk();
    private float lct = Float.MAX_VALUE;
    private boolean cmsp = false;
    private static final int cmsq = -2;
    private int cmsr = -2;
    private boolean cmss = false;
    private boolean chli = false;
    private Map chlj = ner.rzk();
    private static final double chlk = 60.0;
    private final rhg cmst = new rhg(60000L);
    private dud cmsu = null;
    private final dub cmsv = new rha(this);

    public bnh(SFCityType sFCityType) {
        this.aaa(sFCityType);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18755: {
                this.aaa((exa)sFMessageBase);
                break;
            }
            case 18690: {
                this.aaa((exp)sFMessageBase);
                break;
            }
            case 23300: {
                this.aac((emd)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 18757: {
                this.aaa((evl)sFMessageBase);
                break;
            }
            case 18765: {
                this.aab((qsn)sFMessageBase);
                break;
            }
            case 18766: {
                this.aab((qsl)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 17416: {
                if (rov.aat((eon)sFMessageBase)) {
                    this.aaj((eon)sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(evl evl2) {
        nhv.acv("SFFactionCityServer", "handleCityAreaOfInterestPlayerEventMessage: Handling event of type " + evl2.goz);
        switch (evl2.goz) {
            case 0: {
                this.aad(evl2);
                break;
            }
            case 1: {
                this.aae(evl2);
                break;
            }
            case 2: {
                this.aah(evl2);
                break;
            }
            default: {
                nhv.acz("SFFactionCityServer", "handleCityAreaOfInterestPlayerEventMessage: Unhandled event type " + evl2.goz);
            }
        }
    }

    private void aah(evl evl2) {
        if (evl2.agej == null || this.lcp == null) {
            return;
        }
        if (!rkb.aab(this.dxc(), this.dxb(), evl2.ageo)) {
            return;
        }
        this.lcp.ewf(evl2.agej.getObjectSpaceGUID());
    }

    private void aad(evl evl2) {
        if (!this.eaf()) {
            return;
        }
        float f = niu.six().siy();
        if (f > SFGamelogicInfo.sdx().getProsperityChanceForHarvesting()) {
            return;
        }
        float f2 = SFGamelogicInfo.sdx().getProsperityGainedForHarvesting();
        float f3 = this.afv(f2);
    }

    private void aae(evl evl2) {
        if (!this.eaf()) {
            return;
        }
        float f = SFResourceConstants.bry(evl2.agen);
        float f2 = SFGamelogicInfo.sdx().getProsperityRewardForMonsterByHp(f);
        float f3 = this.afv(f2);
    }

    private float afv(float f) {
        float f2 = nhd.aax(this.kzu + f, 0.0f, this.lct);
        float f3 = f2 - this.kzu;
        if (f3 == 0.0f) {
            nhv.acv("SFFactionCityServer", "changeProsperity: No actual change");
            return 0.0f;
        }
        float f4 = this.kzu;
        this.kzu += f3;
        this.kzv = Math.max(0.0f, this.kzv + f3);
        if (f3 > 0.0f) {
            this.acc(f4, this.kzu);
            this.eed();
        }
        nhv.acv("SFFactionCityServer", String.format("changeProsperity: Prosperity changed by %f, new total %f, new unspent %f, max %f", Float.valueOf(f3), Float.valueOf(this.kzu), Float.valueOf(this.kzv), Float.valueOf(this.lct)));
        return f3;
    }

    private void eed() {
        float f = SFGamelogicInfo.sdx().getMinimumUnspentProsperityForBuildingCheck();
        if (this.kzv < f) {
            return;
        }
        nhv.acv("SFFactionCityServer", String.format("onProsperityIncreased: Unspent prosperity %f is above threshold, running building checks", Float.valueOf(this.kzv)));
        List list = this.eba();
        ArrayList arrayList = ner.rzj();
        float f2 = this.kzv;
        StringBuilder stringBuilder = null;
        int n = 0;
        int n2 = 0;
        for (exx exx2 : list) {
            int n3;
            float f3 = this.auq(exx2.ResourceType);
            if (f3 > this.kzv) continue;
            bmi bmi2 = this.auh(exx2.kwd);
            int n4 = n3 = bmi2 == null ? -1 : bmi2.dxx();
            if (!this.auj(exx2.kwd)) {
                ++n2;
                continue;
            }
            this.kzv -= f3;
            arrayList.add(this.alf(exx2.ResourceType, n3 + 1));
            if (stringBuilder == null) {
                stringBuilder = new StringBuilder();
            } else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(SFGamelogicInfo.sby().dww(exx2.ResourceType));
            stringBuilder.append(" (element ").append(exx2.kwd);
            stringBuilder.append(String.format(", cost %.1f", Float.valueOf(f3)));
            stringBuilder.append(")");
            ++n;
        }
        this.ahz(arrayList);
        if (n > 0) {
            this.chli = false;
            nhv.aav(2, "SFFactionCityServer", String.format("onProsperityIncreased: build check fired for %s -- unspent %.1f over threshold %.1f, built %d: %s, %d affordable refused, unspent remaining %.1f", this.dxa(), Float.valueOf(f2), Float.valueOf(f), n, stringBuilder.toString(), n2, Float.valueOf(this.kzv)));
            return;
        }
        if (!this.chli) {
            this.chli = true;
            nhv.aav(2, "SFFactionCityServer", String.format("onProsperityIncreased: build check fired for %s -- unspent %.1f over threshold %.1f, built 0 (%d affordable refused, rest unaffordable); latched, repeats logged at debug until something is built", this.dxa(), Float.valueOf(f2), Float.valueOf(f), n2));
            return;
        }
        nhv.acv("SFFactionCityServer", "onProsperityIncreased: still nothing affordable");
    }

    float auq(int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        return njb2.sjg() * SFGamelogicInfo.sdx().getProsperityCostMultiplier();
    }

    private void aab(qsn qsn2) {
        this.aal("handleHoldingRefreshRequestMessage", qsn2.chlz);
        this.bqs(qsn2.aej());
    }

    private void bqs(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.acz("SFFactionCityServer", "sendHoldingWindow: no requester to answer, dropping the snapshot");
            return;
        }
        qso qso2 = (qso)this.MessageDelegator.aap(18764, this.getGUID(), sFGUID);
        qso2.chlz = this.getGUID();
        qso2.lbi = this.dxa() == null ? "" : this.dxa();
        qso2.chmg = this.dxi() == null ? -1 : this.dxi().ordinal();
        qso2.afsf = this.eae() == null ? SFRaceAlliance.UNKNOWN.ordinal() : this.eae().ordinal();
        qso2.kzu = this.kzu;
        qso2.kzv = this.kzv;
        qso2.lct = this.lct;
        qso2.chmh = SFGamelogicInfo.sdx().getMinimumUnspentProsperityForBuildingCheck();
        this.aab(qso2);
        this.MessageDelegator.abd(qso2);
    }

    private void aab(qso qso2) {
        List list = this.eba();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        ArrayList arrayList4 = ner.rzj();
        for (exx exx2 : list) {
            if (!(SFGamelogicInfo.sby().dxj(exx2.ResourceType) instanceof njb)) {
                nhv.aav(4, "SFFactionCityServer", "fillBuildableArrays: no resource list item for structure resource type " + exx2.ResourceType + " in " + this.dxa() + " -- dropped from all four window arrays so they stay index-aligned.");
                continue;
            }
            arrayList.add(SFGamelogicInfo.dxd(exx2.ResourceType));
            arrayList2.add(Float.valueOf(this.auq(exx2.ResourceType)));
            arrayList3.add(exx2.kwz);
            arrayList4.add(exx2.kwu);
        }
        qso2.chmk = arrayList.toArray(new String[arrayList.size()]);
        qso2.chml = new float[arrayList2.size()];
        qso2.chmm = new int[arrayList3.size()];
        qso2.chmn = new int[arrayList4.size()];
        for (int i = 0; i < arrayList2.size(); ++i) {
            qso2.chml[i] = ((Float)arrayList2.get(i)).floatValue();
            qso2.chmm[i] = (Integer)arrayList3.get(i);
            qso2.chmn[i] = (Integer)arrayList4.get(i);
        }
    }

    private void acc(float f, float f2) {
        if (!SFGamelogicInfo.sdx().isAnnounceProsperityMilestones()) {
            return;
        }
        float f3 = SFGamelogicInfo.sdx().getProsperityMilestoneInterval();
        if (f3 <= 0.0f) {
            return;
        }
        long l = (long)Math.floor(f / f3);
        long l2 = (long)Math.floor(f2 / f3);
        if (l2 <= l) {
            return;
        }
        float f4 = (float)l2 * f3;
        this.aag(this.aba(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_PROSPERITY_MILESTONE, new nmc(this.dxa()), new nls((int)f4)));
    }

    private void ahz(List list) {
        if (list.isEmpty()) {
            return;
        }
        if (!SFGamelogicInfo.sdx().isAnnounceStructuresBuilt()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < list.size(); ++i) {
            if (i > 0) {
                arrayList.add(new nly(", "));
            }
            arrayList.add((nlg)list.get(i));
        }
        this.aag(this.aba(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_STRUCTURE_BUILT, new nmc(this.dxa()), new nlt(arrayList), new nls(Math.round(this.kzv))));
    }

    private nlg alf(int n, int n2) {
        nlg nlg2 = null;
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (ngx2 != null) {
            nlg2 = ngx2.getNameUtterance();
        }
        if (nlg2 == null) {
            nlg2 = new nly("Structure");
        }
        if (n2 <= 0) {
            return nlg2;
        }
        return new nlt(nlg2, new nly(" (level "), new nls(n2 + 1), new nly(")"));
    }

    private euj aba(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), null);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        return euj2;
    }

    private void aag(euj euj2) {
        SFRaceAlliance sFRaceAlliance = this.eae();
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            nhv.acv("SFFactionCityServer", "sendNotificationToOwningAlliance: " + this.dxa() + " has no owning race alliance (" + String.valueOf((Object)sFRaceAlliance) + "), dropping " + String.valueOf((Object)euj2.ehp()));
            return;
        }
        nhv.acv("SFFactionCityServer", "sendNotificationToOwningAlliance: " + this.dxa() + " sending " + String.valueOf((Object)euj2.ehp()) + " to race alliance " + String.valueOf((Object)sFRaceAlliance) + " - ONLY members of that alliance will see it.");
        euj2.bfa((SFGUID)net.bpav.get((Object)sFRaceAlliance));
        this.MessageDelegator.abd(euj2);
    }

    private void aab(qsl qsl2) {
        SFGUID sFGUID = qsl2.aej();
        if (sFGUID == null) {
            nhv.acz("SFFactionCityServer", "handleHoldingDeclareRequestMessage: no sender to answer, dropping the request");
            return;
        }
        this.aal("handleHoldingDeclareRequestMessage", qsl2.chlz);
        if (this.dxi() == null || !this.dxi().isFaction()) {
            this.aaa(sFGUID, qsl2.chlm, false, 1);
            return;
        }
        if (!this.eaf()) {
            this.aaa(sFGUID, qsl2.chlm, false, 2);
            return;
        }
        this.bqt(sFGUID);
        int n = ++this.dah;
        this.chlj.put(n, new qoq(sFGUID, qsl2.chlm, this.MessageDelegator.fcs().TotalTime));
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(n);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        qoq qoq2 = (qoq)this.chlj.remove(erz2.hqo());
        if (qoq2 == null) {
            super.receiveMessage(erz2);
            return;
        }
        SFGUID sFGUID = qoq2.chll;
        if (this.dxi() == null || !this.dxi().isFaction()) {
            this.aaa(sFGUID, qoq2.chlm, false, 1);
            return;
        }
        if (!this.eaf()) {
            this.aaa(sFGUID, qoq2.chlm, false, 2);
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(erz2.axu());
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN || sFRaceAlliance != this.eae()) {
            this.aaa(sFGUID, qoq2.chlm, false, 3);
            return;
        }
        SFVector3 sFVector3 = erz2.getPosition();
        if (sFVector3 == null || this.dxc() == null) {
            nhv.aav(4, "SFFactionCityServer", "handleCharacterNamedPropertiesResponseMessage: no position for " + String.valueOf(sFGUID) + " or for holding " + this.dxa() + " -- declaration refused as out of range.");
            this.aaa(sFGUID, qoq2.chlm, false, 4);
            return;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3.x, 0.0f, sFVector3.z);
        SFVector3 sFVector33 = new SFVector3(this.dxc().x, 0.0f, this.dxc().z);
        float f = SFGamelogicInfo.sdx().getProsperityRange();
        if (sFVector33.distanceLength(sFVector32) > f) {
            this.aaa(sFGUID, qoq2.chlm, false, 4);
            return;
        }
        nhv.aav(3, "SFFactionCityServer", "handleCharacterNamedPropertiesResponseMessage: accepted declaration from " + erz2.avw() + " " + erz2.avy() + " (" + String.valueOf(sFGUID) + ") to " + this.dxa() + ".");
        this.aaa(sFGUID, qoq2.chlm, true, 0);
        this.bqs(sFGUID);
    }

    private void aaa(SFGUID sFGUID, long l, boolean bl, int n) {
        qsm qsm2 = (qsm)this.MessageDelegator.aap(18767, this.getGUID(), sFGUID);
        qsm2.sji = bl;
        qsm2.chmf = n;
        qsm2.chlm = l;
        this.MessageDelegator.abd(qsm2);
    }

    private void bqt(SFGUID sFGUID) {
        double d = this.MessageDelegator.fcs().TotalTime;
        Iterator iterator = this.chlj.entrySet().iterator();
        while (iterator.hasNext()) {
            qoq qoq2 = (qoq)iterator.next().getValue();
            if (qoq2 == null) {
                iterator.remove();
                continue;
            }
            if (d - qoq2.chln > 60.0) {
                iterator.remove();
                continue;
            }
            if (sFGUID == null || !sFGUID.equals(qoq2.chll)) continue;
            iterator.remove();
        }
    }

    private void aal(String string, SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.equals(this.getGUID())) {
            return;
        }
        nhv.aav(4, "SFFactionCityServer", string + ": request names holding " + String.valueOf(sFGUID) + " but was delivered to " + String.valueOf(this.getGUID()) + " (" + this.dxa() + ") -- answering for this holding.");
    }

    private void aaa(fxa fxa2) {
        this.aaa(fxa2, (exp)this.kzd.get(fxa2.hqo()));
    }

    private void aac(emd emd2) {
        exp exp2 = (exp)this.lcs.remove(emd2.hqo());
        if (exp2 == null) {
            return;
        }
        this.aaa(exp2, emd2);
    }

    private void aaa(exp exp2, emd emd2) {
        exq exq2 = (exq)this.MessageDelegator.aap(18695, this.getGUID(), exp2.aej());
        this.MessageDelegator.aab(exp2, exq2);
        boolean bl = exp2.kty();
        if (!bl) {
            nhv.acz("SFCityServer", "handleRaceAllianceCityStructureModifyRequestMessage(): Unhandled operation type " + exp2.kkn());
            exq2.cib(12);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (!this.eaf()) {
            exq2.cib(12);
            this.MessageDelegator.abd(exq2);
            return;
        }
        bmi bmi2 = this.auh(exp2.ktt());
        if (bmi2 == null || bmi2.dyi() == null) {
            exq2.cib(7);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (bmi2.dyb()) {
            exq2.cib(6);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (!bmi2.acr(this.MessageDelegator.fcs().TotalTime)) {
            float f = bmi2.acs(this.MessageDelegator.fcs().TotalTime);
            exq2.cib(4);
            exq2.arm(f);
            this.MessageDelegator.abd(exq2);
            return;
        }
        int n = bmi2.dyi().jkg();
        if (!SFDarkfallAlignmentRules.aaa(this.eae(), SFDarkfallConstants.aar(emd2.drp), emd2.fxx, emd2.izm, n)) {
            exq2.cib(14);
            this.MessageDelegator.abd(exq2);
            return;
        }
        int n2 = SFDarkfallAlignmentRules.aaa(n, SFBuildingStructure$OperationSubType.ADD_ADDON);
        if (emd2.dak < n2) {
            exq2.cib(15);
            this.MessageDelegator.abd(exq2);
            return;
        }
        SFCityElementAddOnAdditionValidationResult sFCityElementAddOnAdditionValidationResult = this.aab(bmi2);
        if (sFCityElementAddOnAdditionValidationResult != SFCityElementAddOnAdditionValidationResult.OK) {
            exq2.cib(sFCityElementAddOnAdditionValidationResult.getCityStructureModifyResponseMessageResult());
            this.MessageDelegator.abd(exq2);
            return;
        }
        int n3 = exp2.getResourceType();
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n3);
        if (njb2 == null) {
            exq2.cib(12);
            this.MessageDelegator.abd(exq2);
            return;
        }
        int n4 = emd2.hqo();
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), exp2.kle());
        fwz2.ResourceType = n3;
        fwz2.gjm = 1;
        fwz2.blt(n4);
        this.kzd.put(n4, exp2);
        this.MessageDelegator.abd(fwz2);
    }

    private void aaa(exp exp2) {
        int n = ++this.dah;
        this.lcs.put(n, exp2);
        emc emc2 = (emc)this.MessageDelegator.aap(23299, this.getGUID(), exp2.kle());
        emc2.blt(n);
        this.MessageDelegator.abd(emc2);
    }

    @Override
    public void ebi() {
        if (this.eae() == null) {
            return;
        }
        if (this.eae() == SFRaceAlliance.UNKNOWN) {
            return;
        }
        gmv gmv2 = (gmv)this.MessageDelegator.aap(30981, this.getGUID(), (SFGUID)net.bpav.get((Object)this.eae()));
        gmv2.lms = this.getGUID();
        this.MessageDelegator.abd(gmv2);
    }

    @Override
    public void eag() {
        super.eag();
        if (this.lcp == null) {
            return;
        }
        this.lcp.edo();
    }

    @Override
    public void eah() {
        super.eah();
        this.afv(-SFGamelogicInfo.sdx().getProsperityLossForGuardTowerDisable());
        if (this.lcp == null) {
            return;
        }
        this.lcp.edp();
    }

    private void aaa(exa exa2) {
        if (!exa2.isValid()) {
            this.aaa(exa2, false);
            nhv.acz("SFCityServer", "handleCityRaceAllianceTakeOverRequestMessage: Invalid request");
            return;
        }
        if (exa2.ktp()) {
            if (this.eae() == SFRaceAlliance.UNKNOWN) {
                this.aaa(exa2, false);
                nhv.acz("SFCityServer", "handleCityRaceAllianceTakeOverRequestMessage: Trying to go from neutral to neutral");
                return;
            }
            this.ebg();
            this.aaa(exa2, true);
        } else {
            SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(exa2.ktn());
            if (sFRaceAlliance == this.eae()) {
                this.aaa(exa2, false);
                nhv.acz("SFCityServer", String.format("handleCityRaceAllianceTakeOverRequestMessage: Trying to go from race alliance %s to %s", new Object[]{sFRaceAlliance, this.eae()}));
                return;
            }
            SFRaceAlliance sFRaceAlliance2 = this.eae();
            this.aaf(sFRaceAlliance);
            this.aaa(exa2, true);
            this.ebd();
            String string = "unknown";
            if (this.lcp != null && this.lcp.getGUID().equals(exa2.aej())) {
                string = "bindstone_killed";
            } else if (exa2.aej() != null && net.bmu(exa2.aej())) {
                string = "gm_change_owner";
            }
            this.aaa("captured", sFRaceAlliance2, this.eae(), string);
        }
    }

    @Override
    public void ebg() {
        SFRaceAlliance sFRaceAlliance = this.eae();
        boolean bl = this.eaf();
        super.ebg();
        if (bl && this.eae() != sFRaceAlliance) {
            this.aaa("neutral", sFRaceAlliance, this.eae(), "reset");
        }
        if (bl && this.eae() != sFRaceAlliance && this.lcp != null) {
            this.lcp.wri();
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (rpd.aaa(sFMiddlewareMessage, "faction holding '" + this.dxa() + "' (" + String.valueOf(this.getGUID()) + ")")) {
            return;
        }
        if (rjw.aaa(this.MessageDelegator, sFMiddlewareMessage, "faction holding '" + this.dxa() + "' (" + String.valueOf(this.getGUID()) + ")")) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private void aaa(String string, SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, String string2) {
        String string3 = rpd.aaa(this.dxa(), this.getGUID(), String.valueOf((Object)this.kvk), string, sFRaceAlliance, sFRaceAlliance2, string2, this.gqn);
        rpd.aaa(this.MessageDelegator, this.getGUID(), string3);
    }

    private void aaf(SFRaceAlliance sFRaceAlliance) {
        this.aaa(sFRaceAlliance, false);
    }

    private void aaa(SFRaceAlliance sFRaceAlliance, boolean bl) {
        Object object;
        if (this.eae() == sFRaceAlliance && !bl) {
            nhv.acz("SFCityServer", "changeCityOwner: Tried to change to the same faction. City: " + this.dxa());
            return;
        }
        if (sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            object = (gmw)this.MessageDelegator.aap(30982, this.getGUID(), (SFGUID)net.bpav.get((Object)sFRaceAlliance));
            ((gmw)object).jmw = this.kys.ehs();
            ((gmw)object).lms = this.getGUID();
            ((gmw)object).gql = this.gql;
            ((gmw)object).gqn = this.gqn;
            ((gmw)object).gqo = this.gqo;
            ((gmw)object).gqj = 0;
            ((gmw)object).lmv = this.kys.gwr();
            ((gmw)object).afse = this.kvk.ordinal();
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        if (!bl) {
            this.ebi();
            this.ebk();
            this.ebe();
        }
        object = this.eae();
        this.aad(sFRaceAlliance);
        this.kys.jii();
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().jkf();
        }
        this.kys.fbo();
        this.kze.dxj();
        if (sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            if (this.lcp != null) {
                this.lcp.wgi();
            }
            this.ebf();
        }
        if (this.lcq != null) {
            this.lcq.aaa((SFRaceAlliance)((Object)object), this.eae());
        }
        this.eak();
        if (!bl && this.lcp != null) {
            this.lcp.wri();
        }
    }

    private void aaa(exa exa2, boolean bl) {
        exb exb2 = (exb)this.MessageDelegator.aap(18756, this.getGUID(), exa2.aej());
        this.MessageDelegator.aab(exa2, exb2);
        exb2.avm(bl);
        this.MessageDelegator.abd(exb2);
    }

    @Override
    public void ebb() {
        super.ebb();
        this.lcp.aaa(this.kzq.ecx());
    }

    @Override
    public void aaa(float f, SFGUID sFGUID, boolean bl) {
        super.aaa(f, sFGUID, bl);
        this.lcp.aab(f, sFGUID, bl);
    }

    @Override
    public void aad(mbk mbk2) {
        this.aaa(SFRaceAlliance.getRaceAllianceFromOrdinal(mbk2.afsf), true);
    }

    @Override
    public void aaa(int n, float f, SFGUID sFGUID, boolean bl, float f2) {
        super.aaa(n, f, sFGUID, bl, f2);
        this.lcp.aab(n, f, sFGUID, bl, f2);
    }

    @Override
    public void eam() {
        this.lcr = new dtz();
        this.lcr.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcr);
        this.eef();
        this.eee();
        super.eam();
    }

    @Override
    public void ean() {
        this.kzq = new bng(this);
        this.kzq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.kzq);
    }

    @Override
    public boolean aab(mbk mbk2) {
        return mbk2.qsg();
    }

    private void eee() {
        if (!this.dxi().isFaction()) {
            return;
        }
        this.lcq = new bnd(this, this.lcr.getGUID());
        this.lcq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcq);
    }

    private void eef() {
        Set set2 = ner.rzl();
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dxr().dzt()) continue;
            set2.add(bmi2);
        }
        this.lcp = new bne(this, set2, this.lcr.getGUID());
        this.lcp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcp);
    }

    private void aaj(eon eon2) {
        int n = eon2.hqo();
        if (n == 3210330) {
            this.aak(eon2);
        } else if (n == 3210333) {
            this.aal(eon2);
        } else {
            nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeCarrier() " + this.dxa() + ": dropping siege tag " + n + " from " + String.valueOf(eon2.aej()));
        }
    }

    private void aak(eon eon2) {
        long l;
        SFGUID sFGUID = eon2.aej();
        if (sFGUID == null) {
            nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeDeclare() " + this.dxa() + ": a declaration without a sender, dropped");
            return;
        }
        int n = rov.aav(eon2);
        int n2 = rov.aau(eon2);
        String string = rov.aaw(eon2);
        SFGUID sFGUID2 = eon2.auz();
        int n3 = this.aae(n2, sFGUID2, this.cmst.adz(l = System.currentTimeMillis()));
        if (n3 != 0) {
            nhv.aav(2, "SFFactionCityServer", "handleFactionSiegeDeclare() " + this.dxa() + ": refused " + string + " (alliance " + n2 + "), " + rhn.nameOf(n3));
            this.aap(sFGUID, n, n3);
            return;
        }
        if (net.cdvn == null) {
            nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeDeclare() " + this.dxa() + ": no territory control manager, the faction cooldown cannot be reserved");
            this.aap(sFGUID, n, 10);
            return;
        }
        int n4 = rhj.aan(this.eae());
        rhh rhh2 = this.cmst.aaa(sFGUID, sFGUID2, n, n2, n4, l);
        if (rhh2 == null) {
            this.aap(sFGUID, n, 12);
            return;
        }
        eon eon3 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        rov.aaa(eon3, n4, this.dxa(), rhh2.cmts);
        this.MessageDelegator.abd(eon3);
        this.ewk(rhh2.cmts);
        nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeDeclare() " + this.dxa() + ": " + string + " (alliance " + n2 + ") declares on defender " + n4 + "; reserving the faction cooldown (reserve " + rhh2.cmts + ")");
    }

    private void aal(eon eon2) {
        int n = rov.aav(eon2);
        int n2 = rov.abb(eon2);
        boolean bl = rov.aaz(eon2);
        rhh rhh2 = this.cmst.wrw();
        int n3 = rov.aau(eon2);
        String string = rov.aax(eon2);
        if (rhh2 != null && rhh2.cmts == n && !rhi.aaa(rhh2.cmtr, this.dxa(), n3, string)) {
            boolean bl2 = rhi.abf(bl, this.cmst.ewq(n));
            if (bl2) {
                this.aam(eon2);
            }
            nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": the answer to reserve " + n + " (result " + n2 + ") echoes defender " + n3 + " holding '" + string + "', but the declaration parked under it is against defender " + rhh2.cmtr + " here; treated as stale" + (bl2 ? ", cooldown released" : ""));
            return;
        }
        rhh rhh3 = this.cmst.ewo(n);
        if (rhh3 == null) {
            if (rhi.abf(bl, this.cmst.ewq(n))) {
                this.aam(eon2);
                nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": grant for reserve " + n + " arrived after its declaration was answered; cooldown released");
            } else {
                nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": ignoring the answer to reserve " + n + " (result " + n2 + "), nothing is parked under it");
            }
            return;
        }
        this.wrt();
        int n4 = rhi.ews(n2);
        if (!bl || n4 != 0) {
            int n5 = n4 != 0 ? n4 : 10;
            nhv.aav(2, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": cooldown reserve " + n + " refused (result " + n2 + ")");
            this.aad(rhh3.cmtn, rhh3.cmtp, n5, rhi.amz(n2, rov.aaq(eon2)));
            return;
        }
        int n6 = rhi.abq(this.aae(rhh3.cmtq, rhh3.cmto, false), rhh3.cmtr, rhj.aan(this.eae()));
        bne bne2 = this.wrv();
        if (!(n6 != 0 || bne2 != null && bne2.ewg(rhh3.cmtq))) {
            n6 = 8;
        }
        if (n6 != 0) {
            this.aam(eon2);
            nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": cooldown granted but the declaration failed its re-check (" + rhn.nameOf(n6) + "); cooldown released");
            this.aap(rhh3.cmtn, rhh3.cmtp, n6);
            return;
        }
        this.cmst.ewp(n);
        nhv.aav(4, "SFFactionCityServer", "handleFactionSiegeReserveResult() " + this.dxa() + ": faction siege declared by alliance " + rhh3.cmtq + " on defender " + rhh3.cmtr);
        this.aad(rhh3.cmtn, rhh3.cmtp, 0, 0);
    }

    void ewj(int n) {
        rhh rhh2 = this.cmst.ewo(n);
        if (rhh2 == null) {
            return;
        }
        this.cmsu = null;
        nhv.aav(4, "SFFactionCityServer", "onFactionSiegeReserveTimeout() " + this.dxa() + ": no answer to cooldown reserve " + n + "; declaration refused");
        this.aad(rhh2.cmtn, rhh2.cmtp, 10, 0);
    }

    private int aae(int n, SFGUID sFGUID, boolean bl) {
        dty dty2 = this.buw(sFGUID);
        bne bne2 = this.wrv();
        return rhf.aaa(this.dxi() != null && this.dxi().isFaction(), this.eaf(), rhj.aan(this.eae()), n, rhi.aae(dty2 != null, dty2 != null && dty2.isLawful(), dty2 != null && dty2.ayv()), dty2 != null, this.wrq(), this.wrr(), this.wrf(), rhi.abe(bl, bne2 != null && bne2.wqy()));
    }

    private dty buw(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (dty dty2 : this.eeg()) {
            if (dty2 == null || !sFGUID.equals(dty2.boo())) continue;
            return dty2;
        }
        return null;
    }

    private void aap(SFGUID sFGUID, int n, int n2) {
        this.aad(sFGUID, n, n2, rhi.aaa(n2, this.wrs(), this.wrr()));
    }

    private int wrs() {
        return this.kzq == null ? 0 : this.ecv();
    }

    private void aad(SFGUID sFGUID, int n, int n2, int n3) {
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID);
        rov.aaa(eon2, n, n2, n3, this.dxa());
        this.MessageDelegator.abd(eon2);
    }

    private void aam(eon eon2) {
        if (net.cdvn == null) {
            return;
        }
        eon eon3 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        rov.aaa(eon3, rov.aau(eon2), rov.aax(eon2), rov.abe(eon2));
        this.MessageDelegator.abd(eon3);
    }

    private void ewk(int n) {
        this.wrt();
        double d = SFGamelogicInfo.yrp().getReserveTimeoutSeconds();
        if (d <= 0.0) {
            d = 10.0;
        }
        this.cmsu = new dud(d * 1.0, this.cmsv, n);
        this.cmsu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cmsu);
    }

    private void wrt() {
        if (this.cmsu == null) {
            return;
        }
        this.cmsu.jod();
        this.cmsu = null;
    }

    public Set eeg() {
        if (this.lcq == null) {
            return ner.rzl();
        }
        return this.lcq.edl();
    }

    public int ecv() {
        return this.kzq.ecv();
    }

    @Override
    public boolean wqp() {
        boolean bl;
        boolean bl2 = bl = this.eaf() && qbx.apd(this.wru(), this.eae().ordinal());
        if (bl != this.cmss) {
            this.cmss = bl;
            nhv.aav(4, "SFFactionCityServer", "isGatewayGlyphHeldByRival() " + this.dxa() + (bl ? ": gateway glyph held by a rival, guard tower regen reduced" : ": gateway glyph no longer held by a rival, guard tower regen restored"));
        }
        return bl;
    }

    private int wru() {
        SFTerritoryHoldingDef sFTerritoryHoldingDef;
        if (this.cmsr != -2) {
            return this.cmsr;
        }
        String string = this.dxa();
        if (string == null || string.trim().isEmpty()) {
            return -1;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        SFTerritoryHoldingDef sFTerritoryHoldingDef2 = sFTerritoryHoldingDef = sFTerritoryMapConfig == null ? null : sFTerritoryMapConfig.getHoldingByName(string.trim());
        if (sFTerritoryHoldingDef == null) {
            this.cmsr = -1;
            return this.cmsr;
        }
        this.cmsr = sFTerritoryMapConfig.getGatewayTerritoryTileIndex(sFTerritoryHoldingDef);
        if (this.cmsr != qbx.cmv(sFTerritoryHoldingDef.Tile)) {
            nhv.aav(4, "SFFactionCityServer", "getTerritoryTileIndex() " + string + ": tile " + sFTerritoryHoldingDef.Tile + " is not in gateway " + sFTerritoryHoldingDef.Gateway + "'s territory in territory_map.xml; following the gateway (grid index " + this.cmsr + ")");
        }
        return this.cmsr;
    }

    public boolean bvt(boolean bl) {
        if (!(this.kzq instanceof bng)) {
            return false;
        }
        ((bng)this.kzq).aad(bl ? SFCityServer$InvulnerableState.Active : SFCityServer$InvulnerableState.Invulnerable);
        nhv.aav(2, "SFFactionCityServer", "adminForceVulnerabilityState() " + this.dxa() + " -> " + (bl ? "VULNERABLE WINDOW (shielded)" : "INVULNERABLE"));
        return true;
    }

    public boolean eth(int n) {
        if (this.lcp == null) {
            return false;
        }
        nhv.aav(2, "SFFactionCityServer", "adminBreakOneGuardTower() " + this.dxa() + " towers: " + this.lcp.whv());
        return this.lcp.eth(n);
    }

    public boolean ewl(int n) {
        if (this.lcp == null) {
            return false;
        }
        boolean bl = this.lcp.ewh(n);
        nhv.aav(2, "SFFactionCityServer", "adminForceFactionSiegeDeclare() " + this.dxa() + " attacker alliance " + n + " -> " + (bl ? "DECLARED" : "refused"));
        return bl;
    }

    public boolean wrd() {
        if (this.lcp == null) {
            return false;
        }
        boolean bl = this.lcp.wrd();
        nhv.aav(2, "SFFactionCityServer", "adminAdvanceFactionSiegePhase() " + this.dxa() + " -> " + (bl ? "advanced" : "no siege running"));
        return bl;
    }

    public int why() {
        if (!(this.kzq instanceof bng)) {
            return 0;
        }
        return ((bng)this.kzq).why();
    }

    public bne wrv() {
        return this.lcp;
    }

    public boolean wrf() {
        return this.lcp != null && this.lcp.wrf();
    }

    public int wrg() {
        if (this.lcp == null) {
            return -1;
        }
        return this.lcp.wrg();
    }

    public boolean wrh() {
        return this.lcp != null && this.lcp.wrh();
    }

    public void bwe(boolean bl) {
        this.cmsp = bl;
        if (this.kzl == null) {
            return;
        }
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dxr().dzt() || bmi2.dyi() == null) continue;
            bmi2.dyi().jjz();
        }
    }

    public boolean wrq() {
        if (!(this.kzq instanceof bng)) {
            return false;
        }
        return ((bng)this.kzq).wrq();
    }

    public long wrr() {
        if (!(this.kzq instanceof bng)) {
            return 0L;
        }
        return ((bng)this.kzq).wrr();
    }

    @Override
    public boolean wqr() {
        return rhj.aaf(this.eaf(), this.cmsp, this.ebz() != SFCityServer$InvulnerableState.Invulnerable);
    }

    @Override
    public boolean aak(dqd dqd2) {
        return dqd2 instanceof dqb && this.wrh();
    }

    @Override
    public boolean eas() {
        if (this.wrf()) {
            return false;
        }
        return super.eas();
    }

    @Override
    public List eba() {
        List list = super.eba();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            int n = ((exx)iterator.next()).ResourceType;
            if (this.aui(n)) continue;
            iterator.remove();
        }
        return list;
    }

    @Override
    public boolean aui(int n) {
        if (!SFGamelogicInfo.sdx().isPortalChambersAllowed() && SFGamelogicInfo.sby().adz(n, SFResourceConstants.uue)) {
            return false;
        }
        if (!SFGamelogicInfo.sdx().isMarketAllowed() && SFGamelogicInfo.sby().adz(n, SFResourceConstants.uuc)) {
            return false;
        }
        return SFGamelogicInfo.sdx().isResourceNodesAllowed() || !SFResourceConstants.ekh(n);
    }

    @Override
    public void abl(List list) {
        super.abl(list);
        this.lct = 0.0f;
        for (bmi bmi2 : this.kzl) {
            this.lct += (float)(bmi2.dya() + 1) * this.auq(bmi2.atv(0));
        }
        this.lct += SFGamelogicInfo.sdx().getMinimumUnspentProsperityForBuildingCheck() * 2.0f;
        nhv.acv("SFFactionCityServer", "setElementInfoList: MaxProsperity set to " + this.lct + " for city " + this.dxa());
    }
}

