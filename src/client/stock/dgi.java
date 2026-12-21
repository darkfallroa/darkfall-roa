// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class dgi
extends dge {
    private List vrp = ner.dwb(1);
    private cux dwz = null;
    private int ohn = 1;
    private gkj vqn = null;
    private gkk vrq = null;
    private gfi vrr = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private List vrs = ner.rzj();

    @Override
    public cuu gpr() {
        return this.dwz;
    }

    public void aaw(cux cux2) {
        this.dwz = cux2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.ikb();
    }

    public void aaa(SFSessionConstants$BankTypes sFSessionConstants$BankTypes) {
        if (this.vrh.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.vrh.size(); ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (sFSessionHandler.ikf() != SFSessionConstants$SessionTypes.SESSION_BANK) continue;
            dfu dfu2 = (dfu)sFSessionHandler;
            if (dfu2.vpt != sFSessionConstants$BankTypes) continue;
            dfu2.ceg();
            --i;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        SFSessionHandler sFSessionHandler;
        int n;
        assert (sFGameTime != null);
        assert (this.dwz.gdz() != null);
        if (this.vrh.isEmpty()) {
            return;
        }
        SFVector3 sFVector3 = this.dwz.gdz().gav();
        this.vrp.clear();
        int n2 = this.vrh.size();
        block9: for (n = 0; n < n2; ++n) {
            sFSessionHandler = (SFSessionHandler)this.vrh.get(n);
            switch (sFSessionHandler.ikf()) {
                case SESSION_BANK: {
                    SFSessionHandler sFSessionHandler2 = (dfu)sFSessionHandler;
                    if (!((dfu)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_CRAFTING: {
                    SFSessionHandler sFSessionHandler2 = (dfx)sFSessionHandler;
                    if (!((dfx)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_MARKET: {
                    SFSessionHandler sFSessionHandler2 = (dgd)sFSessionHandler;
                    if (!((dgd)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_ENCHANTING: {
                    SFSessionHandler sFSessionHandler2 = (dga)sFSessionHandler;
                    if (!((dga)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_STORAGE: {
                    SFSessionHandler sFSessionHandler2 = (dgm)sFSessionHandler;
                    if (!((dgm)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_TRADING: {
                    SFSessionHandler sFSessionHandler2 = (dgr)sFSessionHandler;
                    if (!((dgr)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                case SESSION_VENDOR: {
                    SFSessionHandler sFSessionHandler2 = (dgv)sFSessionHandler;
                    if (!((dgv)sFSessionHandler2).afg(sFVector3)) continue block9;
                    this.vrp.add(sFSessionHandler);
                    continue block9;
                }
                default: {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "doTick() Unhandled sessionhandler found: " + String.valueOf((Object)sFSessionHandler.ikf()));
                    continue block9;
                }
            }
        }
        if (!this.vrp.isEmpty()) {
            n2 = this.vrp.size();
            for (n = 0; n < n2; ++n) {
                sFSessionHandler = (SFSessionHandler)this.vrp.get(n);
                sFSessionHandler.ceg();
            }
            this.vrp.clear();
        }
    }

    public void apu() {
        nhv.aav(3, "SFPlayerSessionManagerServer", "dumpContent() ###################################");
        nhv.aav(3, "SFPlayerSessionManagerServer", "dumpContent()           SESSIONHANDLERS          ");
        nhv.aav(3, "SFPlayerSessionManagerServer", "dumpContent() ###################################");
        int n = this.vrh.size();
        for (int i = 0; i < n; ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            nhv.aav(3, "", sFSessionHandler.toString());
        }
        nhv.aav(3, "SFPlayerSessionManagerServer", "dumpContent() ");
        nhv.aav(3, "SFPlayerSessionManagerServer", "dumpContent() ########    DUMP FINISHED    ########");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 4873: {
                this.aaa((gkj)sFMessageBase);
                break;
            }
            case 4874: {
                this.aaa((gkk)sFMessageBase);
                break;
            }
            case 13891: {
                this.aaa((fcy)sFMessageBase);
                break;
            }
            case 13892: {
                this.aaa((eyo)sFMessageBase);
                break;
            }
            case 17922: {
                this.aaa((gfo)sFMessageBase);
                break;
            }
            case 18433: {
                this.aaa((hcv)sFMessageBase);
                break;
            }
            case 18692: {
                this.aaa((ewv)sFMessageBase);
                break;
            }
            case 18694: {
                this.aac((exi)sFMessageBase);
                break;
            }
            case 18746: {
                this.aaa((exk)sFMessageBase);
                break;
            }
            case 23826: {
                this.aaa((fro)sFMessageBase);
                break;
            }
            case 25861: {
                this.aaa((fzz)sFMessageBase);
                break;
            }
            case 25864: {
                this.aaa((fzx)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            case 18743: {
                this.aaa((exv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gee gee2) {
        amm amm2 = gee2.dpi;
        if (amm2 == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() PLAYER KEY IS NULL.");
            assert (false);
            return;
        }
        int n = amm2.fai;
        SFGUID sFGUID = net.dwn(n);
        boolean bl = this.vrs.remove(sFGUID);
        if (!bl) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() PLAYER GUID " + String.valueOf(sFGUID) + " not in wisper list.");
            assert (false);
            return;
        }
        aml[] amlArray = gee2.aiww;
        if (amlArray == null || amlArray.length != 1 || amlArray[0] == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoManagerLookupPlayerResponseMessage() There is no player with GUID " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        aml aml2 = amlArray[0];
        String string = aml2.aai;
        SFGUID sFGUID2 = aml2.dbz;
        SFGUID sFGUID3 = net.acu(net.bpdb, this.dwz.bes().axt());
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.getGUID(), sFGUID3);
        euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        euk2.dbz = sFGUID2;
        euk2.agbp = string;
        euk2.agbq = this.dwz.bes().awb();
        euk2.agbr = "";
        this.MessageDelegator.abd(euk2);
    }

    public void ikb() {
        int n;
        ArrayList arrayList = ner.dwb(1);
        int n2 = this.vrh.size();
        for (n = 0; n < n2; ++n) {
            arrayList.add((SFSessionHandler)this.vrh.get(n));
        }
        if (!arrayList.isEmpty()) {
            n2 = arrayList.size();
            for (n = 0; n < n2; ++n) {
                SFSessionHandler sFSessionHandler = (SFSessionHandler)arrayList.get(n);
                sFSessionHandler.ceg();
            }
        }
    }

    @Override
    protected void aaa(gjz gjz2) {
        dfu dfu2 = (dfu)this.aab(SFSessionConstants$SessionTypes.SESSION_BANK);
        if (dfu2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginBankMessage() A bank sessionhandler already exists.");
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginBankMessage() PlayerObject is not alive.");
            return;
        }
        if (this.dwz.bes().avm()) {
            return;
        }
        SFSessionConstants$BankTypes sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.getBankType(gjz2.ajgc);
        if (sFSessionConstants$BankTypes.isClanBank() || sFSessionConstants$BankTypes.isClanBank2() || sFSessionConstants$BankTypes.isClanBank3() || sFSessionConstants$BankTypes.isClanBank4() || sFSessionConstants$BankTypes.isClanBank5()) {
            SFGUID sFGUID = this.dwz.bes().auz();
            if (sFGUID == null) {
                return;
            }
            gjz2.esz = sFGUID;
        } else if (sFSessionConstants$BankTypes.isPersonalBank()) {
            SFGUID sFGUID = ((SFSessionObjectPlayer)this.dwz.has()).bet().getGUID();
            if (sFSessionConstants$BankTypes.isPersonalExtensionBank()) {
                sFGUID = ((SFSessionObjectPlayer)this.dwz.has()).beu().getGUID();
            }
            gjz2.odh = sFGUID;
        }
        dfu2 = (dfu)this.aac(SFSessionConstants$SessionTypes.SESSION_BANK);
        this.vrh.add(dfu2);
        this.MessageDelegator.aaa(dfu2);
        dfu2.receiveMessage(gjz2);
    }

    private boolean clz(String string) {
        if (this.dwz.bes() == null) {
            return false;
        }
        double d = this.dwz.bes().vfi();
        if (d <= 0.0) {
            return false;
        }
        this.dwz.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmd(((nmc)nfb.cydi).ysb(), new nlg[]{new nls((int)Math.ceil(d))}));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void aaa(gkb gkb2) {
        dfx dfx2;
        if (this.clz("handleSessionBeginCraftingMessage")) {
            return;
        }
        dgd dgd2 = (dgd)this.aab(SFSessionConstants$SessionTypes.SESSION_MARKET);
        if (dgd2 != null) {
            dgd2.ceg();
            if (this.dwz.bes() != null) {
                this.dwz.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_SESSION_CLOSED_FOR_CRAFTING);
            }
        }
        if ((dfx2 = (dfx)this.aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING)) != null) {
            if (gkb2.vqp && !dfx2.vqp) {
                dfx2.receiveMessage(gkb2);
                return;
            }
            if (!gkb2.vqp) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginCraftingMessage() A crafting sessionhandler already exists.");
                return;
            }
            dfx2.ceg();
        } else {
            if (!this.dwz.hah().goy().fnf()) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginCraftingMessage() PlayerObject is not alive.");
                return;
            }
            if (this.dwz.bes().avm()) {
                return;
            }
        }
        if (this.dwz.hgt()) {
            return;
        }
        this.vqp = gkb2.vqp;
        dfx2 = (dfx)this.aac(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        this.vrh.add(dfx2);
        this.MessageDelegator.aaa(dfx2);
        dfx2.receiveMessage(gkb2);
    }

    @Override
    protected void aaa(gkd gkd2) {
        dgd dgd2;
        if (this.clz("handleSessionBeginMarketMessage")) {
            return;
        }
        dfx dfx2 = (dfx)this.aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if (dfx2 != null) {
            dfx2.ceg();
            if (this.dwz.bes() != null) {
                this.dwz.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CRAFTING_SESSION_CLOSED_FOR_MARKET);
            }
        }
        if ((dgd2 = (dgd)this.aab(SFSessionConstants$SessionTypes.SESSION_MARKET)) != null) {
            dgd2.ceg();
        }
        if (gkd2.vre == null) {
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            return;
        }
        if (this.dwz.bes().avm()) {
            return;
        }
        if (this.dwz.hgt()) {
            return;
        }
        dgd2 = (dgd)this.aac(SFSessionConstants$SessionTypes.SESSION_MARKET);
        this.vrh.add(dgd2);
        this.MessageDelegator.aaa(dgd2);
        dgd2.receiveMessage(gkd2);
    }

    @Override
    protected void aaa(gkc gkc2) {
        dgd dgd2 = (dgd)this.aab(SFSessionConstants$SessionTypes.SESSION_MARKET);
        if (dgd2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginCraftingMessage() A market session is active, cannot start an enchanting session.");
            return;
        }
        dga dga2 = (dga)this.aab(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        if (dga2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginEnchantingMessage() An enchanting sessionhandler already exists.");
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginEnchantingMessage() PlayerObject is not alive.");
            return;
        }
        if (this.dwz.bes().avm()) {
            return;
        }
        dga2 = (dga)this.aac(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        this.vrh.add(dga2);
        this.MessageDelegator.aaa(dga2);
        dga2.receiveMessage(gkc2);
    }

    @Override
    protected void aaa(gkg gkg2) {
        dgm dgm2 = (dgm)this.aab(SFSessionConstants$SessionTypes.SESSION_STORAGE);
        if (dgm2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginStorageMessage() A storage sessionhandler already exists: " + String.valueOf(dgm2));
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginStorageMessage() PlayerObject is not alive.");
            return;
        }
        if (this.dwz.bes().avm()) {
            return;
        }
        dgm2 = (dgm)this.aac(SFSessionConstants$SessionTypes.SESSION_STORAGE);
        this.vrh.add(dgm2);
        this.MessageDelegator.aaa(dgm2);
        dgm2.receiveMessage(gkg2);
    }

    @Override
    protected void aaa(gki gki2) {
        dgd dgd2 = (dgd)this.aab(SFSessionConstants$SessionTypes.SESSION_MARKET);
        if (dgd2 != null) {
            return;
        }
        dgv dgv2 = (dgv)this.aab(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        if (dgv2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginVendorMessage() A vendor sessionhandler already exists.");
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginVendorMessage() PlayerObject is not alive.");
            return;
        }
        if (this.dwz.bes().avm()) {
            return;
        }
        dgv2 = (dgv)this.aac(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        this.vrh.add(dgv2);
        this.MessageDelegator.aaa(dgv2);
        dgv2.receiveMessage(gki2);
    }

    @Override
    protected final void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.akci == 5635) {
            if (gxy2.akcj == -1) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() MessageTag is invalid.");
                return;
            }
            if (this.vrq == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() ContextListRequest is null.");
                return;
            }
            if (this.vrq.nhn != gxy2.akcj) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() ContextListRequest.MessageTag=" + this.vrq.nhn);
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() Message.FailedMessageTag=" + gxy2.akcj);
                return;
            }
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() TargetObject was not found.");
            this.aac(this.vrq.nhn, null);
            this.vrq = null;
        } else if (gxy2.akci == 13890) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSystemMessageSendingErrorMessage() Clan bank was not found.");
            this.vqn = null;
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    private SFSessionHandler aac(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        assert (sFSessionConstants$SessionTypes != null);
        SFSessionHandler sFSessionHandler = null;
        switch (sFSessionConstants$SessionTypes) {
            case SESSION_BANK: {
                sFSessionHandler = new dfu(this.ciu());
                break;
            }
            case SESSION_CRAFTING: {
                sFSessionHandler = new dfx(this.ciu());
                break;
            }
            case SESSION_ENCHANTING: {
                sFSessionHandler = new dga(this.ciu());
                break;
            }
            case SESSION_STORAGE: {
                sFSessionHandler = new dgm(this.ciu());
                break;
            }
            case SESSION_TRADING: {
                sFSessionHandler = new dgr(this.ciu());
                break;
            }
            case SESSION_VENDOR: {
                sFSessionHandler = new dgv(this.ciu());
                break;
            }
            case SESSION_MARKET: {
                sFSessionHandler = new dgd(this.ciu());
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerSessionManagerServer", "createSessionHandler() Unhandled sessiontype provided: " + String.valueOf((Object)sFSessionConstants$SessionTypes));
                return null;
            }
        }
        sFSessionHandler.setGUID(this.MessageDelegator.kbu());
        sFSessionHandler.aaa(this);
        return sFSessionHandler;
    }

    private SFGUID ikc() {
        return this.dwz.hbg().ity();
    }

    private int ciu() {
        return this.ohn++;
    }

    private int ijx() {
        int n = 0;
        int n2 = this.vrh.size();
        for (int i = 0; i < n2; ++i) {
            if (!(this.vrh.get(i) instanceof dgr)) continue;
            ++n;
        }
        return n;
    }

    private void aaa(hcv hcv2) {
        boolean bl = true;
        int n = -1;
        if (hcv2.dgh == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PersistentSessionObjectGUID is null.");
            bl = false;
        } else if (hcv2.akhf == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() DialogMessage is null.");
            bl = false;
        } else if (this.dwz.bes().avm()) {
            bl = false;
        } else if (this.dwz.bes().ado(hcv2.dgh)) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PersistentSessionObjectGUID=" + String.valueOf(hcv2.dgh) + " is ignored.");
            bl = false;
            n = 3;
        } else if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleTradingInviteRequest() PlayerObject is not alive.");
            bl = false;
            n = 5;
        } else if (this.ijx() >= 1) {
            bl = false;
            n = 6;
            if (SFDarkfallConfig.sah()) {
                bl = true;
                n = -1;
            }
        } else if (this.dwz.gvz() != null && this.dwz.gvz().ans() != null && this.dwz.gvz().ans().abq(this.dwz.getGUID())) {
            bl = false;
            n = 7;
        }
        if (!bl) {
            hcw hcw2 = (hcw)this.MessageDelegator.aap(18434, this.GUID, hcv2.aej());
            this.MessageDelegator.aab(hcv2, hcw2);
            hcw2.akhn = false;
            hcw2.agoz = n;
            hcw2.akho = this.dwz.bes().awb();
            this.MessageDelegator.abd(hcw2);
            return;
        }
        dgr dgr2 = (dgr)this.aac(SFSessionConstants$SessionTypes.SESSION_TRADING);
        this.vrh.add(dgr2);
        this.MessageDelegator.aaa(dgr2);
        dgr2.receiveMessage(hcv2);
    }

    @Override
    protected final void baj(SFGUID sFGUID) {
        assert (this.vqn != null);
        assert (sFGUID != null);
        nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectNotFound() MeshObject " + String.valueOf(sFGUID) + " was not found.");
        this.vqn = null;
    }

    @Override
    protected void aau(SFVector3 sFVector3, nir nir2) {
        assert (this.vqn != null);
        if (sFVector3 == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Position is null.");
            this.vqn = null;
            return;
        }
        if (!rbv.eti(this.vqn.ajgf) && !this.bvw(this.vqn.ResourceType)) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject has invalid objectstate.");
            this.vqn = null;
            return;
        }
        SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.vqn.ajgf);
        switch (sFContextConstants$ContextCommandTypes) {
            case OPEN_CLAN_ACCOUNT: 
            case OPEN_CLAN_ACCOUNT2: 
            case OPEN_CLAN_ACCOUNT3: 
            case OPEN_CLAN_ACCOUNT4: 
            case OPEN_CLAN_ACCOUNT5: 
            case OPEN_PERSONAL_ACCOUNT: 
            case OPEN_PERSONAL_ACCOUNT2: 
            case OPEN_LOCAL_SAFE: {
                if (ResourceTree.adz(this.vqn.ResourceType, SFResourceConstants.uxj) || ResourceTree.adz(this.vqn.ResourceType, SFResourceConstants.uzo)) {
                    this.vqn.Position = sFVector3;
                    fcx fcx2 = (fcx)this.MessageDelegator.aap(13890, this.GUID, this.vqn.nla);
                    fcx2.acom = true;
                    fcx2.dgh = this.dwz.bes().getGUID();
                    this.MessageDelegator.abd(fcx2);
                    return;
                }
                if (ResourceTree.adz(this.vqn.ResourceType, SFResourceConstants.vds)) {
                    this.vqn.Position = sFVector3;
                    fzy fzy2 = (fzy)this.MessageDelegator.aap(25860, this.GUID, this.vqn.nla);
                    fzy2.acom = true;
                    fzy2.mvx = this.dwz.bes().getGUID();
                    this.MessageDelegator.abd(fzy2);
                    return;
                }
                SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
                switch (sFContextConstants$ContextCommandTypes) {
                    case OPEN_CLAN_ACCOUNT: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC;
                        break;
                    }
                    case OPEN_CLAN_ACCOUNT2: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC2;
                        break;
                    }
                    case OPEN_CLAN_ACCOUNT3: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC3;
                        break;
                    }
                    case OPEN_CLAN_ACCOUNT4: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC4;
                        break;
                    }
                    case OPEN_CLAN_ACCOUNT5: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_STATIC5;
                        break;
                    }
                    case OPEN_PERSONAL_ACCOUNT: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_STATIC;
                        break;
                    }
                    case OPEN_PERSONAL_ACCOUNT2: {
                        sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_STATIC2;
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Invalid banktype provided: " + String.valueOf((Object)sFSessionConstants$BankTypes));
                        this.vqn = null;
                        return;
                    }
                }
                gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, this.GUID);
                gjz2.ajgc = sFSessionConstants$BankTypes.ordinal();
                gjz2.vpu = sFVector3;
                this.receiveMessage(gjz2);
                break;
            }
            case INVITE_TO_CLAN: {
                SFGUID sFGUID = net.bmt(this.vqn.nla);
                this.dwz.bes().ban().adm(sFGUID);
                break;
            }
            case OPEN_MARKET: {
                gkd gkd2 = (gkd)this.MessageDelegator.aap(4881, this.GUID, this.dwz.getGUID());
                gkd2.vre = this.vqn.Position;
                this.MessageDelegator.abd(gkd2);
                break;
            }
            case CHAOS_BINDSTONE_MENU: {
                Object object;
                if (this.dwz == null || this.dwz.had() == null) break;
                int n = SFSkillConstants.weg;
                if (!this.dwz.had().bzh(n)) {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC;
                    this.dwz.bes().aaa("You need skill 'Teleport Anchor' to create runebook entry.", sFChatConstants$ChatNotificationType);
                    break;
                }
                if (nir2 == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition(CHAOS STONE) rotation is null for chaos stone.");
                    break;
                }
                String string = SFResourceConstants.bsc(SFResourceConstants.ury);
                if (string == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition(CHAOS STONE) meshFileName is null for chaos stone.");
                    break;
                }
                Map map2 = afl.acb(string);
                if (map2 == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition(CHAOS STONE) attMap is null for chaos stone.");
                    break;
                }
                afk afk2 = (afk)map2.get("AttachPoint_Player_Spawn_Location");
                if (afk2 != null) {
                    object = nir2.akc(afk2.amy());
                    sFVector3.add((SFVector3)object);
                } else {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition(CHAOS STONE) ap is null for chaos stone.");
                }
                object = this.dwz.hag().fgb().fmk().bci(SFResourceConstants.vai);
                if (object == null) {
                    this.dwz.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ON_SCREEN_LARGE, new nly("You need an empty Runestone to mark this location!"));
                    break;
                }
                grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh2.SkillType = SFSkillConstants.weg;
                grh2.ConfigType = 12;
                grh2.TargetObjectGUID = ((ceh)object).getGUID();
                grh2.njt = this.vqn.dho;
                grh2.TargetPosition = sFVector3;
                grh2.TargetResourceType = SFResourceConstants.ury;
                grh2.hjo = this.ciu();
                this.dwz.had().aaf(grh2);
                break;
            }
            case CHAOS_BINDSTONE_ATTACK: {
                if (this.dwz == null) {
                    nhv.acy("SFPlayerSessionManagerServer", "handleMeshObjectPosition() player object is null.");
                    break;
                }
                fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.GUID, this.vqn.nla);
                fbq2.blt(bpb.lyt);
                SFGUID sFGUID = this.dwz.bes().auz();
                fbq2.ahp(sFGUID != null ? sFGUID : this.dwz.gwd());
                fbq2.bgu(this.dwz.gwd());
                this.MessageDelegator.abd(fbq2);
                break;
            }
            case CHAOS_BINDSTONE_CANCEL_CHALLENGE: {
                if (this.dwz == null) {
                    nhv.acy("SFPlayerSessionManagerServer", "handleMeshObjectPosition() player object is null.");
                    break;
                }
                fbq fbq3 = (fbq)this.MessageDelegator.aap(13952, this.GUID, this.vqn.nla);
                rbv.aaa(fbq3, this.dwz.gwd());
                this.MessageDelegator.abd(fbq3);
                break;
            }
            case BIND_TO_CHAOS_STONE: {
                if (this.dwz == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                assert (this.dwz.bes() != null);
                assert (this.dwz.bes().ayl() != null);
                this.dwz.bes().ayl().aht(this.vqn.nla);
                break;
            }
            case WHISPER_TO_PLAYER: {
                SFGUID sFGUID = net.bmt(this.vqn.nla);
                if (this.vrs.contains(sFGUID)) {
                    return;
                }
                this.vrs.add(sFGUID);
                amm amm2 = new amm();
                amm2.ehv = 4;
                amm2.fai = sFGUID.getObjectSpaceGUID();
                ged ged2 = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
                ged2.acom = true;
                ged2.dpi = amm2;
                this.MessageDelegator.abd(ged2);
                break;
            }
            case MUTE_VOICE: 
            case UNMUTE_VOICE: {
                if (this.dwz == null || this.dwz.bes() == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject or PSO is null");
                    break;
                }
                SFGUID sFGUID = net.bmt(this.vqn.nla);
                SFGUID sFGUID2 = net.acu(net.bpdb, this.dwz.bes().axt());
                eve eve2 = (eve)this.MessageDelegator.aap(2325, sFGUID2, net.bozb);
                eve2.agdq = new bil();
                eve2.agdq.dbz = sFGUID;
                eve2.aft = sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.MUTE_VOICE ? 3 : 4;
                this.MessageDelegator.abc(eve2);
                break;
            }
            case INVITE_TO_PARTY: {
                assert (this.vrr == null);
                SFGUID sFGUID = this.dwz.bes().getGUID();
                SFGUID sFGUID3 = net.bmt(this.vqn.nla);
                gfi gfi2 = (gfi)this.MessageDelegator.aap(17931, this.GUID, sFGUID);
                gfi2.aizz = sFGUID;
                gfi2.ajaa = sFGUID3;
                if (this.dwz.bes().azz().bdd()) {
                    this.MessageDelegator.abd(gfi2);
                    break;
                }
                if (this.dwz.bes().azz().bdc().btd()) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Player is not yet a member of a party.");
                    break;
                }
                this.bao(sFGUID);
                this.vrr = gfi2;
                return;
            }
            case INVITE_TO_DUEL: {
                this.dwz.bes().ady(net.bmt(this.vqn.nla));
                break;
            }
            case INVITE_PLAYER_TO_HOUSE: {
                SFGUID sFGUID = net.bmt(this.vqn.nla);
                this.dwz.bes().bae().agp(sFGUID);
                break;
            }
            case TRANSFER_HOUSE_TO_PLAYER: {
                SFGUID sFGUID = net.bmt(this.vqn.nla);
                this.dwz.bes().bae().agq(sFGUID);
                break;
            }
            case START_PLAYER_TRADE: {
                if (this.ijx() >= 1) break;
                dgr dgr2 = (dgr)this.aac(SFSessionConstants$SessionTypes.SESSION_TRADING);
                this.vrh.add(dgr2);
                this.MessageDelegator.aaa(dgr2);
                dgr2.acg(this.vqn.nla, this.vqn.dho);
                break;
            }
            case BUILD_CITY: {
                if (this.dwz == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                cnw cnw2 = this.dwz.hfk().goy();
                if (cnw2.gnl() != 1 || !cnw2.gok() || net.boys.equals(this.dwz.bes().auz())) break;
                if (this.dwz.bes().auz() == null) {
                    // empty if block
                }
                exh exh2 = (exh)this.MessageDelegator.aap(18693, this.getGUID(), this.vqn.nla);
                exh2.ahp(this.dwz.bes().auz());
                exh2.bgp(this.dwz.bes().getGUID());
                exh2.ckk(this.dwz.bes().avb());
                this.MessageDelegator.abd(exh2);
                break;
            }
            case CITY_MAINTENANCE: {
                if (this.dwz == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                cnw cnw3 = this.dwz.hfk().goy();
                if (cnw3.gnl() != 1 || !cnw3.gok() || net.boys.equals(this.dwz.bes().auz())) break;
                if (this.dwz.bes().auz() == null) {
                    // empty if block
                }
                exj exj2 = (exj)this.MessageDelegator.aap(18745, this.getGUID(), this.vqn.nla);
                exj2.ahp(this.dwz.bes().auz());
                exj2.bgp(this.dwz.bes().getGUID());
                exj2.ckk(this.dwz.bes().avb());
                this.MessageDelegator.abd(exj2);
                break;
            }
            case BIND_TO_CITY: {
                if (this.dwz == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                assert (this.dwz.bes() != null);
                assert (this.dwz.bes().ayl() != null);
                this.dwz.bes().ayl().aht(this.vqn.nla);
                break;
            }
            case PAY_HOUSE_TAXES: {
                if (this.dwz == null) {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() PlayerObject is null");
                    break;
                }
                assert (this.dwz.bes() != null);
                assert (this.dwz.bes().bae() != null);
                this.dwz.bes().bae().aaa(this.vqn.nla, this.dwz.bes().azx());
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleMeshObjectPosition() Unknown contextcommand provided: " + String.valueOf((Object)sFContextConstants$ContextCommandTypes));
            }
        }
        this.vqn = null;
    }

    private void bao(SFGUID sFGUID) {
        assert (sFGUID != null);
        gfn gfn2 = (gfn)this.MessageDelegator.aap(17921, this.GUID, sFGUID);
        gfn2.acom = true;
        gfn2.aom = sFGUID;
        gfn2.qsp = sFGUID;
        this.MessageDelegator.abd(gfn2);
    }

    private void aaa(exv exv2) {
        if (this.dwz == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() PlayerObject is null.");
            return;
        }
        if (this.dwz.hbg() == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() Skillmanagerserver is null.");
            return;
        }
        int n = this.dwz.hbg().axt();
        int n2 = this.dwz.bes().getGUID().getObjectSpaceGUID();
        SFGUID sFGUID = net.aal(net.bpct, n, n2);
        exv2.bfa(sFGUID);
        this.MessageDelegator.abd(exv2);
    }

    private void aaa(ewv ewv2) {
        int n = ewv2.ktl();
        if (n == 0) {
            this.aac(this.vrq.nhn, null);
            this.vrq = null;
            return;
        }
        ArrayList arrayList = ner.dwb(3);
        if ((n & 2) > 0) {
            arrayList.add(SFContextConstants$ContextCommandTypes.BIND_TO_CITY.ordinal());
        }
        if ((n & 1) > 0) {
            arrayList.add(SFContextConstants$ContextCommandTypes.BUILD_CITY.ordinal());
        }
        if ((n & 1) > 0) {
            arrayList.add(SFContextConstants$ContextCommandTypes.CITY_MAINTENANCE.ordinal());
        }
        int[] nArray = new int[arrayList.size()];
        int n2 = arrayList.size();
        for (int i = 0; i < n2; ++i) {
            nArray[i] = (Integer)arrayList.get(i);
        }
        if (ewv2.ktm() && this.dwz != null) {
            this.dwz.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CITY_VULNERABLE_CAN_NOT_BUILD, new nlg[]{null});
        }
        this.aac(this.vrq.nhn, nArray);
        this.vrq = null;
    }

    private void aac(exi exi2) {
        if (this.dwz == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() PlayerObject is null.");
            return;
        }
        if (this.dwz.hbg() == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() Skillmanagerserver is null.");
            return;
        }
        int n = this.dwz.hbg().axt();
        int n2 = this.dwz.bes().getGUID().getObjectSpaceGUID();
        SFGUID sFGUID = net.aal(net.bpbn, n, n2);
        exi2.bfa(sFGUID);
        this.MessageDelegator.abd(exi2);
    }

    private void aaa(exk exk2) {
        if (this.dwz == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() PlayerObject is null.");
            return;
        }
        if (this.dwz.hbg() == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleCityStructureListResponse() Skillmanagerserver is null.");
            return;
        }
        int n = this.dwz.hbg().axt();
        int n2 = this.dwz.bes().getGUID().getObjectSpaceGUID();
        SFGUID sFGUID = net.aal(net.bpbn, n, n2);
        exk2.bfa(sFGUID);
        this.MessageDelegator.abd(exk2);
    }

    private void aaa(fzx fzx2) {
        int n = this.vrh.size();
        for (int i = 0; i < n; ++i) {
            dfu dfu2;
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (!(sFSessionHandler instanceof dfu) || (dfu2 = (dfu)sFSessionHandler).iir() == null || !dfu2.iir().equals(fzx2.aej())) continue;
            dfu2.ceg();
            return;
        }
    }

    private void aaa(eyo eyo2) {
        int n = this.vrh.size();
        for (int i = 0; i < n; ++i) {
            dfu dfu2;
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (!(sFSessionHandler instanceof dfu) || (dfu2 = (dfu)sFSessionHandler).iir() == null || !dfu2.iir().equals(eyo2.aej())) continue;
            dfu2.ceg();
            return;
        }
        nhv.aav(5, "SFPlayerSessionManagerServer", "handleClanBankAccessRemoveMessage() Could not find banksessionhandler to stop.");
        nhv.aav(5, "SFPlayerSessionManagerServer", "handleClanBankAccessRemoveMessage() FromGUID=" + String.valueOf(eyo2.aej()));
    }

    private void aaa(fcy fcy2) {
        assert (this.vqn != null);
        if (fcy2.agly) {
            SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.vqn.ajgf);
            switch (sFContextConstants$ContextCommandTypes) {
                case OPEN_CLAN_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC;
                    break;
                }
                case OPEN_CLAN_ACCOUNT2: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC2;
                    break;
                }
                case OPEN_CLAN_ACCOUNT3: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC3;
                    break;
                }
                case OPEN_CLAN_ACCOUNT4: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC4;
                    break;
                }
                case OPEN_CLAN_ACCOUNT5: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.CLAN_BANK_DYNAMIC5;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT2: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC2;
                    break;
                }
                default: {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleClanBankAccessResponse() Invalid banktype provided: " + String.valueOf((Object)sFSessionConstants$BankTypes));
                    this.vqn = null;
                    return;
                }
            }
            gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, this.GUID);
            gjz2.ajgc = sFSessionConstants$BankTypes.ordinal();
            gjz2.vpu = this.vqn.Position;
            gjz2.vpz = this.vqn.nla;
            this.receiveMessage(gjz2);
        } else if (fcy2.agsf) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.dwz.getGUID());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_ACCESS_DENIED);
            this.dwz.receiveMessage(euj2);
        } else {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.dwz.getGUID());
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_DISABLED);
            this.MessageDelegator.abd(euj3);
        }
        this.vqn = null;
    }

    private void aaa(fro fro2) {
        if (fro2.aiad <= 0) {
            this.aac(this.vrq.nhn, null);
            this.vrq = null;
            return;
        }
        int[] nArray = new int[]{SFContextConstants$ContextCommandTypes.PAY_HOUSE_TAXES.ordinal()};
        this.aac(this.vrq.nhn, nArray);
        this.vrq = null;
    }

    private void aaa(fzz fzz2) {
        assert (this.vqn != null);
        if (fzz2.agly) {
            if (fzz2.odh == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleLocalStorageObjectAccessResponse() BankGUID is null.");
                this.vqn = null;
                return;
            }
            SFSessionConstants$BankTypes sFSessionConstants$BankTypes = null;
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.vqn.ajgf);
            switch (sFContextConstants$ContextCommandTypes) {
                case OPEN_LOCAL_SAFE: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PLAYER_HOUSE_BANK;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC;
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT2: {
                    sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC2;
                    break;
                }
                default: {
                    nhv.aav(5, "SFPlayerSessionManagerServer", "handleLocalStorageObjectAccessResponse() Invalid banktype provided: " + String.valueOf((Object)sFSessionConstants$BankTypes));
                    this.vqn = null;
                    return;
                }
            }
            gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, this.GUID);
            gjz2.ajgc = sFSessionConstants$BankTypes.ordinal();
            gjz2.odh = fzz2.odh;
            gjz2.vpu = this.vqn.Position;
            gjz2.vpz = this.vqn.nla;
            this.receiveMessage(gjz2);
        }
        this.vqn = null;
    }

    private void aaa(gdw gdw2) {
        if (gdw2.nhn == -1) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() MessageTag is invalid.");
            return;
        }
        if (this.vrq == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() ContextListRequest is null.");
            return;
        }
        if (this.vrq.nhn != gdw2.nhn) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() ContextListRequest.MessageTag=" + this.vrq.nhn);
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() Message.MessageTag=" + gdw2.nhn);
            return;
        }
        if (ResourceTree.adz(this.vrq.ResourceType, SFResourceConstants.ucs)) {
            SFClanAccessLevelType sFClanAccessLevelType;
            aiq aiq2 = this.dwz.bes();
            ArrayList arrayList = ner.dwb(4);
            if (aiq2 != null) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_TO_PARTY.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_TO_DUEL.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.START_PLAYER_TRADE.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.WHISPER_TO_PLAYER.ordinal());
            }
            if (aiq2 != null) {
                boolean bl = false;
                SFGUID sFGUID = net.bmt(this.vrq.nla);
                bil[] bilArray = aiq2.ayr().bbk();
                if (bilArray != null) {
                    for (int i = 0; i < bilArray.length; ++i) {
                        bil bil2 = bilArray[i];
                        if (bil2 == null || !sFGUID.equals(bil2.dbz)) continue;
                        bl = (bil2.jrc & 0x12) != 0;
                        break;
                    }
                }
                if (bl) {
                    arrayList.add(SFContextConstants$ContextCommandTypes.UNMUTE_VOICE.ordinal());
                } else {
                    arrayList.add(SFContextConstants$ContextCommandTypes.MUTE_VOICE.ordinal());
                }
            }
            if (aiq2 != null && aiq2.auz() != null && !aiq2.auz().equals(net.boys) && (sFClanAccessLevelType = aiq2.ayj()).canHandleRecruits()) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_TO_CLAN.ordinal());
            }
            if (aiq2 != null && aiq2.bae().bjh()) {
                arrayList.add(SFContextConstants$ContextCommandTypes.INVITE_PLAYER_TO_HOUSE.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.TRANSFER_HOUSE_TO_PLAYER.ordinal());
            }
            int[] nArray = new int[arrayList.size()];
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                nArray[i] = (Integer)arrayList.get(i);
            }
            this.aac(this.vrq.nhn, nArray);
        } else {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleObjectInfoGUIDResponse() Unhandled resourcetype provided: '" + ResourceTree.dww(this.vrq.ResourceType) + "'");
            this.aac(gdw2.nhn, null);
        }
        this.vrq = null;
    }

    private void aaa(gfo gfo2) {
        assert (this.vqn != null);
        assert (this.vrr != null);
        if (gfo2.ajar != 0) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handlePartyCreateResponse() Party could not be created: " + gfo2.ajar);
        } else {
            this.MessageDelegator.abd(this.vrr);
        }
        this.vqn = null;
        this.vrr = null;
    }

    private void aaa(gkj gkj2) {
        if (gkj2.ajgf < 0) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (gkj2.dho == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() MeshObjectGUID is null.");
            return;
        }
        if (gkj2.ResourceType <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ResourceType is invalid.");
            return;
        }
        if (gkj2.ajgf < 0) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (gkj2.ajgf >= SFContextConstants$ContextCommandTypes.values().length) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (this.vqn != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() CommandMessage is not null.");
            return;
        }
        this.vqn = gkj2;
        if (this.dwz.gvx().ada(1344)) {
            this.dwz.gvz().acb(true);
        }
        if (this.vqn.nla != null && !this.vqn.nla.equals(net.boys)) {
            int n = 0;
            n = ResourceTree.adz(gkj2.ResourceType, SFResourceConstants.ucs) ? net.dwk(gkj2.nla.getObjectSpaceGUID()) : net.dwi(gkj2.nla.getObjectSpaceGUID());
            this.vqn.dho = net.acu(this.vqn.dho, n);
            this.vqn.nla = net.acu(this.vqn.nla, n);
        }
        if (gkj2.nla != null && gkj2.nla.equals(net.boys)) {
            if (gkj2.Position == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandMessage() Position is null.");
                return;
            }
            this.aau(gkj2.Position, null);
        } else {
            this.bak(gkj2.dho);
        }
    }

    private void aaa(gkk gkk2) {
        if (gkk2.nhn == -1) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() MessageTag is invalid.");
            return;
        }
        if (gkk2.dho == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() MeshObjectGUID is null.");
            return;
        }
        if (gkk2.ResourceType <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ResourceType is invalid.");
            return;
        }
        if (this.dwz.hgt()) {
            this.aac(gkk2.nhn, null);
            return;
        }
        if (this.vrq != null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() ContextListRequest is not null.");
            this.aac(gkk2.nhn, null);
            return;
        }
        if (!this.dwz.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() PlayerObject is not alive.");
            this.aac(gkk2.nhn, null);
            return;
        }
        int n = this.GUID.getNodeID();
        gkk2.dho = net.acu(gkk2.dho, n);
        if (gkk2.nla != null && !gkk2.nla.equals(net.boys)) {
            n = SFResourceConstants.buq(gkk2.ResourceType) ? net.dwk(gkk2.nla.getObjectSpaceGUID()) : net.dwi(gkk2.nla.getObjectSpaceGUID());
            gkk2.nla = net.acu(gkk2.nla, n);
        }
        if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.ucs)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Player) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            this.vrq = gkk2;
            int n2 = 128;
            this.aag(gkk2.nla, gkk2.nhn, n2);
        } else if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.usa)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(ClanStone) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            this.vrq = gkk2;
            ewu ewu2 = (ewu)this.MessageDelegator.aap(18691, this.GUID, gkk2.nla);
            ewu2.ahp(this.dwz.bes().auz());
            ewu2.bgp(this.dwz.bes().getGUID());
            ewu2.avd(this.dwz.bes().avb());
            this.MessageDelegator.abd(ewu2);
        } else if (SFResourceConstants.bud(gkk2.ResourceType)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Bank) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            ArrayList arrayList = ner.dwb(3);
            if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.vds)) {
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT2.ordinal());
            } else {
                if (SFResourceConstants.bua(gkk2.ResourceType) || SFResourceConstants.bub(gkk2.ResourceType)) {
                    this.aac(gkk2.nhn, null);
                    return;
                }
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal());
                arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT2.ordinal());
                if (this.dwz.bes().auz() != null) {
                    if (this.dwz.bes().ayk().contains((Object)SFClanRole.VAULT_ONE_QUERY)) {
                        arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT2.ordinal());
                    }
                    if (this.dwz.bes().ayk().contains((Object)SFClanRole.VAULT_TWO_QUERY)) {
                        arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal());
                    }
                    if (this.dwz.bes().ayk().contains((Object)SFClanRole.VAULT_THREE_QUERY)) {
                        arrayList.add(SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT3.ordinal());
                    }
                }
            }
            int[] nArray = new int[arrayList.size()];
            int n3 = arrayList.size();
            for (int i = 0; i < n3; ++i) {
                nArray[i] = (Integer)arrayList.get(i);
            }
            this.aac(gkk2.nhn, nArray);
        } else if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.veg)) {
            frn frn2 = (frn)this.MessageDelegator.aap(23825, this.GUID, gkk2.nla);
            frn2.acom = true;
            this.MessageDelegator.abd(frn2);
            this.vrq = gkk2;
        } else if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.urz)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Chaos Stone) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            this.aac(gkk2.nhn, rbv.wej());
        } else if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.ury)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Chaos Stone) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            this.aac(gkk2.nhn, rbv.wei());
        } else if (ResourceTree.adz(gkk2.ResourceType, SFResourceConstants.usd)) {
            if (gkk2.nla == null) {
                nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest(Faction Stone) PhysicalObjectGUID is null.");
                this.aac(gkk2.nhn, null);
                return;
            }
            this.aac(gkk2.nhn, new int[]{SFContextConstants$ContextCommandTypes.HOLDING_PROSPERITY.ordinal()});
        } else {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionContextCommandsRequest() Unhandled resourcetype provided: '" + ResourceTree.dww(gkk2.ResourceType) + "'");
            this.aac(gkk2.nhn, null);
        }
    }

    private void aag(SFGUID sFGUID, int n, int n2) {
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.acom = true;
        gdv2.nhn = n;
        gdv2.aiwq = n2;
        this.MessageDelegator.abd(gdv2);
    }

    private void aac(int n, int[] nArray) {
        gkl gkl2 = (gkl)this.MessageDelegator.aap(4875, this.GUID, this.ikc());
        gkl2.nhn = n;
        gkl2.vqj = nArray;
        this.MessageDelegator.abd(gkl2);
    }

    public boolean ijy() {
        return this.ijx() > 0;
    }
}

