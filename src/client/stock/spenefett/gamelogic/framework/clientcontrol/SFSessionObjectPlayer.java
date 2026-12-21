// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RespawnTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFSessionObjectPlayer
extends ajs {
    private static final boolean egj = true;
    private SFSessionObjectPlayer$LimboStates egk = SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN;
    private aiq egl = null;
    private cjc dhq = null;
    private boolean cgzg = false;
    private cxg egm = null;
    private cxg egn = null;
    private SFVector3 ego = null;
    private SFVector3 wfd = null;
    private boolean egp = false;
    private boolean egq = false;
    private boolean ciue = false;
    private int cjka = 0;
    private SFVector3 cjkb = null;
    private boolean cjkc = false;
    private int cjwx = 0;
    private double cjwy = 0.0;
    private static final double cjwz = 3.0;
    private double cjxa = 0.0;
    private double cjxb = 0.0;
    private int cjxl = 0;
    private boolean cjxn = false;
    private static final double cjzr = 90.0;
    private static final int cjzs = 2;
    private double cjzt = 0.0;
    private double cjzu = 0.0;
    private boolean egr = true;
    private boolean egs = false;
    private boolean egt = false;

    public boolean wkr() {
        return this.egk == null && !this.egq;
    }

    public aiq bes() {
        return this.egl;
    }

    public void aab(aiq aiq2) {
        this.egl = aiq2;
    }

    public cxj bet() {
        return this.egm;
    }

    public cxg beu() {
        return this.egn;
    }

    @Override
    public final boolean bek() {
        return this.egs;
    }

    @Override
    public final void initialize() {
        assert (this.egl != null);
        assert (this.bdv() != null);
        super.initialize();
    }

    @Override
    public void cleanUp() {
        if (this.egm != null) {
            this.MessageDelegator.aoi(this.egm.getGUID());
        }
        if (this.egn != null) {
            this.MessageDelegator.aoi(this.egn.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7969: {
                this.aaa((fwb)sFMessageBase);
                break;
            }
            case 7960: {
                this.aaa((fvw)sFMessageBase);
                break;
            }
            case 11014: {
                this.aaa((gww)sFMessageBase);
                break;
            }
            case 11030: {
                assert (false);
                break;
            }
            case 11036: {
                this.aaa((gxs)sFMessageBase);
                break;
            }
            case 11042: {
                this.aaa((gxq)sFMessageBase);
                break;
            }
            case 11028: {
                this.aaa((gvp)sFMessageBase);
                break;
            }
            case 11047: {
                this.aaa((gym)sFMessageBase);
                break;
            }
            case 11052: {
                this.aaa((gxm)sFMessageBase);
                break;
            }
            case 11062: {
                this.aab((gvk)sFMessageBase);
                break;
            }
            case 7186: {
                this.aaa((giv)sFMessageBase);
                break;
            }
            case 12845: {
                this.aaa((erx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1029: {
                this.aaa((mrw)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aab(gvk gvk2) {
        if (this.egk != null) {
            return;
        }
        this.egk = SFSessionObjectPlayer$LimboStates.SETTING_UP_CAMP;
        gvk2.aal(this.GUID);
        gvk2.bfa(this.egl.getGUID());
        this.egl.receiveMessage(gvk2);
    }

    private void aaa(gvl gvl2) {
        if (this.egk == null) {
            return;
        }
        if (this.egk != SFSessionObjectPlayer$LimboStates.SETTING_UP_CAMP) {
            return;
        }
        if (gvl2.ajyl == null) {
            this.egk = null;
            return;
        }
        gyu gyu2 = (gyu)this.MessageDelegator.aap(11064, this.GUID, this.egl.getGUID());
        gyu2.ajyl = gvl2.ajyl;
        this.MessageDelegator.abd(gyu2);
    }

    public void bev() {
        assert (this.egk == SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN);
        this.bfd();
    }

    private void aaa(giv giv2) {
        if (giv2.fte != null) {
            nhv.aav(5, "SFSessionObjectPlayer", "handlePersistenceManagerSaveCharacterResponse(): Error saving " + String.valueOf(this.bes().getGUID()) + ": " + giv2.fte);
        }
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = true;
        gys2.akdd = true;
        gys2.eiy = this.GUID;
        gys2.del = this.asi();
        assert (gys2.del != null) : "SystemOSGUID is null!";
        this.MessageDelegator.abd(gys2);
        if (this.efz != null) {
            this.MessageDelegator.aoi(this.efz.getGUID());
        }
        this.MessageDelegator.aoi(this.GUID);
        this.bes().axx();
    }

    public void adu(boolean bl) {
        if (SFDarkfallConfig.sal()) {
            giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
            giu2.dfe = this.egl.getGUID().getObjectSpaceGUID();
            giu2.ajes = bl;
            this.MessageDelegator.abc(giu2);
            this.egr = false;
            return;
        }
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = true;
        gys2.akdd = true;
        gys2.eiy = this.GUID;
        gys2.del = this.asi();
        assert (gys2.del != null) : "SystemOSGUID is null!";
        this.MessageDelegator.abd(gys2);
        if (this.efz != null) {
            this.MessageDelegator.aoi(this.efz.getGUID());
        }
        this.MessageDelegator.aoi(this.GUID);
    }

    private void aaa(gxs gxs2) {
        assert (this.efz != null);
        if (this.egq) {
            this.egq = false;
            this.cjkb = null;
            this.cjwx = 0;
            if (!this.ciue) {
                this.wla();
            }
        } else {
            return;
        }
        switch (this.egk.ordinal()) {
            case 0: {
                assert (!this.efz.isInitialized());
                assert (this.efz.gdz() != null);
                assert (this.dhq == null);
                this.ahn(1);
                break;
            }
            case 1: {
                assert (this.efz.isInitialized());
                assert (this.efz.gdz() == null);
                assert (this.dhq != null);
                assert (this.ego != null);
                this.ahn(2);
                break;
            }
            case 3: {
                assert (this.efz.isInitialized());
                assert (this.efz.gdz() == null);
                assert (this.dhq != null);
                this.dhq = this.dhq.gbd();
                this.dhq.setGUID(this.MessageDelegator.kbu());
                this.dhq.ado(this.wgt());
                this.egl.agy(SFDarkfallConstants$RespawnTypes.Bindstone.ordinal());
                this.ahn(2);
                break;
            }
            case 5: {
                assert (this.efz.isInitialized());
                assert (this.efz.gdz() == null);
                assert (this.dhq != null);
                assert (this.ego != null);
                this.dhq = this.dhq.gbd();
                this.dhq.setGUID(this.MessageDelegator.kbu());
                this.dhq.ado(this.ego);
                this.ahn(2);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionObjectPlayer", "handleLoadZoneResponse() Invalid limbostate found: " + String.valueOf((Object)this.egk));
                return;
            }
        }
    }

    private void aaa(gxq gxq2) {
        assert (this.efz != null);
        ((cux)this.efz).hgy();
    }

    private void aaa(gww gww2) {
        if (gww2.aals == null) {
            return;
        }
    }

    private void aaa(gvp gvp2) {
        assert (this.efz != null);
        if (!this.ciue) {
            nhv.aav(4, "SFSessionObjectPlayer", "handleCharacterInfoNotificationResponse() [#478] no notification outstanding for " + String.valueOf(this.GUID) + " (LimboState=" + String.valueOf((Object)this.egk) + ") - ignoring duplicate response");
            return;
        }
        this.ciue = false;
        this.cjka = 0;
        if (!this.egq) {
            this.wla();
        }
        if (this.efz.isInitialized()) {
            assert (this.efz.gdz() == null);
            assert (this.dhq != null);
            cjc cjc2 = this.dhq;
            this.MessageDelegator.aaa(cjc2);
            if (SFDarkfallConfig.sah()) {
                ((csq)this.efz.hap()).aoh(true);
            }
            this.aab(1027, this.efz.getGUID(), cjc2.getGUID());
            switch (this.egk.ordinal()) {
                case 1: {
                    afq afq2 = this.efz.gvz();
                    afq2.aab(1504, 1.0f);
                    afq2.aab(352, 1.0f);
                    afq2.aab(384, 1.0f);
                    afq2.aab(400, 1.0f);
                    this.efz.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_LIMBO);
                    if (!ddt.txw) {
                        this.aal(15.0);
                    }
                    cdx cdx2 = (cdx)this.efz.hag().fgb();
                    cdx2.fpx();
                    this.aab(cjc2.getGUID(), cjc2.gav());
                    break;
                }
                case 3: {
                    afq afq3 = this.efz.gvz();
                    afq3.aab(1504, 1.0f);
                    afq3.aab(352, 0.05f);
                    afq3.aab(384, 0.001f);
                    afq3.aab(400, 1.0f);
                    this.efz.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_RESPAWNED);
                    if (!ddt.txw) {
                        this.aal(120.0);
                    }
                    cdx cdx3 = (cdx)this.efz.hag().fgb();
                    cdx3.fpx();
                    this.egl.ayw().aqq();
                    this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_WELCOME_TO_DARKFALL);
                    if (this.egl.azi() == null) break;
                    this.egl.azi().bjg();
                    break;
                }
                case 5: {
                    this.efz.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_LIMBO);
                    if (!ddt.txw) {
                        this.aal(15.0);
                    }
                    cdx cdx4 = (cdx)this.efz.hag().fgb();
                    cdx4.fpx();
                    this.egl.awm();
                    this.egl.ayw().aqs();
                    if (this.egl.azi() != null) {
                        this.egl.azi().bjf();
                    }
                    this.aab(this.dhq.getGUID(), this.dhq.gav());
                    break;
                }
                default: {
                    nhv.aav(5, "SFSessionObjectPlayer", "handleCharacterInfoNotificationResponse() Invalid limbostate provided: " + String.valueOf((Object)this.egk));
                    return;
                }
            }
            this.egl.azg();
            this.egk = null;
            this.dhq = null;
            this.efz.hag().fgb().fmj().fom();
            this.aag(this.efz.gdz().getGUID(), true);
        } else {
            Object object;
            assert (this.egk == SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN);
            assert (this.efz.gdz() != null);
            assert (this.dhq == null);
            this.egl.axq();
            this.MessageDelegator.aaa(this.egm);
            this.MessageDelegator.aaa(this.egn);
            if (!ddt.txw) {
                this.aal(120.0);
            }
            this.aag(this.efz.gdz().getGUID(), true);
            if (SFDarkfallConfig.sah()) {
                object = (ahz)((dxg)this.MessageDelegator).kbs().aad(net.dlr);
                assert (object != null);
                ahb ahb2 = ((ahz)object).adf(this.asi());
                assert (ahb2 != null) : "No clientobject mapped to SystemOSGUID " + String.valueOf(this.asi());
                ahb2.aai(this.efz.getResourceType());
            }
            object = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
            ((gys)object).afnn = 1;
            ((gys)object).akdc = true;
            ((gys)object).akdd = true;
            ((gys)object).eiy = this.efz.getGUID();
            ((gys)object).Position = this.efz.gdz().gav();
            ((gys)object).del = this.asi();
            assert (((gys)object).del != null) : "SystemOSGUID is null!";
            this.MessageDelegator.abd((SFMessageBase)object);
            if (SFDarkfallConfig.sah()) {
                this.bff();
            }
            if (ddt.txq) {
                this.bfg();
            }
            this.bfc();
            this.egl.ayw().aqq();
            this.egk = null;
        }
        this.aac(this.asi(), this.efz.gdz().getGUID(), this.efz.gdz().gba());
    }

    public void adk(String string) {
        SFGUID sFGUID = this.asi();
        if (sFGUID != null) {
            gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
            gys2.afnn = 3;
            gys2.akdc = true;
            gys2.akdd = true;
            gys2.eiy = this.efz.getGUID();
            gys2.Position = this.efz.gdz().gav();
            gys2.dqb = string;
            gys2.del = this.asi();
            assert (gys2.del != null) : "SystemOSGUID is null!";
            this.MessageDelegator.abd(gys2);
        }
    }

    private void aaa(gym gym2) {
        switch (this.egk.ordinal()) {
            case 1: {
                assert (this.ego != null);
                break;
            }
            case 3: {
                this.egl.ayw().aqp();
                this.aaa(this.wgt(), false);
                break;
            }
            case 5: {
                assert (this.ego != null);
                this.aaa(this.ego, false);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionObjectPlayer", "handleRemoveAOIResponse() Invalid limbostate provided: " + String.valueOf((Object)this.egk));
                assert (false);
                return;
            }
        }
    }

    private void aaa(gxm gxm2) {
        if (gxm2.lou() == null) {
            nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() LimboState is null.");
            return;
        }
        if (gxm2.Position == null) {
            nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Position is null.");
            return;
        }
        if (this.egk != null && this.egk != SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER) {
            nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Player " + String.valueOf(this.efz.getGUID()) + " is already in limbo state.");
            nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Current=" + String.valueOf((Object)this.egk) + " New=" + String.valueOf((Object)gxm2.lou()));
            return;
        }
        if (this.egl.avm()) {
            return;
        }
        if (gxm2.lou() != SFSessionObjectPlayer$LimboStates.TELEPORTING && !gxm2.akbr && this.efz.gwg()) {
            this.egl.axi().aad(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_TELEPORTING, new nlg[0]);
            return;
        }
        switch (gxm2.lou().ordinal()) {
            case 1: {
                int n = this.efz.hah().goy().gnk();
                if (n != 1) {
                    nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Creature " + String.valueOf(this.efz.getGUID()) + " is not alive.");
                    nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() LifeMode='" + this.efz.hah().goy().gns() + "'");
                    return;
                }
                if (this.egs) {
                    return;
                }
                boolean bl = this.egl.azz().bdd();
                boolean bl2 = this.egl.azz().bdc().fxr;
                boolean bl3 = this.egl.azz().bdc().fxq;
                boolean bl4 = this.egl.azz().bdc().btd();
                if (bl || bl2 || bl3 || bl4) {
                    this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAY_MONSTER_NOT_ALLOWED_DUE_A_PARTY);
                    return;
                }
                assert (this.egk == null);
                assert (this.dhq == null);
                this.bej();
                this.efz.han();
                this.egk = SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER;
                this.ego = gxm2.Position;
                if (this.egl.gxi() != null) {
                    this.egl.gxi().umv();
                }
                this.bfh();
                this.dhq = this.efz.gdz();
                this.MessageDelegator.aoi(this.dhq.getGUID());
                this.ahp(3);
                this.aem(this.asi());
                this.aab(gxm2.ahvf, gxm2.Position);
                break;
            }
            case 2: {
                if (!this.egs) {
                    nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() PlayerObject is not playing monster.");
                    return;
                }
                assert (this.egk == SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER);
                assert (this.dhq != null);
                this.egk = SFSessionObjectPlayer$LimboStates.TELEPORTING;
                this.bfi();
                this.cjwx = 0;
                this.aaa(this.ego, false);
                break;
            }
            case 5: {
                int n = this.efz.hah().goy().gnk();
                if (n != 1) {
                    nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Creature " + String.valueOf(this.efz.getGUID()) + " is not alive.");
                    nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() LifeMode='" + this.efz.hah().goy().gns() + "'");
                    return;
                }
                assert (this.egk == null);
                assert (this.dhq == null);
                this.bej();
                this.efz.han();
                this.egk = SFSessionObjectPlayer$LimboStates.TELEPORTING;
                this.ego = gxm2.Position;
                this.egl.ayw().aqr();
                if (this.egl.gxi() != null) {
                    this.egl.gxi().umv();
                }
                if (this.egl.vin() != null) {
                    this.egl.vin().xel();
                }
                this.dhq = this.efz.gdz();
                this.MessageDelegator.aoi(this.dhq.getGUID());
                miy miy2 = (miy)this.MessageDelegator.aae(1040);
                miy2.eer = this.dhq.gau();
                miy2.afs = this.GUID;
                miy2.ajnu = true;
                this.MessageDelegator.aaa(miy2);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionObjectPlayer", "handleEnterLimboStateMessage() Invalid limobostate provided: " + String.valueOf((Object)gxm2.lou()));
                return;
            }
        }
    }

    private SFVector3 wgt() {
        if (this.wfd == null) {
            this.wfd = this.egl.wgs();
        }
        return this.wfd;
    }

    private void aaa(mrw mrw2) {
        assert (this.dhq != null);
        assert (this.egl != null);
        if (mrw2.bndi) {
            this.dhq.adp(mrw2.bndj);
            this.dhq.aah(mrw2.bndk);
            this.egl.ayl().aeq(true);
            this.egl.ayl().abi(mrw2.bndj);
        } else {
            this.egl.ayl().aeq(true);
            this.egl.ayl().abi(this.dhq.gav());
        }
        this.ahp(3);
        this.cjwx = 3;
        this.aem(this.asi());
    }

    private void aaa(fwb fwb2) {
        if (fwb2.ahxo == null) {
            return;
        }
        cdi cdi2 = ((cec)this.efz.hag().fgb()).ase(fwb2.ahxo);
        if (cdi2 == null) {
            return;
        }
        String string = cdi2.getDisplayName() + "(" + fwb2.zbi + ")";
        cdi2.akx(fwb2.aiio);
        cdi cdi3 = (cdi)cdi2.flo();
        cdi3.ath(this.MessageDelegator.kbu());
        cdi3.akx(fwb2.zbi);
        boolean bl = this.egl.azx().isGM();
        ceo[] ceoArray = ((cec)this.efz.hag().fgb()).abm(cdi3);
        int n = this.aab(ceoArray);
        if (n > 0) {
            this.aaa(ceoArray, 0.0f, 0.0f, 1.25f);
        }
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, fwb2.aej());
        this.MessageDelegator.aab(fwb2, fwc2);
        fwc2.rjq = fwb2.rjq;
        fwc2.aigw = true;
        fwc2.zbe = fwb2.zbe;
        fwc2.ahxo = fwb2.ahxo;
        fwc2.zbf = null;
        fwc2.aiip = fwb2.aiip;
        this.MessageDelegator.abd(fwc2);
    }

    private void aaa(fvw fvw2) {
        boolean bl;
        if (fvw2.ahxo == null) {
            nhv.aav(5, "SFSessionObjectPlayer", "handleCharacterObjectDroppedItem() SourceItemGUID is NULL");
            if (fvw2.hqo() == -2) {
                this.aaa(fvw2, false);
            }
            return;
        }
        cdi cdi2 = ((cec)this.efz.hag().fgb()).ase(fvw2.ahxo);
        if (cdi2 == null) {
            if (fvw2.hqo() == -2) {
                this.aaa(fvw2, false);
            }
            return;
        }
        ceo[] ceoArray = ((cec)this.efz.hag().fgb()).abm(cdi2);
        int n = this.aab(ceoArray);
        if (n > 0 && !(bl = this.aaa(ceoArray, 0.0f, 0.0f, 1.25f))) {
            String string = "undefined";
            if (this.egl != null) {
                string = this.egl.awb();
            }
            nhv.acz("SFSessionObjectPlayer", String.format("handleCharacterObjectDroppedItem(): Failed to drop items. Character name: %s, message tag: %d", string, fvw2.hqo()));
            if (fvw2.hqo() == -2) {
                this.aaa(fvw2, false);
            }
            return;
        }
        if (fvw2.hqo() == -2) {
            this.aaa(fvw2, true);
        }
    }

    private void aaa(fvw fvw2, boolean bl) {
        fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, fvw2.aej());
        fvx2.aigw = bl;
        fvx2.zbe = fvw2.zbe;
        fvx2.ahxo = fvw2.ahxo;
        this.MessageDelegator.abd(fvx2);
    }

    public void btv(boolean bl) {
        this.cgzg = bl;
    }

    public boolean vhv() {
        return this.cgzg;
    }

    private boolean aaa(ceo[] ceoArray, float f, float f2, float f3) {
        if (this.efz == null) {
            nhv.acz("SFSessionObjectPlayer", "dropItems() CreatureObject was null, aborting");
            return false;
        }
        if (this.efz.gdz() == null) {
            nhv.acz("SFSessionObjectPlayer", "dropItems() CreatureObject.getMeshObject() was null, aborting");
            return false;
        }
        if (this.efz.gdz().gaw() == null) {
            nhv.acz("SFSessionObjectPlayer", "dropItems() CreatureObject.getMeshObject().getPositionReadOnly() was null, aborting");
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        for (ceo ceo2 : ceoArray) {
            Object object;
            cdi cdi2 = (cdi)ceo2.orf;
            Object object2 = cdi2.getDisplayName();
            Object object3 = "";
            if (cdi2.fnz()) {
                int n = cdi2.fnr().gjm;
                if (n > 0) {
                    object2 = (String)object2 + " (" + n + ")";
                }
            } else if (cdi2.fnx()) {
                object3 = (String)object3 + "::hdr::";
                object2 = (String)object3 + (String)object2;
            }
            cxi cxi2 = this.aaa((String)object2, cdi2);
            if (this.cgzg) {
                cxi2.btw(true);
            }
            cjc cjc2 = this.efz.gdz();
            SFVector3 sFVector3 = cjc2.gaw();
            SFVector3 sFVector32 = new SFVector3(sFVector3.x, sFVector3.y + f3, sFVector3.z);
            cxi2.aet(sFVector3.createCopy());
            cxi2.gdz().ado(sFVector32);
            cxi2.gdz().aag(cjc2.gax());
            if (ceo2 instanceof ccp) {
                object = ((ccp)ceo2).ogr;
                ((cec)cxi2.hag().fgb()).aac((ceo[])object);
                ccp ccp2 = new ccp();
                ccp2.orf = ceo2.orf;
                cxi2.aaa(ccp2);
            } else {
                ((cec)cxi2.hag().fgb()).aac(new ceo[]{ceo2});
            }
            cxi2.aar(f, f2);
            cxi2.setStartPosition(sFVector32);
            cxi2.aau(cjc2.gax());
            cxi2.aav(cjc2.gax());
            if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vfy)) {
                object = new amk();
                ((SFObject)object).setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa((SFObject)object);
                ((amk)object).aaa(this.egl.getGUID(), cdi2);
                cxi2.aaa((cxb)object);
            }
            this.MessageDelegator.aaa(cxi2);
            cxi2.aex(d += 0.25);
        }
        return true;
    }

    @Override
    public void aaa(cxg cxg2) {
        assert (this.efz == null);
        assert (this.egk == SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN);
        assert (cxg2 != null);
        this.egm = cxg2;
        this.egm.hag().fgb().akt(true);
        this.egm.aac(this);
        this.bfe();
    }

    @Override
    public void aab(cxg cxg2) {
        assert (this.efz == null);
        assert (this.egk == SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN);
        assert (cxg2 != null);
        this.egn = cxg2;
        this.egn.hag().fgb().akt(true);
        this.egn.aac(this);
        this.bef();
        if (this.bdy()) {
            this.egl.agj(this.bdt());
        }
    }

    @Override
    public void bee() {
        assert (this.efz != null);
        assert (this.efz.gdz() != null);
        assert (!this.efz.isInitialized());
        assert (this.egk == SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN);
        assert (this.efz instanceof cux);
        cux cux2 = (cux)this.efz;
        if (this.egl.axi() != null) {
            nhv.aav(5, "SFSessionObjectPlayer", "configureCharacterObject() CharacterObject should be null.");
            nhv.aav(5, "SFSessionObjectPlayer", "configureCharacterObject() PersistentSessionObject.PSOGUID=" + String.valueOf(this.egl.aek()));
            nhv.aav(5, "SFSessionObjectPlayer", "configureCharacterObject() PlayerObject.GUID=" + String.valueOf(cux2.getGUID()));
            assert (false);
            return;
        }
        if (!this.egl.awv()) {
            nhv.aav(5, "SFSessionObjectPlayer", "configureCharacterObject() Player is not in LoggingIn state. Aborted Connect most probably.");
            nhv.aav(5, "SFSessionObjectPlayer", "configureCharacterObject() Not configuring character. PSOGUID=" + String.valueOf(this.egl.getGUID()));
            return;
        }
        super.bee();
        if (SFDarkfallConfig.sah()) {
            ((cef)this.egm.hag().fgb()).bcl(1);
        } else {
            ((cef)this.egm.hag().fgb()).bcl(this.egl.ayn());
            ((cef)this.egn.hag().fgb()).bcl(this.egl.ayn());
        }
        this.egl.aaa(cux2);
        this.egl.azf();
        cux2.aag(this.egl);
        this.aaa(this.bdv(), true);
    }

    @Override
    public void beg() {
        if (this.egs ? !egu && this.dhq == null : !egu && this.dhq != null) {
            throw new AssertionError();
        }
        boolean bl = SFDarkfallAlignmentRules.aba(this.egl.isLawful(), this.egl.ayv());
        cdx cdx2 = (cdx)this.efz.hag().fgb();
        if (!this.egs && this.efz.gdz() != null) {
            cdx2.aab(this.efz.gdz().gaw(), this.efz instanceof cux && ((cux)this.efz).xau(), this.efz instanceof cux && ((cux)this.efz).woz());
        }
        if (this.egk != null && this.egk == SFSessionObjectPlayer$LimboStates.SETTING_UP_CAMP) {
            this.egk = null;
        }
        HashMap hashMap = SFSessionObjectPlayer.aaa((cec)this.efz.hag().fgb());
        super.beg();
        this.egk = SFSessionObjectPlayer$LimboStates.RESPAWNING;
        this.wfd = null;
        if (this.egs) {
            this.bfi();
        } else {
            this.dhq = this.efz.gdz();
        }
        this.MessageDelegator.aoi(this.efz.gdz().getGUID());
        cxf cxf2 = this.ads(true);
        cxf2.axy(this.egl.getGUID());
        cxf2.bwx(bl);
        cxf2.gdz().ado(this.dhq.gav());
        cxf2.gdz().aag(this.dhq.gax());
        if (this.egr) {
            cej[] cejArray;
            List list;
            ceo[] ceoArray = ((cec)this.efz.hag().fgb()).fqh();
            int n = this.aab(ceoArray);
            if (n > 0) {
                ((cec)cxf2.hag().fgb()).aac(ceoArray);
            }
            if ((list = this.egl.baa()) != null) {
                cejArray = (cec)cxf2.hag().fgb();
                int n2 = list.size();
                for (int i = 0; i < n2; ++i) {
                    cdi cdi2 = (cdi)list.get(i);
                    cejArray.aaa(cdi2);
                }
            }
            if ((cejArray = this.egl.bab()) != null) {
                cxf2.aaa(cejArray);
            }
            if (this.egl.bai() != null) {
                this.egl.bai().aaa(cxf2);
            }
            if (this.egl.baj() != null) {
                this.egl.baj().bxs();
            }
            this.egl.aaa(ceoArray, list, this.dhq.gav(), hashMap);
        } else if (this.egl.avw() != null && this.egl.avy() != null) {
            nhv.aav(5, "SFSessionObjectPlayer", "handleCharacterObjectDied() It triggered for " + this.egl.avw() + " " + this.egl.avy());
        }
        this.MessageDelegator.aaa(cxf2);
        this.efz.gvz().ans().apr();
        this.aem(this.asi());
    }

    private static HashMap aaa(cec cec2) {
        HashMap<SFGUID, Integer> hashMap = new HashMap<SFGUID, Integer>();
        if (cec2 == null) {
            return hashMap;
        }
        Map map2 = cec2.fmi().fqr();
        if (map2 == null || map2.isEmpty()) {
            return hashMap;
        }
        for (Map.Entry entry : map2.entrySet()) {
            cdi cdi2;
            cem cem2 = (cem)entry.getValue();
            if (cem2 == null || !(cem2.frw() instanceof cdi) || !(cdi2 = (cdi)cem2.frw()).dpb()) continue;
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = cdi2.fnn();
            hashMap.put(cdi2.getGUID(), sFPaperdollConstants$LayerTypes == null ? -1 : sFPaperdollConstants$LayerTypes.ordinal());
        }
        return hashMap;
    }

    @Override
    public void adt(boolean bl) {
        super.adt(bl);
        if (bl) {
            bse bse2 = this.efz.gwl().exz();
            if (bse2 == null) {
                this.egl.aaa(false, this.efz.getGUID(), this.efz.getResourceType(), 0);
            } else if (bse2 instanceof bsc) {
                bsc bsc2 = (bsc)bse2;
                this.egl.aaa(false, bse2.hjk, bse2.hjl, bsc2.hjm);
            } else {
                this.egl.aaa(false, bse2.hjk, bse2.hjl, 0);
            }
        }
        this.ahp(1);
        this.cjwx = 1;
    }

    public void aaa(erx erx2) {
        if (this.egl == null) {
            return;
        }
        if (this.egl.axi() == null) {
            return;
        }
        if (this.egl.axi().hfk() == null) {
            return;
        }
        cnw cnw2 = this.egl.axi().hfk().goy();
        if (cnw2.gnk() != 2) {
            return;
        }
        ceo[] ceoArray = ((cec)this.efz.hag().fgb()).ahl(erx2.wxn);
        this.aaa(ceoArray, 0.0f, 0.0f, 0.0f);
        this.bes().aaa("You've been MUGGED!", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    @Override
    public void aak(double d) {
        super.aak(d);
        bse bse2 = this.efz.gwl().exz();
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            this.egl.aaa(true, bse2.hjk, bse2.hjl, bsc2.hjm);
        } else {
            this.egl.aaa(true, bse2.hjk, bse2.hjl, 0);
        }
        if (this.egl.baj() != null) {
            this.egl.baj().bxu();
        }
        double d2 = this.MessageDelegator.fcs().TotalTime + d;
        double d3 = this.MessageDelegator.fcs().TotalTime + 30.0;
        this.cjzt = d2;
        this.cjzu = d3;
        this.aaa(d2, d3);
    }

    public void wks() {
        if (this.efz == null || this.efz.hah() == null) {
            return;
        }
        if (this.efz.hah().goy().gnk() != 2) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (this.cjzt <= d || this.cjzu <= 0.0) {
            nhv.aav(4, "SFSessionObjectPlayer", "resendEnterGankModeForResume() [#478] " + String.valueOf(this.GUID) + " is in gank mode but the recorded deadline (" + this.cjzt + ") is not ahead of now (" + d + ") - not re-sending");
            return;
        }
        nhv.aav(2, "SFSessionObjectPlayer", "resendEnterGankModeForResume() [#478] re-sending gank mode to the resumed client of " + String.valueOf(this.GUID) + ", " + (this.cjzt - d) + " s left");
        this.aaa(this.cjzt, this.cjzu);
    }

    public void wkt() {
        if (!this.egq && !this.ciue) {
            this.wkv();
            if (this.egk != null) {
                // empty if block
            }
            return;
        }
        this.cjwy = this.MessageDelegator.fcs().TotalTime + 3.0;
        nhv.aav(2, "SFSessionObjectPlayer", "scheduleLimboResendForResume() [#478] " + String.valueOf(this.GUID) + " LimboState=" + String.valueOf((Object)this.egk) + " awaiting " + (this.egq ? "LoadZoneResponse" : "CharacterInfoNotificationResponse") + " - re-send armed");
    }

    public boolean wku() {
        if (this.egq || this.ciue) {
            return false;
        }
        if (this.egk == SFSessionObjectPlayer$LimboStates.RESPAWNING || this.egk == SFSessionObjectPlayer$LimboStates.TELEPORTING) {
            return true;
        }
        return this.egk == null && this.efz instanceof cux && ((cux)this.efz).xax();
    }

    private void wkv() {
        int n;
        if (this.cjwx <= 0 || this.efz == null || this.efz.hah() == null) {
            return;
        }
        int n2 = this.efz.hah().goy().gnk();
        if (this.egk == SFSessionObjectPlayer$LimboStates.TELEPORTING && this.wku()) {
            n = 3;
        } else if (n2 == 3 || n2 == 4 && this.wku()) {
            n = 1;
        } else {
            return;
        }
        if (this.cjwx != n) {
            return;
        }
        nhv.aav(4, "SFSessionObjectPlayer", "resendUnloadAheadOfLegForResume() [#478] " + String.valueOf(this.GUID) + " LimboState=" + String.valueOf((Object)this.egk) + " LifeMode=" + n2 + " - resumed ahead of the first client leg, re-sending ClientUnloaded(" + this.cjwx + ")");
        this.ahp(this.cjwx);
    }

    public void akv(double d) {
        if (this.cjwy <= 0.0 || d < this.cjwy) {
            return;
        }
        this.cjwy = 0.0;
        if (this.egl == null || this.egl.avm() || this.egl.aww()) {
            nhv.aav(3, "SFSessionObjectPlayer", "checkLimboResendForResume() [#478] " + String.valueOf(this.GUID) + " is logging out / logged out - limbo re-send dropped");
            return;
        }
        if (!this.egq && !this.ciue) {
            return;
        }
        this.aev("checkLimboResendForResume()", "after resume");
    }

    public void als(double d) {
        if (this.cjxb <= 0.0 || d < this.cjxb) {
            return;
        }
        if (!this.egq && !this.ciue) {
            this.wla();
            return;
        }
        if (this.cjwy > 0.0) {
            return;
        }
        if (this.egl == null || this.egl.avm() || this.egl.aww()) {
            this.wla();
            return;
        }
        if (this.egl.awx() != SFCharacterConnectionManager$States.LOGGED_IN) {
            return;
        }
        int n = (int)(d - this.cjxa);
        if (this.cjxl >= 2) {
            nhv.aav(4, "SFSessionObjectPlayer", "checkLimboLegWatchdog() [#478] " + String.valueOf(this.GUID) + " " + this.wkx() + " still unanswered " + n + " s after the leg began and " + this.cjxl + " watchdog re-sends - giving up on this leg (not forcing it, not disconnecting)");
            this.cjxb = 0.0;
            return;
        }
        ++this.cjxl;
        nhv.aav(4, "SFSessionObjectPlayer", "checkLimboLegWatchdog() [#478] " + String.valueOf(this.GUID) + " " + this.wkx() + " for " + n + " s - watchdog re-send " + this.cjxl + "/2");
        if (!this.aev("checkLimboLegWatchdog()", "after " + n + " s (watchdog)")) {
            this.cjxb = 0.0;
        }
    }

    public boolean wkw() {
        return (this.egq || this.ciue) && this.wky() == null;
    }

    public String wkx() {
        if (!this.egq && !this.ciue) {
            return "LimboState=" + String.valueOf((Object)this.egk) + ", no client leg outstanding";
        }
        String string = this.wky();
        return "LimboState=" + String.valueOf((Object)this.egk) + ", awaiting " + (String)(this.egq ? "LoadZoneResponse" : "CharacterInfoNotificationResponse(" + this.cjka + ")") + (String)(string != null ? " (not re-sendable: " + string + ")" : "");
    }

    private String wky() {
        if (this.egq) {
            if (this.cjkb == null) {
                return "awaits a LoadZoneResponse but no request position was recorded";
            }
            return null;
        }
        if (this.ciue) {
            if (this.cjka <= 0) {
                return "awaits a CharacterInfoNotificationResponse but no notification type was recorded";
            }
            if (this.cjka == 2 && this.dhq == null) {
                return "awaits a CharacterInfoNotificationResponse but MeshObject is null";
            }
            if (this.cjka == 1 && (this.efz == null || this.efz.gdz() == null || this.efz.hag() == null || this.efz.hag().fgb() == null || this.egm == null || this.egn == null)) {
                return "awaits a CharacterInfoNotificationResponse (CREATED) but the creature/meshobject/inventory is missing";
            }
            return null;
        }
        return "has no client leg outstanding";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean aev(String string, String string2) {
        String string3 = this.wky();
        if (string3 != null) {
            nhv.aav(5, "SFSessionObjectPlayer", string + " [#478] " + String.valueOf(this.GUID) + " " + string3 + " - cannot re-send");
            return false;
        }
        this.cjxn = true;
        try {
            if (this.egq) {
                nhv.aav(3, "SFSessionObjectPlayer", string + " [#478] " + String.valueOf(this.GUID) + " LimboState=" + String.valueOf((Object)this.egk) + " still awaiting LoadZoneResponse " + string2 + " - re-sending " + (String)(this.cjwx > 0 ? "ClientUnloaded(" + this.cjwx + ") + " : "") + "LoadZoneRequest");
                if (this.cjwx > 0) {
                    this.ahp(this.cjwx);
                }
                this.aaa(this.cjkb, this.cjkc);
            } else {
                nhv.aav(3, "SFSessionObjectPlayer", string + " [#478] " + String.valueOf(this.GUID) + " LimboState=" + String.valueOf((Object)this.egk) + " still awaiting CharacterInfoNotificationResponse " + string2 + " - re-sending CharacterInfoNotification(" + this.cjka + ")");
                this.ahn(this.cjka);
            }
        }
        finally {
            this.cjxn = false;
        }
        if (this.cjxb > 0.0) {
            this.cjxb = this.MessageDelegator.fcs().TotalTime + 90.0;
        }
        return true;
    }

    private void wkz() {
        double d;
        if (this.cjxn) {
            return;
        }
        this.cjxa = d = this.MessageDelegator.fcs().TotalTime;
        this.cjxb = d + 90.0;
        this.cjxl = 0;
    }

    private void wla() {
        this.cjxa = 0.0;
        this.cjxb = 0.0;
        this.cjxl = 0;
    }

    public void bew() {
        ceo[] ceoArray = ((cec)this.efz.hag().fgb()).bco(SFResourceConstants.vfy);
        this.aaa(ceoArray, 0.0f, 0.0f, 0.0f);
    }

    public int bex() {
        return ((cec)this.efz.hag().fgb()).bcm(SFResourceConstants.vfy);
    }

    public List bey() {
        return ((cec)this.efz.hag().fgb()).bcn(SFResourceConstants.vfy);
    }

    @Override
    public void beh() {
        super.beh();
        this.egl.azg();
        this.egl.adb(false);
        this.egl.aaa(SFDarkfallConstants$RespawnTypes.Bindstone);
        if (ddt.txw) {
            return;
        }
        this.aal(10.0);
    }

    @Override
    public void bei() {
        this.bez();
    }

    @Override
    public void aaa(fxw fxw2) {
        switch (fxw2.hqo()) {
            case 2: {
                break;
            }
            case 3: {
                break;
            }
        }
        this.bez();
    }

    @Override
    public void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 11035: 
            case 11037: 
            case 11041: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private void aaa(double d, double d2) {
        assert (d > 0.0);
        assert (d2 > 0.0);
        gxl gxl2 = (gxl)this.MessageDelegator.aap(11041, this.GUID, this.asi());
        gxl2.acom = true;
        gxl2.akbn = d;
        gxl2.akbo = d2;
        if (this.bes() != null && this.bes().bae() != null) {
            gxl2.akbp = this.bes().bae().bji();
        }
        this.MessageDelegator.abd(gxl2);
    }

    private static String wlb() {
        if (!nju.cjmg || nju.cjmp == null) {
            return "";
        }
        String string = nju.cjmp.trim().toLowerCase();
        if (string.equals("") || !SFDarkfallConstants.ayl(string)) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string);
        for (String string2 : new TreeSet(SFDarkfallConstants.lbd)) {
            if (string2.equals(string)) continue;
            stringBuilder.append(',').append(string2);
        }
        return stringBuilder.toString();
    }

    private void aaa(SFVector3 sFVector3, boolean bl) {
        assert (sFVector3 != null);
        gxr gxr2 = (gxr)this.MessageDelegator.aap(11035, this.GUID, this.asi());
        gxr2.acom = true;
        gxr2.ouz = SFDarkfallConfig.bpks;
        gxr2.mvz = sFVector3;
        gxr2.cqmy = SFSessionObjectPlayer.wlb();
        if (bl) {
            gxr2.akbx = true;
            gxr2.dgi = this.GUID;
            gxr2.dbz = this.egl.getGUID();
            gxr2.dfe = this.egl.getGUID().getObjectSpaceGUID();
            gxr2.duf = this.egl.azv();
            gxr2.dqb = this.egl.awb();
            gxr2.dfh = this.egl.azw();
            gxr2.akby = SFDarkfallConfig.bpyq;
            gxr2.akbz = SFDarkfallConfig.bpyr;
            gxr2.akca = SFDarkfallConfig.bpys;
        } else {
            gxr2.dgi = this.GUID;
            gxr2.dbz = this.egl.getGUID();
        }
        gxr2.dvo = this.egl.dvo;
        this.MessageDelegator.abd(gxr2);
        this.egq = true;
        this.cjkb = sFVector3;
        this.cjkc = bl;
        this.wkz();
    }

    @Override
    public void ahn(int n) {
        assert (this.asi() != null);
        assert (n > 0);
        this.ciue = true;
        this.cjka = n;
        this.wkz();
        switch (n) {
            case 2: {
                assert (this.efz != null);
                assert (this.dhq != null);
                gvo gvo2 = (gvo)this.MessageDelegator.aap(11027, this.GUID, this.asi());
                gvo2.acom = true;
                gvo2.aftq = n;
                gvo2.gft = this.dhq.getGUID();
                gvo2.ajyq = this.efz.getGUID();
                gvo2.aadh = this.efz.had().itf().size();
                this.MessageDelegator.abc(gvo2);
                break;
            }
            default: {
                super.ahn(n);
            }
        }
    }

    private void bez() {
        SFGUID sFGUID = this.asi();
        assert (sFGUID != null);
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 1;
        gys2.akdc = true;
        gys2.akdd = false;
        gys2.del = sFGUID;
        this.MessageDelegator.abd(gys2);
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfb;
        gsk2.TargetObjectGUID = sFGUID;
        gsk2.TargetPosition = sFVector3;
        this.MessageDelegator.abd(gsk2);
    }

    public void adv(boolean bl) {
        this.egp = bl;
    }

    public boolean bfa() {
        return this.egp;
    }

    public void aal(double d) {
        if (d > 0.0 && this.efz.gvz().ans().abr(this.efz.getGUID())) {
            return;
        }
        this.bfb();
        this.aam(d);
    }

    public void bfb() {
        if (this.efz.gvz().ans().abq(this.efz.getGUID())) {
            this.efz.gvz().acb(false);
        }
    }

    private void bfc() {
        Map map2 = SFGamelogicInfo.sde();
        if (map2.isEmpty()) {
            return;
        }
        for (SFSkillExtension sFSkillExtension : map2.values()) {
            this.efz.had().aad(sFSkillExtension);
        }
    }

    private int aab(ceo[] ceoArray) {
        int n = 0;
        int n2 = ceoArray.length;
        for (int i = 0; i < n2; ++i) {
            n += ceoArray[i].fld();
        }
        return n;
    }

    private void bfd() {
        int n = SFResourceConstants.utj;
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = 1;
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID;
        this.MessageDelegator.abg(gnx2);
    }

    private void bfe() {
        int n = SFResourceConstants.utk;
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = 4;
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID;
        this.MessageDelegator.abg(gnx2);
    }

    private void aam(double d) {
        assert (this.Initialized);
        assert (this.efz != null);
        assert (this.efz.isInitialized());
        assert (d > 0.0 || d == -2.0) : d;
        azw azw2 = new azw();
        azw2.aiu(this.efz.getGUID());
        azw2.abc(d);
        azw2.aou(1);
        azw2.aot(352);
        azw2.aow(0);
        azw2.aiv(this.efz.getGUID());
        azw2.aox(this.efz.getResourceType());
        azw2.aoy(0);
        azw2.aoz(bsb.mqq);
        azw2.apa(1);
        azw2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NEGATIVE_CHANGES);
        this.efz.gvz().aaa((azx)azw2);
    }

    private void aab(int n, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFVector3 != null);
        gxb gxb2 = (gxb)this.MessageDelegator.aap(11016, this.GUID, net.boyx);
        gxb2.akar = 2;
        gxb2.akas = this.asi();
        gxb2.dny = this.asi();
        gxb2.ahvf = n;
        gxb2.akat = sFVector3;
        this.MessageDelegator.abd(gxb2);
    }

    private void bff() {
        assert (SFDarkfallConfig.sah());
        ddr[] ddrArray = (ddr[])SFGamelogicInfo.sdc().get(this.bdu());
        if (ddrArray == null || ddrArray.length == 0) {
            return;
        }
        ArrayList arrayList = ner.dwb(5);
        int n = 0;
        int n2 = ddrArray.length;
        for (int i = 0; i < n2; ++i) {
            if (n != ddrArray[i].tws) {
                this.aaa(arrayList.toArray(new ddr[arrayList.size()]));
                arrayList.clear();
                n = ddrArray[i].tws;
            }
            arrayList.add(ddrArray[i]);
            if (i != n2 - 1) continue;
            this.aaa(arrayList.toArray(new ddr[arrayList.size()]));
        }
    }

    private void bfg() {
        if (SFDarkfallConfig.sah()) {
            // empty if block
        }
    }

    private void bfh() {
        assert (!this.egs);
        this.egs = true;
        cdx cdx2 = (cdx)this.efz.hag().fgb();
        cdx2.fpt();
        cdx2.ali(true);
    }

    private void bfi() {
        assert (this.egs);
        this.egs = false;
        cdx cdx2 = (cdx)this.efz.hag().fgb();
        cdx2.ali(false);
    }
}

