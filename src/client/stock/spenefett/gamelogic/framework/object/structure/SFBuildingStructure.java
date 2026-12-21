// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.structure.SFBuildingStructure$OperationSubType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFBuildingStructure
extends dqd {
    private cru yrc = null;
    private Set yrd = ner.rzl();
    private Map yre = ner.rzk();
    private int yrf = 0;
    private dqn yrg = null;
    private Map yrh = ner.rzk();
    private Map yri = ner.rzk();
    private Map ccph = ner.rzk();
    private int ccpl = 0;
    private int yrj = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 18750: {
                this.aab((exr)sFMessageBase);
                return true;
            }
            case 13884: {
                this.aaa((fdl)sFMessageBase);
                return true;
            }
            case 19460: {
                this.aab((eqn)sFMessageBase);
                return true;
            }
            case 13890: {
                this.aaa((fcx)sFMessageBase);
                return true;
            }
            case 18758: {
                this.aaa((pzs)sFMessageBase);
                return true;
            }
            case 13902: {
                this.aaa((ezw)sFMessageBase);
                return true;
            }
            case 13892: {
                this.aaa((eyo)sFMessageBase);
                return true;
            }
            case 13914: {
                this.aaa((fdn)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    public boolean aab(exr exr2) {
        bmi bmi2 = this.kwf.akb(this.GUID);
        if (bmi2 == null) {
            return false;
        }
        exr2.ckl(bmi2.dxq());
        exr2.ckm(bmi2.dxx());
        exr2.bfa(exr2.boo());
        exr2.als(this.kwf.getGUID());
        this.MessageDelegator.abd(exr2);
        return true;
    }

    private void aaa(pzs pzs2) {
        if (this.dxv() == null || this.dxv().dxf() == null) {
            return;
        }
        this.bpb(pzs2.dbz);
    }

    private void bpb(SFGUID sFGUID) {
        pzk pzk2 = pzk.ulb();
        boolean[] blArray = new boolean[pzk.ccki.length];
        int[] nArray = new int[pzk.ccki.length];
        int[] nArray2 = new int[pzk.ccki.length];
        for (int i = 0; i < pzk.ccki.length; ++i) {
            String string = pzk.ccki[i];
            dqd dqd2 = this.dxv().bzi(string);
            blArray[i] = dqd2 != null;
            nArray2[i] = dqd2 != null ? dqd2.gwy().ukp() : -1;
            nArray[i] = pzk2 != null ? (int)pzk2.abf(this.dxv().getGUID(), string) : 0;
        }
        qac qac2 = (qac)this.MessageDelegator.aap(18759, this.getGUID(), this.dxv().dxf());
        qac2.dbz = sFGUID;
        qac2.lms = this.dxv().getGUID();
        qac2.ccqs = this.getGUID();
        qac2.ccqt = blArray;
        qac2.ccqu = nArray;
        qac2.ccqv = nArray2;
        qac2.ccqy = false;
        this.MessageDelegator.abd(qac2);
    }

    private void aaa(pzq pzq2) {
        if (this.dxv() == null || this.dxv().dxf() == null || !this.isEnabled()) {
            return;
        }
        pzk pzk2 = pzk.ulb();
        if (pzk2 == null) {
            return;
        }
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < pzk.ccki.length; ++i) {
            if ((pzq2.ccqh & 1 << i) == 0) continue;
            String string = pzk.ccki[i];
            dqd dqd2 = this.dxv().bzi(string);
            if (dqd2 == null || dqd2.gwy().ukp() < 0 || !pzk2.abg(this.dxv().getGUID(), string)) continue;
            n |= 1 << i;
            n2 += dqd2.gwy().ukp();
        }
        if (n == 0) {
            this.MessageDelegator.abd(this.aak(pzq2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_NOTHING_TO_ACTIVATE, new nlg[]{null}));
            return;
        }
        ++this.ccpl;
        pzq2.ccqh = n;
        this.ccph.put(this.ccpl, pzq2);
        pzt pzt2 = (pzt)this.MessageDelegator.aap(18761, this.getGUID(), this.dxv().dxf());
        pzt2.blt(this.ccpl);
        pzt2.dbz = pzq2.dbz;
        pzt2.lms = this.dxv().getGUID();
        pzt2.ccqh = n;
        pzt2.ccqm = n2;
        this.MessageDelegator.abd(pzt2);
    }

    private void aaa(pzu pzu2) {
        pzq pzq2 = (pzq)this.ccph.remove(pzu2.hqo());
        if (pzq2 == null) {
            return;
        }
        if (!pzu2.ccqq) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = pzu2.ccqr == 1 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_NO_PERMISSION : (pzu2.ccqr == 4 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_NOT_ENOUGH_POINTS : SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_NOT_ENOUGH_PLATINUM);
            this.MessageDelegator.abd(this.aak(pzq2.dbz, sFChatConstants$ChatNotificationType, new nlg[]{null}));
            return;
        }
        pzk pzk2 = pzk.ulb();
        boolean bl = false;
        if (pzk2 != null && this.dxv() != null) {
            for (int i = 0; i < pzk.ccki.length; ++i) {
                if ((pzu2.ccqh & 1 << i) == 0 || !pzk2.aaa(this.dxv(), pzk.ccki[i])) continue;
                bl = true;
            }
        }
        if (bl) {
            this.MessageDelegator.abd(this.aak(pzq2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_ACTIVATED, new nlg[]{null}));
            this.bpb(pzq2.dbz);
        } else {
            this.MessageDelegator.abd(this.aak(pzq2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUFF_NOTHING_TO_ACTIVATE, new nlg[]{null}));
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aab((eqk)sFMessageBase);
                break;
            }
            case 13892: {
                this.aaa((eyo)sFMessageBase);
                break;
            }
            case 13903: {
                this.aaa((ezx)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13938: {
                this.aaa((eys)sFMessageBase);
                break;
            }
            case 18760: {
                this.aaa((pzq)sFMessageBase);
                break;
            }
            case 18762: {
                this.aaa((pzu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fdl fdl2) {
        fdm fdm2 = (fdm)this.MessageDelegator.aap(13885, this.yrc.getGUID(), fdl2.aej());
        this.MessageDelegator.aab(fdm2, fdl2);
        fdm2.agly = this.isEnabled();
        if (this.isEnabled()) {
            this.bcj(fdl2.dgh);
        }
        this.MessageDelegator.abd(fdm2);
    }

    private void aaa(fdn fdn2) {
        if (this.yrg == null) {
            this.yrg = new dqn(this);
        }
        this.yrg.aaa(fdn2);
    }

    private void aab(eqn eqn2) {
        Object object;
        if (this.yrc == null) {
            object = (eqo)this.MessageDelegator.aap(19461, this.getGUID(), eqn2.aej());
            this.MessageDelegator.aab(eqn2, (SFMessageBase)object);
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        assert (this.yrc != null);
        object = pzz.uqs();
        this.yrc.bow(object != null ? this.aaa((pzz)object) : null);
        boolean bl = this.yrc.aaa(eqn2, this.isEnabled());
        if (bl) {
            this.bcj(eqn2.dbz);
        }
        this.aad(eqn2);
    }

    private void aad(eqn eqn2) {
        pzz pzz2 = pzz.uqs();
        if (pzz2 == null) {
            return;
        }
        SFGUID sFGUID = this.aaa(pzz2);
        if (sFGUID == null) {
            return;
        }
        if (eqn2.dbz == null) {
            return;
        }
        String string = pzz2.bot(sFGUID);
        if (string == null) {
            return;
        }
        this.MessageDelegator.abd(this.aak(eqn2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(string)));
    }

    private SFGUID aaa(pzz pzz2) {
        if (pzz2.bou(this.GUID)) {
            return this.GUID;
        }
        if (this.kwc != null && pzz2.bou(this.kwc.dzm())) {
            return this.kwc.dzm();
        }
        return null;
    }

    private void bcj(SFGUID sFGUID) {
        if (this.dxv() == null) {
            return;
        }
        if (this.dxv().dxf() == null) {
            return;
        }
        if (this.yrc == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        exd exd2 = (exd)this.MessageDelegator.aap(18722, this.dxv().getGUID(), this.dxv().dxf());
        exd2.dbz = sFGUID;
        exd2.agik = this.yrc.getResourceType();
        this.MessageDelegator.abd(exd2);
    }

    private boolean jin() {
        if (this.yrc == null) {
            return false;
        }
        if (!(SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uxj) || SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uud) || SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uuc) || SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uzo) || SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uzq) || SFGamelogicInfo.sby().adz(this.yrc.getResourceType(), SFResourceConstants.uzp) || SFResourceConstants.efd(this.yrc.getResourceType()))) {
            return false;
        }
        return this.isEnabled();
    }

    private void aaa(eyo eyo2) {
        this.bcm(eyo2.dgh);
    }

    private void aaa(ezw ezw2) {
        if (this.kwf.dxf() == null && !this.kwf.eaf()) {
            ezx ezx2 = (ezx)this.MessageDelegator.aap(13903, this.getGUID(), ezw2.aej());
            this.MessageDelegator.aab(ezw2, ezx2);
            ezx2.agn = 3;
            this.MessageDelegator.abd(ezx2);
            return;
        }
        if (this.yrc == null || !this.yrc.gvj()) {
            ezx ezx3 = (ezx)this.MessageDelegator.aap(13903, this.getGUID(), ezw2.aej());
            this.MessageDelegator.aab(ezw2, ezx3);
            ezx3.agn = 3;
            this.MessageDelegator.abd(ezx3);
            return;
        }
        if (this.kwf.dxi().isFaction()) {
            this.aab(ezw2);
            return;
        }
        this.yre.put(this.yrf, ezw2);
        ezw ezw3 = (ezw)this.MessageDelegator.aap(13902, this.getGUID(), this.kwf.dxf());
        ezw3.mvx = ezw2.mvx;
        ezw3.blt(this.yrf);
        ++this.yrf;
        this.MessageDelegator.abd(ezw3);
    }

    private void aab(ezw ezw2) {
        this.yri.put(this.bck(ezw2.mvx), ezw2);
    }

    private void aaa(ezx ezx2) {
        ezw ezw2 = (ezw)this.yre.remove(ezx2.hqo());
        if (ezw2 == null) {
            return;
        }
        ezx ezx3 = (ezx)this.MessageDelegator.aap(13903, this.getGUID(), ezx2.aej());
        this.MessageDelegator.aab(ezw2, ezx3);
        ezx3.agn = ezx2.agn;
        if (this.yrc == null || !this.yrc.gvj()) {
            ezx3.agn = 3;
            this.MessageDelegator.abd(ezx3);
            return;
        }
        if (ezx2.agn == 0) {
            this.yrc.gvk();
        }
        this.MessageDelegator.abd(ezx3);
    }

    private void aaa(fcx fcx2) {
        this.yrh.put(this.bck(fcx2.dgh), fcx2);
    }

    private int bck(SFGUID sFGUID) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        ery2.nhn = ++this.yrj;
        this.MessageDelegator.abd(ery2);
        return this.yrj;
    }

    private void aaa(erz erz2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFBuildingStructure", "handleCharacterNamedPropertiesResponseMessage() : MessageDelegator is null ");
            assert (false);
            return;
        }
        boolean bl = this.dxv().dxi().isFaction();
        fcx fcx2 = (fcx)this.yrh.get(erz2.hqo());
        if (fcx2 != null) {
            if (bl) {
                this.aaa(fcx2, erz2);
            } else {
                this.aab(fcx2, erz2);
            }
            return;
        }
        ezw ezw2 = (ezw)this.yri.remove(erz2.hqo());
        if (ezw2 != null) {
            if (!bl) {
                nhv.acz("SFBuildingStructure", "handleCharacterNamedPropertiesResponseMessage() Expected race alliance city, but it wasn't!");
                return;
            }
            this.aaa(ezw2, erz2);
            return;
        }
        nhv.acz("SFBuildingStructure", "handleCharacterNamedPropertiesResponseMessage() : No request found for received message tag! MessageTag: " + erz2.hqo());
    }

    private void aaa(fcx fcx2, erz erz2) {
        boolean bl = this.aag(erz2);
        int n = SFDarkfallAlignmentRules.aaj(this.jkg());
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        boolean bl2 = true;
        nlg[] nlgArray = null;
        if (!bl) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ACCESS_DENIED_NOT_RACE_ALLIANCE_MEMBER_OR_ROGUE;
            nlgArray = new nlg[]{this.dxv().eae().getDisplayUtterance()};
            bl2 = false;
        } else if (erz2.aqf() < n) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ACCESS_DENIED_INSUFFICIENT_ALIGNMENT;
            nlgArray = new nlg[]{new nls(n)};
            bl2 = false;
        }
        this.MessageDelegator.abd(this.aaa(fcx2, bl2, this.jin(), sFChatConstants$ChatNotificationType, nlgArray));
        this.yrh.remove(erz2.hqo());
    }

    private void aaa(ezw ezw2, erz erz2) {
        int n = 0;
        SFBuildingStructure$OperationSubType sFBuildingStructure$OperationSubType = this.yrc.gvq() ? SFBuildingStructure$OperationSubType.OPEN_GATE : SFBuildingStructure$OperationSubType.CLOSE_GATE;
        int n2 = SFDarkfallAlignmentRules.aaa(this.jkg(), sFBuildingStructure$OperationSubType);
        if (!this.aag(erz2)) {
            this.MessageDelegator.abd(this.aak(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_ACCESS_DENIED_NOT_RACE_ALLIANCE_MEMBER_OR_ROGUE, this.dxv().eae().getDisplayUtterance()));
            n = 3;
        } else if (erz2.aqf() < n2) {
            this.MessageDelegator.abd(this.aak(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_ACCESS_DENIED_INSUFFICIENT_ALIGNMENT, new nls(n2)));
            n = 2;
        }
        ezx ezx2 = (ezx)this.MessageDelegator.aap(13903, this.getGUID(), erz2.aej());
        this.MessageDelegator.aab(ezw2, ezx2);
        ezx2.agn = n;
        this.MessageDelegator.abd(ezx2);
        if (ezx2.agn == 0) {
            this.yrc.gvk();
        }
    }

    private boolean aag(erz erz2) {
        SFRaceAlliance sFRaceAlliance = this.dxv().eae();
        return SFDarkfallAlignmentRules.aaa(sFRaceAlliance, erz2.axu(), erz2.isLawful(), erz2.ayv(), this.coi());
    }

    private void aab(fcx fcx2, erz erz2) {
        if (erz2.auz() != null && erz2.auz().equals(this.dxv().dxf())) {
            this.MessageDelegator.abd(this.aaa(fcx2, this.jin(), this.jin()));
            this.yrh.remove(erz2.hqo());
        } else {
            eyr eyr2 = (eyr)this.MessageDelegator.aap(13937, this.getGUID(), this.dxv().dxf());
            eyr2.blt(erz2.hqo());
            eyr2.abny = erz2.auz();
            eyr2.dbz = erz2.aej();
            eyr2.lms = this.dxv().getGUID();
            this.MessageDelegator.abd(eyr2);
        }
    }

    private fcy aaa(fcx fcx2, boolean bl, boolean bl2) {
        return this.aaa(fcx2, bl, bl2, null, null);
    }

    private fcy aaa(fcx fcx2, boolean bl, boolean bl2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        fcy fcy2 = this.yrc == null ? (fcy)this.MessageDelegator.aap(13891, this.getGUID(), fcx2.aej()) : (fcy)this.MessageDelegator.aap(13891, this.yrc.getGUID(), fcx2.aej());
        this.MessageDelegator.aab(fcx2, fcy2);
        fcy2.agly = bl;
        if (fcy2.agly) {
            this.bcl(fcx2.dgh);
        }
        fcy2.agsf = bl2;
        fcy2.agsh = nlgArray;
        if (sFChatConstants$ChatNotificationType != null) {
            fcy2.aaf(sFChatConstants$ChatNotificationType);
        }
        return fcy2;
    }

    private void aaa(eys eys2) {
        if (this.yrc == null) {
            nhv.aav(5, "SFBuildingStructure", "handleClanBankPlayerAccessResponseMessage: BuildingServer is null");
            this.MessageDelegator.abd(eys2);
            return;
        }
        fcx fcx2 = (fcx)this.yrh.remove(eys2.hqo());
        if (fcx2 != null) {
            fcy fcy2 = (fcy)this.MessageDelegator.aap(13891, this.yrc.getGUID(), fcx2.aej());
            this.MessageDelegator.aab(fcx2, fcy2);
            fcy2.agly = false;
            fcy2.agsf = true;
            if (eys2.agly && this.dxv().dxf() != null && this.dxv().dxf().equals(eys2.aej())) {
                fcy2.agly = this.jin();
                if (fcy2.agly) {
                    this.bcl(fcx2.dgh);
                } else {
                    fcy2.agsf = false;
                }
            }
            this.MessageDelegator.abd(fcy2);
        } else {
            nhv.aav(5, "SFBuildingStructure", "handleClanRelationToClanResponseMessage() : No request found for received message tag! MessageTag: " + eys2.hqo());
            assert (false);
        }
    }

    private void bcl(SFGUID sFGUID) {
        if (this.yrd.contains(sFGUID)) {
            return;
        }
        this.yrd.add(sFGUID);
    }

    private void bcm(SFGUID sFGUID) {
        if (!this.yrd.remove(sFGUID)) {
            // empty if block
        }
    }

    private void jio() {
        if (this.yrc == null) {
            return;
        }
        assert (this.yrc != null);
        for (SFGUID sFGUID : this.yrd) {
            eyo eyo2 = (eyo)this.MessageDelegator.aap(13892, this.yrc.getGUID(), sFGUID);
            eyo2.dgh = sFGUID;
            this.MessageDelegator.abd(eyo2);
        }
        this.yrd.clear();
    }

    @Override
    public void jik() {
        super.jik();
    }

    @Override
    public void dyf() {
        if (this.yrc != null) {
            this.jio();
            this.yrc = null;
        }
        super.dyf();
    }

    @Override
    public void cqy() {
        this.jio();
        super.cqy();
    }

    @Override
    public void aab(eqk eqk2) {
        if (eqk2.hqo() < yso) {
            super.aab(eqk2);
            return;
        }
        if (eqk2.kra() == null) {
            this.ysl = true;
            return;
        }
        this.ysl = true;
        if (eqk2.hqo() == ysp) {
            this.aac(eqk2);
            return;
        }
        if (eqk2.hqo() == yso) {
            this.aaw(this.yrc);
            this.yrc = null;
            this.aaa((SFPhysicalObject)null);
        }
        this.yrc = eqk2.kra();
        this.aaa(this.yrc);
        this.yrc.aaa(this);
        this.yrc.aaa(this);
        if (eqk2.hqo() == ysr) {
            this.jjp();
            this.yrc.gxe();
            this.jjq();
        } else {
            this.hkp();
            this.yrc.gxe();
        }
        if (eqk2.hqo() != ysr) {
            this.aaa(this.gbc(), 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
    }

    private void aac(eqk eqk2) {
        super.aax(eqk2.kra());
        this.yrc = eqk2.kra();
        this.yrc.aaa(this);
        this.yrc.aaa(this);
        this.yrc.gxe();
    }

    @Override
    public void afg(int n, int n2) {
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.aai(n);
        eqj2.blt(n2);
        eqj2.avn(true);
        eqj2.setPosition(this.kwc.getPosition());
        eqj2.setRotation(this.kwc.getRotation());
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    @Override
    public void aaw(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cru);
        cru cru2 = (cru)sFPhysicalObject;
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.awm(cru2.getGUID());
        eqp2.avq(true);
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(cru2.getGUID());
        super.aaw(sFPhysicalObject);
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        nhv.acw("SFBuildingStructure", "handleFloatAttributeChanged() Attrib changed!");
        super.aaa(sFPhysicalObject, afu2);
    }

    @Override
    public bbl gwy() {
        if (this.yrc != null && this.yrc.gxv() != null) {
            return this.yrc.gxv();
        }
        return null;
    }

    private euj aak(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        return euj2;
    }
}

