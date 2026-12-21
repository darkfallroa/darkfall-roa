// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hnd
extends kse {
    private static final boolean bX = true;
    private SFSessionObjectPlayer.LimboStates iqi = SFSessionObjectPlayer.LimboStates.INITIAL_SPAWN;
    private jis aDy = null;
    private bdf nH = null;
    private hty iqj = null;
    private SFVector3 gfc = null;
    private boolean iqk = false;
    private boolean iql = true;
    private boolean dDz = false;

    public jis Kw() {
        return this.aDy;
    }

    public void b(jis jis2) {
        this.aDy = jis2;
    }

    public hty bsI() {
        return this.iqj;
    }

    public final boolean KB() {
        return this.dDz;
    }

    public final void initialize() {
        assert (this.aDy != null);
        assert (this.CA() != null);
        super.initialize();
    }

    public void cleanUp() {
        if (this.iqj != null) {
            this.MessageDelegator.bv(this.iqj.getGUID());
        }
        super.cleanUp();
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11014: {
                this.a((hju)sFMessageBase);
                break;
            }
            case 11030: {
                assert (false);
                break;
            }
            case 11036: {
                this.a((fxc)sFMessageBase);
                break;
            }
            case 11042: {
                this.a((ary)sFMessageBase);
                break;
            }
            case 11028: {
                this.a((ffx)sFMessageBase);
                break;
            }
            case 11047: {
                this.a((eod)sFMessageBase);
                break;
            }
            case 11052: {
                this.a((bts)sFMessageBase);
                break;
            }
            case 11062: {
                this.a((hce)sFMessageBase);
                break;
            }
            case 7186: {
                this.a((jkm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1029: {
                this.a((avr)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void a(hce hce2) {
        if (this.iqi != null) {
            return;
        }
        this.iqi = SFSessionObjectPlayer.LimboStates.SETTING_UP_CAMP;
        hce2.l(this.GUID);
        hce2.hD(this.aDy.getGUID());
        this.aDy.receiveMessage((SFMessageBase)hce2);
    }

    private void a(bea bea2) {
        if (this.iqi == null) {
            return;
        }
        if (this.iqi != SFSessionObjectPlayer.LimboStates.SETTING_UP_CAMP) {
            return;
        }
        if (bea2.cmb == null) {
            this.iqi = null;
            return;
        }
        drt drt2 = (drt)this.MessageDelegator.a(11064, this.GUID, this.aDy.getGUID());
        drt2.cmb = bea2.cmb;
        this.MessageDelegator.w((SFMessageBase)drt2);
    }

    public void bsJ() {
        assert (this.iqi == SFSessionObjectPlayer.LimboStates.INITIAL_SPAWN);
        this.bsN();
    }

    private void a(jkm jkm2) {
        if (jkm2.ml != null) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handlePersistenceManagerSaveCharacterResponse(): Error saving " + this.Kw().getGUID() + ": " + jkm2.ml));
        }
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = true;
        isb2.jfp = true;
        isb2.OB = this.GUID;
        isb2.HV = this.kP();
        assert (isb2.HV != null) : "SystemOSGUID is null!";
        this.MessageDelegator.w((SFMessageBase)isb2);
        if (this.aZn != null) {
            this.MessageDelegator.bv(this.aZn.getGUID());
        }
        this.MessageDelegator.bv(this.GUID);
        this.Kw().bQV();
    }

    public void lq(boolean bl) {
        if (hip.bqD()) {
            hib hib2 = (hib)this.MessageDelegator.a(7185, this.getGUID(), bvd.cEh);
            hib2.M = this.aDy.getGUID().getObjectSpaceGUID();
            hib2.ibR = bl;
            this.MessageDelegator.d((SFMessageBase)hib2);
            this.iql = false;
            return;
        }
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = true;
        isb2.jfp = true;
        isb2.OB = this.GUID;
        isb2.HV = this.kP();
        assert (isb2.HV != null) : "SystemOSGUID is null!";
        this.MessageDelegator.w((SFMessageBase)isb2);
        if (this.aZn != null) {
            this.MessageDelegator.bv(this.aZn.getGUID());
        }
        this.MessageDelegator.bv(this.GUID);
    }

    private void a(fxc fxc2) {
        assert (this.aZn != null);
        if (!this.iqk) {
            return;
        }
        this.iqk = false;
        switch (kby.jYY[this.iqi.ordinal()]) {
            case 1: {
                assert (!this.aZn.isInitialized());
                assert (this.aZn.bu() != null);
                assert (this.nH == null);
                this.fC(1);
                break;
            }
            case 2: {
                assert (this.aZn.isInitialized());
                assert (this.aZn.bu() == null);
                assert (this.nH != null);
                assert (this.gfc != null);
                this.fC(2);
                break;
            }
            case 3: {
                assert (this.aZn.isInitialized());
                assert (this.aZn.bu() == null);
                assert (this.nH != null);
                this.nH = this.nH.Jw();
                this.nH.setGUID(this.MessageDelegator.DT());
                this.nH.setPosition(this.aDy.bQT());
                this.fC(2);
                break;
            }
            case 4: {
                assert (this.aZn.isInitialized());
                assert (this.aZn.bu() == null);
                assert (this.nH != null);
                assert (this.gfc != null);
                this.nH = this.nH.Jw();
                this.nH.setGUID(this.MessageDelegator.DT());
                this.nH.setPosition(this.gfc);
                this.fC(2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleLoadZoneResponse() Invalid limbostate found: " + this.iqi));
                return;
            }
        }
    }

    private void a(ary ary2) {
        assert (this.aZn != null);
        ((beo)((Object)this.aZn)).KI();
    }

    private void a(hju hju2) {
        if (hju2.bvE == null) {
            return;
        }
    }

    private void a(ffx ffx2) {
        assert (this.aZn != null);
        if (this.aZn.isInitialized()) {
            assert (this.aZn.bu() == null);
            assert (this.nH != null);
            bdf bdf2 = this.nH;
            this.MessageDelegator.a((kof)bdf2);
            if (hip.bqA()) {
                ((jle)this.aZn.eQ()).nf(true);
            }
            this.c(1027, this.aZn.getGUID(), bdf2.getGUID());
            switch (kby.jYY[this.iqi.ordinal()]) {
                case 2: {
                    evm evm2 = this.aZn.baZ();
                    evm2.k(1504, 1.0f);
                    evm2.k(352, 1.0f);
                    evm2.k(384, 1.0f);
                    evm2.k(400, 1.0f);
                    this.aZn.iH().a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEFT_LIMBO);
                    if (!knm.kCg) {
                        this.aV(15.0);
                    }
                    jua jua2 = (jua)this.aZn.eR().rK();
                    jua2.bUN();
                    this.a(bdf2.getGUID(), bdf2.getPosition());
                    break;
                }
                case 3: {
                    evm evm3 = this.aZn.baZ();
                    evm3.k(1504, 1.0f);
                    evm3.k(352, 0.05f);
                    evm3.k(384, 0.001f);
                    evm3.k(400, 1.0f);
                    this.aZn.iH().a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_RESPAWNED);
                    if (!knm.kCg) {
                        this.aV(120.0);
                    }
                    jua jua3 = (jua)this.aZn.eR().rK();
                    jua3.bUN();
                    this.aDy.bRl().cwR();
                    break;
                }
                case 4: {
                    this.aZn.iH().a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEFT_LIMBO);
                    if (!knm.kCg) {
                        this.aV(15.0);
                    }
                    jua jua4 = (jua)this.aZn.eR().rK();
                    jua4.bUN();
                    this.aDy.bRl().cwT();
                    this.a(this.nH.getGUID(), this.nH.getPosition());
                    break;
                }
                default: {
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleCharacterInfoNotificationResponse() Invalid limbostate provided: " + this.iqi));
                    return;
                }
            }
            this.aDy.bRo();
            this.iqi = null;
            this.nH = null;
            this.aZn.eR().rK().ccX().bnr();
            this.e(this.aZn.bu().getGUID(), true);
        } else {
            euz euz2;
            assert (this.iqi == SFSessionObjectPlayer.LimboStates.INITIAL_SPAWN);
            assert (this.aZn.bu() != null);
            assert (this.nH == null);
            this.aDy.bQS();
            this.MessageDelegator.a((kof)this.iqj);
            if (this.aDy.bRl() != null) {
                this.aDy.bRl().cmN();
            }
            if (!knm.kCg) {
                this.aV(120.0);
            }
            this.e(this.aZn.bu().getGUID(), true);
            if (hip.bqA()) {
                euz2 = (euz)((guv)this.MessageDelegator).bkz().br(bvd.cVV);
                assert (euz2 != null);
                aaz aaz2 = euz2.gr(this.kP());
                assert (aaz2 != null) : "No clientobject mapped to SystemOSGUID " + this.kP();
                aaz2.S(this.aZn.br());
            }
            euz2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
            euz2.RV = 1;
            euz2.jfo = true;
            euz2.jfp = true;
            euz2.OB = this.aZn.getGUID();
            euz2.Position = this.aZn.bu().getPosition();
            euz2.HV = this.kP();
            assert (euz2.HV != null) : "SystemOSGUID is null!";
            this.MessageDelegator.w((SFMessageBase)euz2);
            if (hip.bqA()) {
                this.bsO();
            }
            if (knm.kCa) {
                this.bsP();
            }
            this.bsM();
            this.aDy.bRl().cwR();
            this.iqi = null;
        }
        this.h(this.kP(), this.aZn.bu().getGUID(), this.aZn.bu().br());
    }

    public void lY(String string) {
        SFGUID sFGUID = this.kP();
        if (sFGUID != null) {
            isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
            isb2.RV = 3;
            isb2.jfo = true;
            isb2.jfp = true;
            isb2.OB = this.aZn.getGUID();
            isb2.Position = this.aZn.bu().getPosition();
            isb2.cV = string;
            isb2.HV = this.kP();
            assert (isb2.HV != null) : "SystemOSGUID is null!";
            this.MessageDelegator.w((SFMessageBase)isb2);
        }
    }

    private void a(eod eod2) {
        switch (kby.jYY[this.iqi.ordinal()]) {
            case 2: {
                assert (this.gfc != null);
                break;
            }
            case 3: {
                this.aDy.bRl().cwQ();
                this.c(this.aDy.bQT(), false);
                break;
            }
            case 4: {
                assert (this.gfc != null);
                this.c(this.gfc, false);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleRemoveAOIResponse() Invalid limbostate provided: " + this.iqi));
                assert (false);
                return;
            }
        }
    }

    private void a(bts bts2) {
        if (bts2.Wh() == null) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)"handleEnterLimboStateMessage() LimboState is null.");
            return;
        }
        if (bts2.Position == null) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)"handleEnterLimboStateMessage() Position is null.");
            return;
        }
        if (this.iqi != null && this.iqi != SFSessionObjectPlayer.LimboStates.PLAYING_MONSTER) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() Player " + this.aZn.getGUID() + " is already in limbo state."));
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() Current=" + this.iqi + " New=" + bts2.Wh()));
            return;
        }
        if (this.aDy.bQE()) {
            return;
        }
        if (!bts2.cQt && this.aZn.bbf()) {
            this.aDy.bQR().a(SFChatConstants.ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_TELEPORTING, new hbe[0]);
            return;
        }
        switch (kby.jYY[bts2.Wh().ordinal()]) {
            case 2: {
                int n = this.aZn.iH().LI().bBF();
                if (n != 1) {
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() Creature " + this.aZn.getGUID() + " is not alive."));
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() LifeMode='" + this.aZn.iH().LI().bXO() + "'"));
                    return;
                }
                if (this.dDz) {
                    return;
                }
                boolean bl = this.aDy.bRx().bfI();
                boolean bl2 = this.aDy.bRx().bfH().jyK;
                boolean bl3 = this.aDy.bRx().bfH().jyJ;
                boolean bl4 = this.aDy.bRx().bfH().isLocked();
                if (bl || bl2 || bl3 || bl4) {
                    this.aDy.g(SFChatConstants.ChatNotificationType.NOTIFICATION_PLAY_MONSTER_NOT_ALLOWED_DUE_A_PARTY);
                    return;
                }
                assert (this.iqi == null);
                assert (this.nH == null);
                this.CM();
                this.aZn.xI();
                this.iqi = SFSessionObjectPlayer.LimboStates.PLAYING_MONSTER;
                this.gfc = bts2.Position;
                this.bsQ();
                this.nH = this.aZn.bu();
                this.MessageDelegator.bv(this.nH.getGUID());
                this.HT(3);
                this.kg(this.kP());
                this.g(bts2.bkv, bts2.Position);
                break;
            }
            case 5: {
                if (!this.dDz) {
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)"handleEnterLimboStateMessage() PlayerObject is not playing monster.");
                    return;
                }
                assert (this.iqi == SFSessionObjectPlayer.LimboStates.PLAYING_MONSTER);
                assert (this.nH != null);
                this.iqi = SFSessionObjectPlayer.LimboStates.TELEPORTING;
                this.bsR();
                this.c(this.gfc, false);
                break;
            }
            case 4: {
                int n = this.aZn.iH().LI().bBF();
                if (n != 1) {
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() Creature " + this.aZn.getGUID() + " is not alive."));
                    dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() LifeMode='" + this.aZn.iH().LI().bXO() + "'"));
                    return;
                }
                assert (this.iqi == null);
                assert (this.nH == null);
                this.CM();
                this.aZn.xI();
                this.iqi = SFSessionObjectPlayer.LimboStates.TELEPORTING;
                this.gfc = bts2.Position;
                this.aDy.bRl().cwS();
                this.nH = this.aZn.bu();
                this.MessageDelegator.bv(this.nH.getGUID());
                bym bym2 = (bym)this.MessageDelegator.ef(1040);
                bym2.bT = this.nH.Jr();
                bym2.ada = this.GUID;
                bym2.awP = true;
                this.MessageDelegator.a((jad)bym2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleEnterLimboStateMessage() Invalid limobostate provided: " + bts2.Wh()));
                return;
            }
        }
    }

    private void a(avr avr2) {
        assert (this.nH != null);
        assert (this.aDy != null);
        if (avr2.blj) {
            this.nH.Q(avr2.blk);
            this.nH.m(avr2.bll);
            this.aDy.bRd().hy(true);
            this.aDy.bRd().aS(avr2.blk);
        } else {
            this.aDy.bRd().hy(true);
            this.aDy.bRd().aS(this.nH.getPosition());
        }
        this.HT(3);
        this.kg(this.kP());
    }

    protected void a(hty hty2) {
        assert (this.aZn == null);
        assert (this.iqi == SFSessionObjectPlayer.LimboStates.INITIAL_SPAWN);
        assert (hty2 != null);
        this.iqj = hty2;
        this.CI();
        if (this.Ad()) {
            this.aDy.Fm(this.Cy());
        }
    }

    protected void CH() {
        assert (this.aZn != null);
        assert (this.aZn.bu() != null);
        assert (!this.aZn.isInitialized());
        assert (this.iqi == SFSessionObjectPlayer.LimboStates.INITIAL_SPAWN);
        assert (this.aZn instanceof beo);
        beo beo2 = (beo)((Object)this.aZn);
        if (this.aDy.bQR() != null) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)"configureCharacterObject() CharacterObject should be null.");
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("configureCharacterObject() PersistentSessionObject.CharacterGUID=" + this.aDy.cD()));
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("configureCharacterObject() PlayerObject.GUID=" + beo2.getGUID()));
            assert (false);
            return;
        }
        if (!this.aDy.bQK()) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)"configureCharacterObject() Player is not in LoggingIn state. Aborted Connect most probably.");
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("configureCharacterObject() Not configuring character. PSOGUID=" + this.aDy.getGUID()));
            return;
        }
        super.CH();
        if (hip.bqA()) {
            ((le)this.iqj.eR().rK()).ya(1);
        } else {
            ((le)this.iqj.eR().rK()).ya(this.aDy.bRf());
        }
        this.aDy.c(beo2);
        this.aDy.bRn();
        beo2.b(this.aDy);
        this.c(this.aDy.bQT(), true);
    }

    protected void CJ() {
        if (this.dDz ? !s && this.nH == null : !s && this.nH != null) {
            throw new AssertionError();
        }
        if (this.iqi != null && this.iqi == SFSessionObjectPlayer.LimboStates.SETTING_UP_CAMP) {
            this.iqi = null;
        }
        super.CJ();
        this.iqi = SFSessionObjectPlayer.LimboStates.RESPAWNING;
        if (this.dDz) {
            this.bsR();
        } else {
            this.nH = this.aZn.bu();
        }
        this.MessageDelegator.bv(this.aZn.bu().getGUID());
        duc duc2 = this.bw(true);
        duc2.bu().setPosition(this.nH.getPosition());
        duc2.bu().setRotation(this.nH.getRotation());
        if (this.iql) {
            Object object;
            List list;
            ng[] ngArray = ((gxu)this.aZn.eR().rK()).blw();
            int n = this.c(ngArray);
            if (n > 0) {
                ((gxu)duc2.eR().rK()).b(ngArray);
            }
            if ((list = this.aDy.bRy()) != null) {
                object = (gxu)duc2.eR().rK();
                int n2 = list.size();
                for (int i = 0; i < n2; ++i) {
                    buk buk2 = (buk)list.get(i);
                    ((kna)((Object)object)).b((jyq)buk2);
                }
            }
            if ((object = this.aDy.bRz()) != null) {
                duc2.a((gkw[])object);
            }
            if (this.aDy.bRD() != null) {
                this.aDy.bRD().a(duc2);
            }
        } else if (this.aDy.us() != null && this.aDy.ut() != null) {
            dkh.c((int)5, (String)"SFSessionObjectPlayer", (String)("handleCharacterObjectDied() It triggered for " + this.aDy.us() + " " + this.aDy.ut()));
        }
        this.MessageDelegator.a((kof)duc2);
        this.aZn.baZ().aIQ().biS();
        this.kg(this.kP());
    }

    protected void bx(boolean bl) {
        super.bx(bl);
        if (bl) {
            kcj kcj2 = this.aZn.iC().bjm();
            if (kcj2 == null) {
                this.aDy.a(false, this.aZn.getGUID(), this.aZn.br(), 0);
            } else if (kcj2 instanceof fsm) {
                fsm fsm2 = (fsm)kcj2;
                this.aDy.a(false, kcj2.IW, kcj2.NG, fsm2.IY);
            } else {
                this.aDy.a(false, kcj2.IW, kcj2.NG, 0);
            }
        }
        this.HT(1);
    }

    protected void D(double d) {
        super.D(d);
        kcj kcj2 = this.aZn.iC().bjm();
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            this.aDy.a(true, kcj2.IW, kcj2.NG, fsm2.IY);
        } else {
            this.aDy.a(true, kcj2.IW, kcj2.NG, 0);
        }
        double d2 = this.MessageDelegator.yx().TotalTime + d;
        double d3 = DfGank.releaseAt(this.MessageDelegator.yx().TotalTime, d);
        this.e(d2, d3);
    }

    protected void CK() {
        super.CK();
        this.aDy.bRo();
        this.aDy.ne(false);
        if (knm.kCg) {
            return;
        }
        this.aV(10.0);
    }

    protected void CL() {
        this.bsK();
    }

    protected void a(hfj hfj2) {
        switch (hfj2.ac()) {
            case 2: {
                break;
            }
            case 3: {
                break;
            }
        }
        this.bsK();
    }

    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        switch (lpv2.lqO) {
            case 11035: 
            case 11037: 
            case 11041: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
            }
        }
    }

    private void e(double d, double d2) {
        assert (d > 0.0);
        assert (d2 > 0.0);
        gmw gmw2 = (gmw)this.MessageDelegator.a(11041, this.GUID, this.kP());
        gmw2.jse = true;
        gmw2.huh = d;
        gmw2.hui = d2;
        this.MessageDelegator.w((SFMessageBase)gmw2);
    }

    private void c(SFVector3 sFVector3, boolean bl) {
        assert (sFVector3 != null);
        ibs ibs2 = (ibs)this.MessageDelegator.a(11035, this.GUID, this.kP());
        ibs2.jse = true;
        ibs2.hbt = hip.idZ;
        ibs2.aCl = sFVector3;
        if (bl) {
            ibs2.iIT = true;
            ibs2.acH = this.GUID;
            ibs2.kT = this.aDy.getGUID();
            ibs2.M = this.aDy.getGUID().getObjectSpaceGUID();
            ibs2.ehR = this.aDy.getUserName();
            ibs2.cV = this.aDy.kQ();
            ibs2.OO = this.aDy.bRv();
            ibs2.iIU = hip.ikn;
            ibs2.iIV = hip.iko;
            ibs2.iIW = hip.ikp;
        } else {
            ibs2.acH = this.GUID;
            ibs2.kT = this.aDy.getGUID();
        }
        this.MessageDelegator.w((SFMessageBase)ibs2);
        this.iqk = true;
    }

    protected void fC(int n) {
        assert (this.kP() != null);
        assert (n > 0);
        switch (n) {
            case 2: {
                assert (this.aZn != null);
                assert (this.nH != null);
                dfu dfu2 = (dfu)this.MessageDelegator.a(11027, this.GUID, this.kP());
                dfu2.jse = true;
                dfu2.iE = n;
                dfu2.epW = this.nH.getGUID();
                dfu2.epV = this.aZn.getGUID();
                dfu2.eqa = this.aZn.aty().bWP().size();
                this.MessageDelegator.d((SFMessageBase)dfu2);
                break;
            }
            default: {
                super.fC(n);
            }
        }
    }

    private void bsK() {
        SFGUID sFGUID = this.kP();
        assert (sFGUID != null);
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 1;
        isb2.jfo = true;
        isb2.jfp = false;
        isb2.HV = sFGUID;
        this.MessageDelegator.w((SFMessageBase)isb2);
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.SpecialEffectType = lut.lxJ;
        gmp2.TargetObjectGUID = sFGUID;
        gmp2.TargetPosition = sFVector3;
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }

    public void aV(double d) {
        if (d > 0.0 && this.aZn.baZ().aIQ().ig(this.aZn.getGUID())) {
            return;
        }
        this.bsL();
        this.aW(d);
    }

    public void bsL() {
        if (this.aZn.baZ().aIQ().if(this.aZn.getGUID())) {
            this.aZn.baZ().hH(false);
        }
    }

    private void bsM() {
        Map map2 = hsj.bwq();
        if (map2.isEmpty()) {
            return;
        }
        for (efc efc2 : map2.values()) {
            this.aZn.aty().c(efc2);
        }
    }

    private int c(ng[] ngArray) {
        int n = 0;
        int n2 = ngArray.length;
        for (int i = 0; i < n2; ++i) {
            n += ngArray[i].kB();
        }
        return n;
    }

    private void bsN() {
        int n = lft.lcT;
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.bu = 1;
        gzg2.ResourceType = n;
        gzg2.aJF = 1;
        gzg2.UG = this.GUID;
        this.MessageDelegator.y((SFMessageBase)gzg2);
    }

    private void aW(double d) {
        assert (this.Initialized);
        assert (this.aZn != null);
        assert (this.aZn.isInitialized());
        assert (d > 0.0 || d == -2.0) : d;
        dkx dkx2 = new dkx();
        dkx2.setGUID(this.aZn.getGUID());
        dkx2.bm(d);
        dkx2.Cb(1);
        dkx2.fU(352);
        dkx2.Cc(0);
        dkx2.jU(this.aZn.getGUID());
        dkx2.Cd(this.aZn.br());
        dkx2.Ce(0);
        dkx2.ab(mk.uC);
        dkx2.lR(1);
        dkx2.a(SFAttributeTypes.AttributeBlockingTypes.BLOCK_NEGATIVE_CHANGES);
        this.aZn.baZ().a((bxz)dkx2);
    }

    private void g(int n, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFVector3 != null);
        hkb hkb2 = (hkb)this.MessageDelegator.a(11016, this.GUID, bvd.cVX);
        hkb2.inn = 2;
        hkb2.ino = this.kP();
        hkb2.dD = this.kP();
        hkb2.bkv = n;
        hkb2.inp = sFVector3;
        this.MessageDelegator.w((SFMessageBase)hkb2);
    }

    private void bsO() {
        assert (hip.bqA());
        ft[] ftArray = (ft[])hsj.bwo().get(this.Cz());
        if (ftArray == null || ftArray.length == 0) {
            return;
        }
        ArrayList arrayList = kvs.Il((int)5);
        int n = 0;
        int n2 = ftArray.length;
        for (int i = 0; i < n2; ++i) {
            if (n != ftArray[i].jY) {
                this.a(arrayList.toArray(new ft[arrayList.size()]));
                arrayList.clear();
                n = ftArray[i].jY;
            }
            arrayList.add(ftArray[i]);
            if (i != n2 - 1) continue;
            this.a(arrayList.toArray(new ft[arrayList.size()]));
        }
    }

    private void bsP() {
        if (hip.bqA()) {
            // empty if block
        }
    }

    private void bsQ() {
        assert (!this.dDz);
        this.dDz = true;
        jua jua2 = (jua)this.aZn.eR().rK();
        jua2.bUK();
        jua2.nn(true);
    }

    private void bsR() {
        assert (this.dDz);
        this.dDz = false;
        jua jua2 = (jua)this.aZn.eR().rK();
        jua2.nn(false);
    }
}

