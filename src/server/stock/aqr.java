// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aqr
extends jdx {
    private List aPD = kvs.Il(1);
    private beo aCY = null;
    private int aPE = 1;
    private hhj aPF = null;
    private lxl aPG = null;
    private fzr aPH = null;
    private static dux ResourceTree = hsj.bvJ();
    private List aPI = kvs.cgy();

    @Override
    public knc vK() {
        return this.aCY;
    }

    public void b(beo beo2) {
        this.aCY = beo2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.BM();
    }

    public void doTick(SFGameTime sFGameTime) {
        cbg cbg2;
        int n2;
        assert (sFGameTime != null);
        assert (this.aCY.bu() != null);
        if (this.jwP.isEmpty()) {
            return;
        }
        SFVector3 sFVector3 = this.aCY.bu().getPosition();
        this.aPD.clear();
        int n3 = this.jwP.size();
        block8: for (n2 = 0; n2 < n3; ++n2) {
            cbg2 = (cbg)this.jwP.get(n2);
            switch (cbg2.aaX()) {
                case SESSION_BANK: {
                    cbg cbg3 = (fwr)cbg2;
                    if (!((fwr)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                case SESSION_CRAFTING: {
                    cbg cbg3 = (ici)cbg2;
                    if (!((ici)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                case SESSION_ENCHANTING: {
                    cbg cbg3 = (chu)cbg2;
                    if (!((chu)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                case SESSION_STORAGE: {
                    cbg cbg3 = (lzy)cbg2;
                    if (!((lzy)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                case SESSION_TRADING: {
                    cbg cbg3 = (evv)cbg2;
                    if (!((evv)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                case SESSION_VENDOR: {
                    cbg cbg3 = (css)cbg2;
                    if (!((css)cbg3).ai(sFVector3)) continue block8;
                    this.aPD.add(cbg2);
                    continue block8;
                }
                default: {
                    dkh.c(5, "SFPlayerSessionManagerServer", "doTick() Unhandled sessionhandler found: " + (Object)((Object)cbg2.aaX()));
                    continue block8;
                }
            }
        }
        if (!this.aPD.isEmpty()) {
            n3 = this.aPD.size();
            for (n2 = 0; n2 < n3; ++n2) {
                cbg2 = (cbg)this.aPD.get(n2);
                cbg2.nA();
            }
            this.aPD.clear();
        }
    }

    public void BL() {
        dkh.c(3, "SFPlayerSessionManagerServer", "dumpContent() ###################################");
        dkh.c(3, "SFPlayerSessionManagerServer", "dumpContent()           SESSIONHANDLERS          ");
        dkh.c(3, "SFPlayerSessionManagerServer", "dumpContent() ###################################");
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            dkh.c(3, "", cbg2.toString());
        }
        dkh.c(3, "SFPlayerSessionManagerServer", "dumpContent() ");
        dkh.c(3, "SFPlayerSessionManagerServer", "dumpContent() ########    DUMP FINISHED    ########");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 4873: {
                this.a((hhj)sFMessageBase);
                break;
            }
            case 4874: {
                this.a((lxl)sFMessageBase);
                break;
            }
            case 13891: {
                this.a((giw)sFMessageBase);
                break;
            }
            case 13892: {
                this.a((frg)sFMessageBase);
                break;
            }
            case 17922: {
                this.a((gwm)sFMessageBase);
                break;
            }
            case 18433: {
                this.a((dgn)sFMessageBase);
                break;
            }
            case 18692: {
                this.a((fre)sFMessageBase);
                break;
            }
            case 18694: {
                this.a((dty)sFMessageBase);
                break;
            }
            case 23826: {
                this.a((hep)sFMessageBase);
                break;
            }
            case 25861: {
                this.a((exh)sFMessageBase);
                break;
            }
            case 25864: {
                this.a((ahz)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fgk fgk2) {
        fxo fxo2 = fgk2.dzq;
        if (fxo2 == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() PLAYER KEY IS NULL.");
            assert (false);
            return;
        }
        int n2 = fxo2.gYP;
        SFGUID sFGUID = bvd.jH(n2);
        boolean bl2 = this.aPI.remove(sFGUID);
        if (!bl2) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() PLAYER GUID " + sFGUID + " not in wisper list.");
            assert (false);
            return;
        }
        gtk[] gtkArray = fgk2.gbP;
        if (gtkArray == null || gtkArray.length != 1 || gtkArray[0] == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() There is no player with GUID " + sFGUID);
            assert (false);
            return;
        }
        gtk gtk2 = gtkArray[0];
        String string = gtk2.rH;
        SFGUID sFGUID2 = gtk2.kT;
        SFGUID sFGUID3 = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        jaz jaz2 = (jaz)this.MessageDelegator.a(2315, this.getGUID(), sFGUID3);
        jaz2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        jaz2.kT = sFGUID2;
        jaz2.gcy = string;
        jaz2.dNj = this.aCY.Kw().kQ();
        jaz2.dNk = "";
        this.MessageDelegator.w(jaz2);
    }

    public void BM() {
        int n2;
        ArrayList arrayList = kvs.Il(1);
        int n3 = this.jwP.size();
        for (n2 = 0; n2 < n3; ++n2) {
            arrayList.add(this.jwP.get(n2));
        }
        if (!arrayList.isEmpty()) {
            n3 = arrayList.size();
            for (n2 = 0; n2 < n3; ++n2) {
                cbg cbg2 = (cbg)arrayList.get(n2);
                cbg2.nA();
            }
        }
    }

    @Override
    protected void a(cmx cmx2) {
        fwr fwr2 = (fwr)this.c(SFSessionConstants$SessionTypes.SESSION_BANK);
        if (fwr2 != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginBankMessage() A bank sessionhandler already exists.");
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginBankMessage() PlayerObject is not alive.");
            return;
        }
        SFSessionConstants$BankTypes sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.getBankType(cmx2.dNs);
        if (sFSessionConstants$BankTypes.isClanBank()) {
            SFGUID sFGUID = this.aCY.Kw().nu();
            if (sFGUID == null) {
                return;
            }
            cmx2.L = sFGUID;
        } else if (sFSessionConstants$BankTypes.isPersonalBank()) {
            SFGUID sFGUID;
            cmx2.aNR = sFGUID = ((hnd)this.aCY.yg()).bsI().getGUID();
        }
        fwr2 = (fwr)this.a(SFSessionConstants$SessionTypes.SESSION_BANK);
        this.jwP.add(fwr2);
        this.MessageDelegator.a(fwr2);
        fwr2.receiveMessage(cmx2);
    }

    @Override
    protected void a(adp adp2) {
        ici ici2 = (ici)this.c(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if (ici2 != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginCraftingMessage() A crafting sessionhandler already exists.");
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginCraftingMessage() PlayerObject is not alive.");
            return;
        }
        if (this.aCY.KB()) {
            return;
        }
        ici2 = (ici)this.a(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        this.jwP.add(ici2);
        this.MessageDelegator.a(ici2);
        ici2.receiveMessage(adp2);
    }

    @Override
    protected void a(dim dim2) {
        chu chu2 = (chu)this.c(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        if (chu2 != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginEnchantingMessage() An enchanting sessionhandler already exists.");
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginEnchantingMessage() PlayerObject is not alive.");
            return;
        }
        chu2 = (chu)this.a(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        this.jwP.add(chu2);
        this.MessageDelegator.a(chu2);
        chu2.receiveMessage(dim2);
    }

    @Override
    protected void a(dnz dnz2) {
        lzy lzy2 = (lzy)this.c(SFSessionConstants$SessionTypes.SESSION_STORAGE);
        if (lzy2 != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginStorageMessage() A storage sessionhandler already exists: " + lzy2);
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginStorageMessage() PlayerObject is not alive.");
            return;
        }
        lzy2 = (lzy)this.a(SFSessionConstants$SessionTypes.SESSION_STORAGE);
        this.jwP.add(lzy2);
        this.MessageDelegator.a(lzy2);
        lzy2.receiveMessage(dnz2);
    }

    @Override
    protected void a(leg leg2) {
        css css2 = (css)this.c(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        if (css2 != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginVendorMessage() A vendor sessionhandler already exists.");
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginVendorMessage() PlayerObject is not alive.");
            return;
        }
        css2 = (css)this.a(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        this.jwP.add(css2);
        this.MessageDelegator.a(css2);
        css2.receiveMessage(leg2);
    }

    @Override
    protected final void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        if (lpv2.lqO == 5635) {
            if (lpv2.lqP == -1) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() MessageTag is invalid.");
                return;
            }
            if (this.aPG == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() ContextListRequest is null.");
                return;
            }
            if (this.aPG.bu != lpv2.lqP) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() ContextListRequest.MessageTag=" + this.aPG.bu);
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() Message.FailedMessageTag=" + lpv2.lqP);
                return;
            }
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() TargetObject was not found.");
            this.a(this.aPG.bu, null);
            this.aPG = null;
        } else if (lpv2.lqO == 13890) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() Clan bank was not found.");
            this.aPF = null;
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    private cbg a(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        assert (sFSessionConstants$SessionTypes != null);
        cbg cbg2 = null;
        switch (sFSessionConstants$SessionTypes) {
            case SESSION_BANK: {
                cbg2 = new fwr(this.BO());
                break;
            }
            case SESSION_CRAFTING: {
                cbg2 = new ici(this.BO());
                break;
            }
            case SESSION_ENCHANTING: {
                cbg2 = new chu(this.BO());
                break;
            }
            case SESSION_STORAGE: {
                cbg2 = new lzy(this.BO());
                break;
            }
            case SESSION_TRADING: {
                cbg2 = new evv(this.BO());
                break;
            }
            case SESSION_VENDOR: {
                cbg2 = new css(this.BO());
                break;
            }
            default: {
                dkh.c(5, "SFPlayerSessionManagerServer", "createSessionHandler() Unhandled sessiontype provided: " + (Object)((Object)sFSessionConstants$SessionTypes));
                return null;
            }
        }
        cbg2.setGUID(this.MessageDelegator.DT());
        cbg2.a(this);
        return cbg2;
    }

    private SFGUID BN() {
        return this.aCY.atU().boz();
    }

    private int BO() {
        return this.aPE++;
    }

    private int BP() {
        int n2 = 0;
        int n3 = this.jwP.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(this.jwP.get(i2) instanceof evv)) continue;
            ++n2;
        }
        return n2;
    }

    private void a(dgn dgn2) {
        boolean bl2 = true;
        int n2 = -1;
        if (dgn2.my == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PersistentSessionObjectGUID is null.");
            bl2 = false;
        } else if (dgn2.eqG == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() DialogMessage is null.");
            bl2 = false;
        } else if (this.aCY.Kw().kU(dgn2.my)) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PersistentSessionObjectGUID=" + dgn2.my + " is ignored.");
            bl2 = false;
            n2 = 3;
        } else if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PlayerObject is not alive.");
            bl2 = false;
            n2 = 5;
        } else if (this.BP() >= 1) {
            bl2 = false;
            n2 = 6;
            if (hip.bqA()) {
                bl2 = true;
                n2 = -1;
            }
        }
        if (!bl2) {
            dbz dbz2 = (dbz)this.MessageDelegator.a(18434, this.GUID, dgn2.cC());
            this.MessageDelegator.a(dgn2, dbz2);
            dbz2.enb = false;
            dbz2.LZ = n2;
            dbz2.enc = this.aCY.Kw().kQ();
            this.MessageDelegator.w(dbz2);
            return;
        }
        evv evv2 = (evv)this.a(SFSessionConstants$SessionTypes.SESSION_TRADING);
        this.jwP.add(evv2);
        this.MessageDelegator.a(evv2);
        evv2.receiveMessage(dgn2);
    }

    @Override
    protected final void z(SFGUID sFGUID) {
        assert (this.aPF != null);
        assert (sFGUID != null);
        dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectNotFound() MeshObject " + sFGUID + " was not found.");
        this.aPF = null;
    }

    @Override
    protected void y(SFVector3 sFVector3) {
        assert (this.aPF != null);
        if (sFVector3 == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Position is null.");
            this.aPF = null;
            return;
        }
        if (!this.MG(this.aPF.ResourceType)) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject has invalid objectstate.");
            this.aPF = null;
            return;
        }
        SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.aPF.hXS);
        switch (sFContextConstants$ContextCommandTypes) {
            case OPEN_CLAN_ACCOUNT: 
            case OPEN_PERSONAL_ACCOUNT: 
            case OPEN_LOCAL_SAFE: {
                if (ResourceTree.isDescendant(this.aPF.ResourceType, lft.let)) {
                    this.aPF.Position = sFVector3;
                    cys cys2 = (cys)this.MessageDelegator.a(13890, this.GUID, this.aPF.aau);
                    cys2.jse = true;
                    cys2.my = this.aCY.Kw().getGUID();
                    this.MessageDelegator.w(cys2);
                    return;
                }
                if (ResourceTree.isDescendant(this.aPF.ResourceType, lft.lfM)) {
                    this.aPF.Position = sFVector3;
                    lkm lkm2 = (lkm)this.MessageDelegator.a(25860, this.GUID, this.aPF.aau);
                    lkm2.jse = true;
                    lkm2.mD = this.aCY.Kw().getGUID();
                    this.MessageDelegator.w(lkm2);
                    return;
                }
                SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
                switch (sFContextConstants$ContextCommandTypes) {
                    case OPEN_CLAN_ACCOUNT: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC;
                        break;
                    }
                    case OPEN_PERSONAL_ACCOUNT: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_STATIC;
                        break;
                    }
                    default: {
                        dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Invalid banktype provided: " + (Object)((Object)sFSessionConstants$BankTypes));
                        this.aPF = null;
                        return;
                    }
                }
                cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, this.GUID);
                cmx2.dNs = sFSessionConstants$BankTypes.ordinal();
                cmx2.cvj = sFVector3;
                this.receiveMessage(cmx2);
                break;
            }
            case INVITE_TO_CLAN: {
                SFGUID sFGUID = bvd.dO(this.aPF.aau);
                this.aCY.Kw().bRH().ja(sFGUID);
                break;
            }
            case WHISPER_TO_PLAYER: {
                SFGUID sFGUID = bvd.dO(this.aPF.aau);
                if (this.aPI.contains(sFGUID)) {
                    return;
                }
                this.aPI.add(sFGUID);
                fxo fxo2 = new fxo();
                fxo2.gYN = 4;
                fxo2.gYP = sFGUID.getObjectSpaceGUID();
                icx icx2 = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
                icx2.jse = true;
                icx2.dzq = fxo2;
                this.MessageDelegator.w(icx2);
                break;
            }
            case INVITE_TO_PARTY: {
                assert (this.aPH == null);
                SFGUID sFGUID = this.aCY.Kw().getGUID();
                SFGUID sFGUID2 = bvd.dO(this.aPF.aau);
                fzr fzr2 = (fzr)this.MessageDelegator.a(17931, this.GUID, sFGUID);
                fzr2.UX = sFGUID;
                fzr2.hbq = sFGUID2;
                if (this.aCY.Kw().bRx().bfI()) {
                    this.MessageDelegator.w(fzr2);
                    break;
                }
                if (this.aCY.Kw().bRx().bfH().isLocked()) {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Player is not yet a member of a party.");
                    break;
                }
                this.bC(sFGUID);
                this.aPH = fzr2;
                return;
            }
            case INVITE_PLAYER_TO_HOUSE: {
                SFGUID sFGUID = bvd.dO(this.aPF.aau);
                this.aCY.Kw().bRB().jJ(sFGUID);
                break;
            }
            case TRANSFER_HOUSE_TO_PLAYER: {
                SFGUID sFGUID = bvd.dO(this.aPF.aau);
                this.aCY.Kw().bRB().go(sFGUID);
                break;
            }
            case START_PLAYER_TRADE: {
                if (this.BP() >= 1) break;
                evv evv2 = (evv)this.a(SFSessionConstants$SessionTypes.SESSION_TRADING);
                this.jwP.add(evv2);
                this.MessageDelegator.a(evv2);
                evv2.C(this.aPF.aau, this.aPF.bp);
                break;
            }
            case BUILD_CITY: {
                if (this.aCY == null) {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                keb keb2 = this.aCY.cdd().LI();
                if (keb2.aYG() != 1 || !keb2.bYe() || bvd.cVR.equals(this.aCY.Kw().nu())) break;
                if (this.aCY.Kw().nu() == null) {
                    // empty if block
                }
                auh auh2 = (auh)this.MessageDelegator.a(18693, this.getGUID(), this.aPF.aau);
                auh2.ai(this.aCY.Kw().nu());
                auh2.bY(this.aCY.Kw().getGUID());
                auh2.ga(this.aCY.Kw().aIp().ordinal());
                this.MessageDelegator.w(auh2);
                break;
            }
            case BIND_TO_CITY: {
                if (this.aCY == null) {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                assert (this.aCY.Kw() != null);
                assert (this.aCY.Kw().bRd() != null);
                this.aCY.Kw().bRd().mc(this.aPF.aau);
                break;
            }
            case PAY_HOUSE_TAXES: {
                if (this.aCY == null) {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                assert (this.aCY.Kw() != null);
                assert (this.aCY.Kw().bRB() != null);
                this.aCY.Kw().bRB().jI(this.aPF.aau);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Unknown contextcommand provided: " + (Object)((Object)sFContextConstants$ContextCommandTypes));
            }
        }
        this.aPF = null;
    }

    private void bC(SFGUID sFGUID) {
        assert (sFGUID != null);
        gin gin2 = (gin)this.MessageDelegator.a(17921, this.GUID, sFGUID);
        gin2.jse = true;
        gin2.gQ = sFGUID;
        gin2.dCC = sFGUID;
        this.MessageDelegator.w(gin2);
    }

    private void a(fre fre2) {
        int n2 = fre2.aTd();
        if (n2 == 0) {
            this.a(this.aPG.bu, null);
            this.aPG = null;
            return;
        }
        ArrayList arrayList = kvs.Il(3);
        if ((n2 & 2) > 0) {
            arrayList.add(SFContextConstants$ContextCommandTypes.BIND_TO_CITY.ordinal());
        }
        if ((n2 & 1) > 0) {
            arrayList.add(SFContextConstants$ContextCommandTypes.BUILD_CITY.ordinal());
        }
        int[] nArray = new int[arrayList.size()];
        int n3 = arrayList.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            nArray[i2] = (Integer)arrayList.get(i2);
        }
        if (fre2.aTe() && this.aCY != null) {
            this.aCY.Kw().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CITY_VULNERABLE_CAN_NOT_BUILD, new hbe[]{null});
        }
        this.a(this.aPG.bu, nArray);
        this.aPG = null;
    }

    private void a(dty dty2) {
        if (this.aCY == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() PlayerObject is null.");
            return;
        }
        if (this.aCY.atU() == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() Skillmanagerserver is null.");
            return;
        }
        int n2 = this.aCY.atU().uD();
        int n3 = this.aCY.Kw().getGUID().getObjectSpaceGUID();
        SFGUID sFGUID = bvd.f(bvd.cXe, n2, n3);
        dty2.hD(sFGUID);
        this.MessageDelegator.w(dty2);
    }

    private void a(ahz ahz2) {
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            fwr fwr2;
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (!(cbg2 instanceof fwr) || (fwr2 = (fwr)cbg2).Oc() == null || !fwr2.Oc().equals(ahz2.cC())) continue;
            fwr2.nA();
            return;
        }
    }

    private void a(frg frg2) {
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            fwr fwr2;
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (!(cbg2 instanceof fwr) || (fwr2 = (fwr)cbg2).Oc() == null || !fwr2.Oc().equals(frg2.cC())) continue;
            fwr2.nA();
            return;
        }
        dkh.c(5, "SFPlayerSessionManagerServer", "handleClanBankAccessRemoveMessage() Could not find banksessionhandler to stop.");
        dkh.c(5, "SFPlayerSessionManagerServer", "handleClanBankAccessRemoveMessage() FromGUID=" + frg2.cC());
    }

    private void a(giw giw2) {
        assert (this.aPF != null);
        if (giw2.aeC) {
            SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.aPF.hXS);
            switch (sFContextConstants$ContextCommandTypes) {
                case OPEN_CLAN_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC;
                    break;
                }
                default: {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleClanBankAccessResponse() Invalid banktype provided: " + (Object)((Object)sFSessionConstants$BankTypes));
                    this.aPF = null;
                    return;
                }
            }
            cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, this.GUID);
            cmx2.dNs = sFSessionConstants$BankTypes.ordinal();
            cmx2.cvj = this.aPF.Position;
            cmx2.dNt = this.aPF.aau;
            this.receiveMessage(cmx2);
        } else if (giw2.lGU) {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.aCY.getGUID());
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_ACCESS_DENIED);
            this.aCY.receiveMessage(heu2);
        } else {
            heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, this.aCY.getGUID());
            heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_DISABLED);
            this.MessageDelegator.w(heu3);
        }
        this.aPF = null;
    }

    private void a(hep hep2) {
        if (hep2.hWc <= 0) {
            this.a(this.aPG.bu, null);
            this.aPG = null;
            return;
        }
        int[] nArray = new int[]{SFContextConstants$ContextCommandTypes.PAY_HOUSE_TAXES.ordinal()};
        this.a(this.aPG.bu, nArray);
        this.aPG = null;
    }

    private void a(exh exh2) {
        assert (this.aPF != null);
        if (exh2.aeC) {
            if (exh2.aNR == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleLocalStorageObjectAccessResponse() BankGUID is null.");
                this.aPF = null;
                return;
            }
            SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.aPF.hXS);
            switch (sFContextConstants$ContextCommandTypes) {
                case OPEN_LOCAL_SAFE: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PLAYER_HOUSE_BANK;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC;
                    break;
                }
                default: {
                    dkh.c(5, "SFPlayerSessionManagerServer", "handleLocalStorageObjectAccessResponse() Invalid banktype provided: " + (Object)((Object)sFSessionConstants$BankTypes));
                    this.aPF = null;
                    return;
                }
            }
            cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, this.GUID);
            cmx2.dNs = sFSessionConstants$BankTypes.ordinal();
            cmx2.aNR = exh2.aNR;
            cmx2.cvj = this.aPF.Position;
            cmx2.dNt = this.aPF.aau;
            this.receiveMessage(cmx2);
        }
        this.aPF = null;
    }

    private void b(apm apm2) {
        if (apm2.bu == -1) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() MessageTag is invalid.");
            return;
        }
        if (this.aPG == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() ContextListRequest is null.");
            return;
        }
        if (this.aPG.bu != apm2.bu) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() ContextListRequest.MessageTag=" + this.aPG.bu);
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() Message.MessageTag=" + apm2.bu);
            return;
        }
        if (ResourceTree.isDescendant(this.aPG.ResourceType, lft.kYg)) {
            Object object;
            jis jis2 = this.aCY.Kw();
            ArrayList arrayList = kvs.Il(4);
            if (jis2 != null) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_TO_PARTY.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.START_PLAYER_TRADE.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.WHISPER_TO_PLAYER.ordinal());
            }
            if (jis2 != null && jis2.nu() != null && !jis2.nu().equals(bvd.cVR) && ((SFClanAccessLevelType)((Object)(object = (Object)((Object)jis2.aIp())))).canHandleRecruits()) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_TO_CLAN.ordinal());
            }
            if (jis2 != null && jis2.bRB().bBm()) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_PLAYER_TO_HOUSE.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.TRANSFER_HOUSE_TO_PLAYER.ordinal());
            }
            object = new int[arrayList.size()];
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                object[i2] = (Integer)arrayList.get(i2);
            }
            this.a(this.aPG.bu, (int[])object);
        } else {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() Unhandled resourcetype provided: '" + ResourceTree.getName(this.aPG.ResourceType) + "'");
            this.a(apm2.bu, null);
        }
        this.aPG = null;
    }

    private void a(gwm gwm2) {
        assert (this.aPF != null);
        assert (this.aPH != null);
        if (gwm2.hLn != 0) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handlePartyCreateResponse() Party could not be created: " + gwm2.hLn);
        } else {
            this.MessageDelegator.w(this.aPH);
        }
        this.aPF = null;
        this.aPH = null;
    }

    private void a(hhj hhj2) {
        if (hhj2.hXS < 0) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (hhj2.bp == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() MeshObjectGUID is null.");
            return;
        }
        if (hhj2.ResourceType <= 0) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ResourceType is invalid.");
            return;
        }
        if (hhj2.hXS < 0) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (hhj2.hXS >= SFContextConstants$ContextCommandTypes.values().length) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (this.aPF != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() CommandMessage is not null.");
            return;
        }
        this.aPF = hhj2;
        if (this.aCY.aup().pr(1344)) {
            this.aCY.baZ().hH(true);
        }
        if (this.aPF.aau != null && !this.aPF.aau.equals(bvd.cVR)) {
            int n2 = 0;
            n2 = ResourceTree.isDescendant(hhj2.ResourceType, lft.kYg) ? bvd.jE(hhj2.aau.getObjectSpaceGUID()) : bvd.jC(hhj2.aau.getObjectSpaceGUID());
            this.aPF.bp = bvd.i(this.aPF.bp, n2);
            this.aPF.aau = bvd.i(this.aPF.aau, n2);
        }
        if (hhj2.aau != null && hhj2.aau.equals(bvd.cVR)) {
            if (hhj2.Position == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() Position is null.");
                return;
            }
            this.y(hhj2.Position);
        } else {
            this.kC(hhj2.bp);
        }
    }

    private void a(lxl lxl2) {
        if (lxl2.bu == -1) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() MessageTag is invalid.");
            return;
        }
        if (lxl2.bp == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() MeshObjectGUID is null.");
            return;
        }
        if (lxl2.ResourceType <= 0) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ResourceType is invalid.");
            return;
        }
        if (this.aCY.KB()) {
            this.a(lxl2.bu, null);
            return;
        }
        if (this.aPG != null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ContextListRequest is not null.");
            this.a(lxl2.bu, null);
            return;
        }
        if (!this.aCY.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() PlayerObject is not alive.");
            this.a(lxl2.bu, null);
            return;
        }
        int n2 = this.GUID.getNodeID();
        lxl2.bp = bvd.i(lxl2.bp, n2);
        if (lxl2.aau != null && !lxl2.aau.equals(bvd.cVR)) {
            n2 = lft.Kn(lxl2.ResourceType) ? bvd.jE(lxl2.aau.getObjectSpaceGUID()) : bvd.jC(lxl2.aau.getObjectSpaceGUID());
            lxl2.aau = bvd.i(lxl2.aau, n2);
        }
        if (ResourceTree.isDescendant(lxl2.ResourceType, lft.kYg)) {
            if (lxl2.aau == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Player) PhysicalObjectGUID is null.");
                this.a(lxl2.bu, null);
                return;
            }
            this.aPG = lxl2;
            int n3 = 128;
            this.b(lxl2.aau, lxl2.bu, n3);
        } else if (ResourceTree.isDescendant(lxl2.ResourceType, lft.lcD)) {
            if (lxl2.aau == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(ClanStone) PhysicalObjectGUID is null.");
                this.a(lxl2.bu, null);
                return;
            }
            this.aPG = lxl2;
            fpg fpg2 = (fpg)this.MessageDelegator.a(18691, this.GUID, lxl2.aau);
            fpg2.ai(this.aCY.Kw().nu());
            fpg2.bY(this.aCY.Kw().getGUID());
            fpg2.ga(this.aCY.Kw().uB());
            this.MessageDelegator.w(fpg2);
        } else if (lft.Kf(lxl2.ResourceType)) {
            if (lxl2.aau == null) {
                dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Bank) PhysicalObjectGUID is null.");
                this.a(lxl2.bu, null);
                return;
            }
            ArrayList arrayList = kvs.Il(3);
            if (ResourceTree.isDescendant(lxl2.ResourceType, lft.lfM)) {
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_LOCAL_SAFE.ordinal());
            } else {
                if (lft.Kd(lxl2.ResourceType) || lft.Ke(lxl2.ResourceType)) {
                    this.a(lxl2.bu, null);
                    return;
                }
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal());
                if (this.aCY.Kw().nu() != null && this.aCY.Kw().aIp().hasAccessToClanVault()) {
                    arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal());
                }
            }
            int[] nArray = new int[arrayList.size()];
            int n4 = arrayList.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                nArray[i2] = (Integer)arrayList.get(i2);
            }
            this.a(lxl2.bu, nArray);
        } else if (ResourceTree.isDescendant(lxl2.ResourceType, lft.lfY)) {
            huj huj2 = (huj)this.MessageDelegator.a(23825, this.GUID, lxl2.aau);
            huj2.jse = true;
            this.MessageDelegator.w(huj2);
            this.aPG = lxl2;
        } else {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() Unhandled resourcetype provided: '" + ResourceTree.getName(lxl2.ResourceType) + "'");
            this.a(lxl2.bu, null);
        }
    }

    private void b(SFGUID sFGUID, int n2, int n3) {
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.jse = true;
        ggn2.bu = n2;
        ggn2.aNN = n3;
        this.MessageDelegator.w(ggn2);
    }

    private void a(int n2, int[] nArray) {
        jxs jxs2 = (jxs)this.MessageDelegator.a(4875, this.GUID, this.BN());
        jxs2.bu = n2;
        jxs2.jTQ = nArray;
        this.MessageDelegator.w(jxs2);
    }
}

