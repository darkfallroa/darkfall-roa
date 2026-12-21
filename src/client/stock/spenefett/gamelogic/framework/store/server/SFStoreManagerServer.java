// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.store.server;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.store.server.SFStoreManagerServer$QueryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class SFStoreManagerServer
extends eaf {
    private Map aauu = ner.rzk();
    private final aiq aauv;
    private int bgu = 1;
    private Map bgv = ner.rzk();
    private SFGUID aauw;
    private SFGUID aaux;
    private SFGUID aauy;
    private ngg ord;
    private SFGUID odg;
    private SFGUID ili;
    private int aauz = 0;
    private int aava = 0;
    private String aavb;
    private String aavc;
    private Collection aavd = new ArrayList();
    private String aave;
    private static final int aavf = 1;
    private gun aavg;
    private static final int aavh = 1;
    private static final int aavi = 2;
    private static final int aavj = 3;
    private static final int cqno = 30;
    private rsd cqnp;
    private rsd cqnq;
    private final Set cqnr = new HashSet();
    private int cqns = 1;

    public SFStoreManagerServer(aiq aiq2) {
        super(true);
        this.aauv = aiq2;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28417: {
                this.aaa((gur)sFMessageBase);
                break;
            }
            case 28419: {
                this.aaa((gus)sFMessageBase);
                break;
            }
            case 28420: {
                this.aaa((gun)sFMessageBase);
                break;
            }
            case 28422: {
                this.aaa((guj)sFMessageBase);
                break;
            }
            case 7946: {
                this.aae((fwl)sFMessageBase);
                break;
            }
            case 28425: {
                this.aaa((guh)sFMessageBase);
                break;
            }
            case 13932: {
                this.aaa((fbk)sFMessageBase);
                break;
            }
            case 13944: {
                this.aaa((fbm)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 28428: {
                this.aaa((rsz)sFMessageBase);
                break;
            }
            case 5639: {
                this.aad((gdz)sFMessageBase);
                break;
            }
            case 28430: {
                this.aaa((rsy)sFMessageBase);
                break;
            }
            case 18180: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ale(String string) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(861337);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(gun gun2) {
        String string;
        this.aavg = gun2;
        this.aauw = gun2.aej();
        if (gun2.aauz <= 0) {
            string = nfb.bsxk.fjh();
        } else if (gun2.aava <= 0) {
            string = nfb.bsxj.fjh();
        } else if (this.aauv.axs() == SFDarkfallConstants.aag(gun2.aauz, gun2.aava)) {
            string = nfb.bsxi.fjh();
        } else {
            if (this.aauv.auz() == null) {
                this.aab(gun2);
            } else {
                this.khu();
            }
            return;
        }
        this.aab(false, string);
    }

    private void khu() {
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), this.aauv.auz());
        this.MessageDelegator.abd(fag2);
    }

    private void aab(fah fah2) {
        if (this.aavg == null) {
            return;
        }
        gun gun2 = this.aavg;
        this.aavg = null;
        int n = gun2.aauz;
        for (int i = 0; i < fah2.ehk().length; ++i) {
            if (n != fah2.ehk()[i]) continue;
            this.aab(gun2);
            return;
        }
        this.aab(false, nfb.bsxl.fjh());
    }

    private void aab(gun gun2) {
        cux cux2 = this.aauv.axi();
        if (cux2 == null) {
            return;
        }
        cdl cdl2 = cux2.hag();
        if (cdl2 == null) {
            return;
        }
        cdb cdb2 = cdl2.fgb();
        if (cdb2 == null) {
            return;
        }
        cdi cdi2 = cdb2.fmk().bci(SFResourceConstants.uef);
        if (cdi2 == null) {
            return;
        }
        ngg ngg2 = cdb2.fmj().ass(cdi2.getGUID());
        if (ngg2 == null) {
            return;
        }
        SFGUID sFGUID = cdb2.getGUID();
        this.ord = ngg2;
        this.odg = sFGUID;
        this.ili = cdi2.getGUID();
        fvy fvy2 = (fvy)this.MessageDelegator.aap(7953, this.GUID, sFGUID);
        fvy2.ili = cdi2.getGUID();
        fvy2.ord = ngg2;
        fvy2.aiic = 1;
        fvy2.aiid = false;
        fvy2.blt(1);
        this.MessageDelegator.abd(fvy2);
        this.aauz = gun2.aauz;
        this.aava = gun2.aava;
        String string = gun2.aauz + "|" + gun2.aava;
        String string2 = "INSERT INTO store_item_use_log(AccountID, CharacterID, Item, Notes) values(" + this.aauv.aei() + ", " + this.aauv.getGUID().getObjectSpaceGUID() + ", " + ebq.aoj(cdi2.getResourceName()) + ", " + ebq.aoj(string) + ")";
        this.ale(string2);
    }

    private void aab(boolean bl, String string) {
        if (this.aauw == null) {
            nhv.aav(5, "SFStoreManagerServer", "sendCharacterRaceChangeResponse() RequestedGUID is null");
            return;
        }
        guo guo2 = (guo)this.MessageDelegator.aap(28421, this.getGUID(), this.aauw);
        guo2.ajwx = bl;
        guo2.fte = string;
        this.MessageDelegator.abd(guo2);
        this.aauw = null;
    }

    private void aaa(guj guj2) {
        String string;
        if (guj2.aavb.isEmpty() || guj2.aavc.isEmpty()) {
            string = "New Name invalid";
        } else if (this.aauv.avw() == guj2.aavb && this.aauv.avy() == guj2.aavc) {
            string = "You picked the same name! Try new name.";
        } else {
            cux cux2 = this.aauv.axi();
            if (cux2 == null) {
                return;
            }
            cdl cdl2 = cux2.hag();
            if (cdl2 == null) {
                return;
            }
            cdb cdb2 = cdl2.fgb();
            if (cdb2 == null) {
                return;
            }
            cdi cdi2 = cdb2.fmk().bci(SFResourceConstants.ueg);
            if (cdi2 == null) {
                return;
            }
            ngg ngg2 = cdb2.fmj().ass(cdi2.getGUID());
            if (ngg2 == null) {
                return;
            }
            SFGUID sFGUID = cdb2.getGUID();
            this.ord = ngg2;
            this.odg = sFGUID;
            this.ili = cdi2.getGUID();
            this.aaux = guj2.aej();
            this.aavb = guj2.aavb;
            this.aavc = guj2.aavc;
            this.cgx(this.aauv.axt());
            String string2 = guj2.aavb + "|" + guj2.aavc;
            String string3 = "INSERT INTO store_item_use_log(AccountID, CharacterID, Item, Notes) values(" + this.aauv.aei() + ", " + this.aauv.getGUID().getObjectSpaceGUID() + ", " + ebq.aoj(cdi2.getResourceName()) + ", " + ebq.aoj(string2) + ")";
            this.ale(string3);
            return;
        }
        this.aac(false, string);
    }

    private void aaa(guh guh2) {
        String string;
        this.aauy = guh2.aej();
        if (guh2.aave.isEmpty()) {
            string = "New Name invalid";
        } else if (this.aauv.awc() == null || this.aauv.awc().isEmpty()) {
            string = "You are not in a clan to change it's name";
        } else if (this.aauv.awc() == guh2.aave) {
            string = "You picked the same name! Try new name.";
        } else if (this.aauv.ava() != SFClanAccessLevelType.getHigherRank()) {
            string = "You do not have permission to change clan name";
        } else {
            cux cux2 = this.aauv.axi();
            if (cux2 == null) {
                return;
            }
            cdl cdl2 = cux2.hag();
            if (cdl2 == null) {
                return;
            }
            cdb cdb2 = cdl2.fgb();
            if (cdb2 == null) {
                return;
            }
            cdi cdi2 = cdb2.fmk().bci(SFResourceConstants.ueh);
            if (cdi2 == null) {
                return;
            }
            ngg ngg2 = cdb2.fmj().ass(cdi2.getGUID());
            if (ngg2 == null) {
                return;
            }
            SFGUID sFGUID = cdb2.getGUID();
            this.ord = ngg2;
            this.odg = sFGUID;
            this.ili = cdi2.getGUID();
            this.aave = guh2.aave;
            this.ate(guh2.aave);
            String string2 = guh2.aave;
            String string3 = "INSERT INTO store_item_use_log(AccountID, CharacterID, Item, Notes) values(" + this.aauv.aei() + ", " + this.aauv.getGUID().getObjectSpaceGUID() + ", " + ebq.aoj(cdi2.getResourceName()) + ", " + ebq.aoj(string2) + ")";
            this.ale(string3);
            return;
        }
        this.aad(false, string);
    }

    private void aac(boolean bl, String string) {
        if (this.aaux == null) {
            nhv.aav(5, "SFStoreManagerServer", "sendCharacterNameChangeResponse() RequestedGUID is null");
            return;
        }
        guk guk2 = (guk)this.MessageDelegator.aap(28423, this.getGUID(), this.aaux);
        guk2.ajwu = bl;
        guk2.fte = string;
        this.MessageDelegator.abd(guk2);
        this.aaux = null;
    }

    private void aad(boolean bl, String string) {
        if (this.aauy == null) {
            nhv.aav(5, "SFStoreManagerServer", "sendCharacterClanNameChangeResponse() RequestedGUID is null");
            return;
        }
        gui gui2 = (gui)this.MessageDelegator.aap(28426, this.getGUID(), this.aauy);
        gui2.ajwt = bl;
        gui2.fte = string;
        this.MessageDelegator.abd(gui2);
        this.aauy = null;
    }

    private void aaa(gur gur2) {
        if (!this.aauv.awu()) {
            return;
        }
        if (gur2.ajwy) {
            this.aauu.remove(gur2.aaut);
            return;
        }
        eag eag2 = new eag();
        eag2.aaut = gur2.aaut;
        eag2.ProductName = gur2.ProductName;
        eag2.gjm = gur2.gjm;
        this.aauu.put(gur2.aaut, eag2);
        this.khv();
    }

    private void khv() {
        Object object2;
        if (this.aauu.isEmpty()) {
            return;
        }
        int n = 0;
        eag[] eagArray = new eag[this.aauu.size()];
        for (Object object2 : this.aauu.values()) {
            eagArray[n++] = object2;
        }
        SFGUID sFGUID = new SFGUID(this.aauv.axt(), net.bpct.getObjectSpaceGUID(), net.bpct.getObjectGUID());
        object2 = (gut)this.MessageDelegator.aap(28418, this.getGUID(), sFGUID);
        ((gut)object2).ajwz = eagArray;
        this.MessageDelegator.abd((SFMessageBase)object2);
    }

    private void aaa(gus gus2) {
        String string;
        if (gus2.aaut <= 0) {
            return;
        }
        if (rep.wmp()) {
            this.aauv.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("store_claim_after_tutorial"));
            this.khv();
            return;
        }
        eag eag2 = (eag)this.aauu.get(gus2.aaut);
        String string2 = string = eag2 == null ? "this character was never told about that purchase" : this.adc(eag2.ProductName, eag2.gjm);
        if (string != null) {
            nhv.aav(5, "SFStoreManagerServer", "handleReceiveItemRequestMessage() Claim refused, purchase left unclaimed: transaction " + gus2.aaut + " account " + this.aauv.aei() + " character " + this.aauv.getGUID().getObjectSpaceGUID() + " product '" + (eag2 == null ? "?" : eag2.ProductName) + "': " + string + ".");
            this.aauv.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("store_claim_unavailable"));
            this.khv();
            return;
        }
        String string3 = "CALL accounts.receiveStoreItem(" + gus2.aaut + ")";
        this.aaa(string3, false, gus2.aaut, SFStoreManagerServer$QueryType.RECEIVE_ITEM);
    }

    private String adc(String string, int n) {
        Object object;
        rcw rcw2 = rcw.cgw(string);
        if (rcw2 == null) {
            return "the product name does not parse";
        }
        if (n <= 0) {
            return "quantity " + n;
        }
        int n2 = SFGamelogicInfo.sby().arm(rcw2.getResourceName());
        if (n2 <= 0) {
            return "resource '" + rcw2.getResourceName() + "' is not in this node's resource tree (data older than the store row?)";
        }
        if (rcw2.wfz() && rcw2.aam((object = SFResourceConstants.bsp(n2)) != null ? ((dem)object).bpj() : null) == null) {
            return "the scroll's attribute template cannot carry its unlock name";
        }
        if (rcw2.wfy() && SFResourceConstants.fdn(n2)) {
            Object object2 = object = this.aauv.wfs() == null ? "this session has no cosmetic manager" : this.aauv.wfs().cij(rcw2.wfx());
            if (object != null) {
                return object;
            }
        }
        if (this.aauv.axi() == null || this.aauv.axi().hgs() == null) {
            return "no character or bank is loaded to deliver into";
        }
        return null;
    }

    private void cgx(int n) {
        String string = "select firstName, lastName from darkfall.login_characters";
        this.aaa(string, false, n, SFStoreManagerServer$QueryType.NAME_VALIDATION);
    }

    private void khw() {
        String string = "UPDATE darkfall.login_characters SET FirstName=" + ebq.aoj(this.aavb) + ", LastName=" + ebq.aoj(this.aavc) + " WHERE AccountID=" + this.aauv.aei() + " and CharacterID=" + this.aauv.getGUID().getObjectSpaceGUID() + " and GameID=1;";
        this.aaa(string, false, this.aauv.getGUID().getObjectSpaceGUID(), SFStoreManagerServer$QueryType.OTHER);
    }

    private void khx() {
        String string = this.aauv.avw().toLowerCase().trim() + " " + this.aauv.avy().toLowerCase().trim();
        String string2 = this.aavb + " " + this.aavc;
        String string3 = "Insert Into darkfall.player_aliases (AccountID,CharacterID,PreviousName,NewName) values(" + this.aauv.aei() + "," + this.aauv.getGUID().getObjectSpaceGUID() + "," + ebq.aoj(string) + "," + ebq.aoj(string2) + ");";
        this.aaa(string3, false, this.aauv.getGUID().getObjectSpaceGUID(), SFStoreManagerServer$QueryType.OTHER);
    }

    private void aba(String string, String string2) {
        if (!string.isEmpty() && !string2.isEmpty()) {
            gul gul2 = (gul)this.MessageDelegator.aap(28424, this.getGUID(), net.aagg);
            gul2.dfe = this.aauv.getGUID().getObjectSpaceGUID();
            gul2.ajww = string2;
            gul2.ajwv = string;
            this.MessageDelegator.abd(gul2);
        }
    }

    protected final void aaa(String string, boolean bl, int n, SFStoreManagerServer$QueryType sFStoreManagerServer$QueryType) {
        this.aaa(string, bl ? "Darkfall_Read" : "Darkfall", new eai(sFStoreManagerServer$QueryType, n));
    }

    private void aaa(String string, String string2, eai eai2) {
        int n = this.bgu++;
        this.bgv.put(n, eai2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aah(man man2) {
        if (!this.bgv.containsKey(man2.qqw())) {
            nhv.aav(5, "SFStoreManagerServer", "handleMiddlewareSQLResultMessage: Could not find context for " + String.valueOf(man2));
            assert (false);
            return;
        }
        eai eai2 = (eai)this.bgv.remove(man2.qqw());
        this.aaa(man2.qrc(), eai2);
    }

    private void aaa(noo noo2, eai eai2) {
        if (eai2.cqoa != null) {
            this.aab(noo2, eai2);
            return;
        }
        if (noo2.lrj() != 0) {
            if (eai2.aavl == SFStoreManagerServer$QueryType.RECEIVE_ITEM) {
                nhv.aav(5, "SFStoreManagerServer", "handlerQueryResults() receiveStoreItem failed for transaction " + eai2.aavm + " account " + this.aauv.aei() + ": SQL error " + noo2.lrj() + " - check whether it was marked received.");
            }
            return;
        }
        switch (eai2.aavl.ordinal()) {
            case 2: {
                if (noo2.sql().length > 0) {
                    this.aad(false, "Clan name is already in use");
                    break;
                }
                this.kia();
                break;
            }
            case 3: {
                if (noo2.sql().length > 0) {
                    this.aad(false, "There was an error with your name change contact support");
                    break;
                }
                this.khy();
                break;
            }
            case 0: {
                this.aai(noo2);
                break;
            }
            case 1: {
                if (noo2.sql().length > 0) {
                    this.aab(noo2, eai2.aavm);
                    break;
                }
                nhv.aav(3, "SFStoreManagerServer", "handlerQueryResults() receiveStoreItem returned nothing for transaction " + eai2.aavm + " account " + this.aauv.aei() + " (already received, or not this account's).");
                break;
            }
        }
    }

    private void aai(noo noo2) {
        Object object;
        if (noo2.sql().length == 0) {
            return;
        }
        for (int i = 0; i < noo2.sql().length; ++i) {
            object = ((noq)noo2.sql()[i].sqn()[0]).exk();
            String string = ((noq)noo2.sql()[i].sqn()[1]).exk();
            this.aavd.add(((String)object).toLowerCase() + " " + string.toLowerCase());
        }
        SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility.aaa(this.aavb, this.aavc, SFPlayerAccessLevelType.PLAYER, this.aavd);
        if (sFCharacterCreatorUtility$SFNameCheckResult == SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            object = (fvy)this.MessageDelegator.aap(7953, this.GUID, this.odg);
            ((fvy)object).ili = this.ili;
            ((fvy)object).ord = this.ord;
            ((fvy)object).aiic = 1;
            ((fvy)object).aiid = false;
            ((fwj)object).blt(2);
            this.MessageDelegator.abd((SFMessageBase)object);
            this.khw();
            this.khx();
            this.aba(this.aauv.awb(), this.aavb + " " + this.aavc);
            this.aauv.acw(this.aavb);
            this.aauv.acx(this.aavc);
            if (this.aauv.bae() != null && this.aauv.bae().bjh()) {
                this.aauv.bae().bjj();
            }
            this.aac(true, "");
        } else {
            this.aac(false, sFCharacterCreatorUtility$SFNameCheckResult.toString());
            this.aab(this.odg, this.ili, this.ord);
        }
    }

    private void aab(noo noo2, int n) {
        afm[] afmArray;
        String string = " - PAID PURCHASE NOT DELIVERED, refund it: transaction " + n + " account " + this.aauv.aei() + " character " + this.aauv.getGUID().getObjectSpaceGUID();
        rcw rcw2 = rcw.cgw(((noq)noo2.sql()[0].sqn()[0]).exk());
        if (rcw2 == null) {
            nhv.aav(5, "SFStoreManagerServer", "handleReceiveItemResult() Invalid store product definition" + string);
            return;
        }
        String string2 = rcw2.getResourceName();
        int n2 = ((nom)noo2.sql()[0].sqn()[1]).getValue();
        int n3 = SFGamelogicInfo.sby().arm(string2);
        if (n2 <= 0 || n3 <= 0) {
            nhv.aav(5, "SFStoreManagerServer", "handleReceiveItemResult() Invalid quantity or resource for " + string2 + string);
            return;
        }
        dem dem2 = SFResourceConstants.bsp(n3);
        afm[] afmArray2 = afmArray = dem2 != null ? dem2.bpj() : null;
        if (rcw2.wfz() && (afmArray = rcw2.aam(afmArray)) == null) {
            nhv.aav(5, "SFStoreManagerServer", "handleReceiveItemResult() Invalid unlock scroll attributes for " + string2 + string);
            return;
        }
        if (this.aauv.axi() == null || this.aauv.axi().hgs() == null) {
            nhv.aav(5, "SFStoreManagerServer", "handleReceiveItemResult() No character or bank to deliver " + string2 + " into" + string);
            return;
        }
        if (SFResourceConstants.buv(n3)) {
            dea dea2 = new dea();
            dea2.caq = afmArray;
            dea2.gjm = n2;
            dea2.ResourceType = n3;
            ArrayList arrayList = ner.rzj();
            dds.aaa(dea2, arrayList);
            ddr[] ddrArray = new ddr[arrayList.size()];
            arrayList.toArray(ddrArray);
            SFSessionObjectPlayer sFSessionObjectPlayer = this.aauv.axi().hgs();
            if (sFSessionObjectPlayer == null) {
                return;
            }
            fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
            fnr2.hig = SFFunctionConstants.nin;
            fnr2.SourceObjectGUID = this.aauv.aek();
            fnr2.TargetObjectGUID = sFSessionObjectPlayer.bet().getGUID();
            fnr2.nra = ddrArray;
            fnr2.ahuw = true;
            this.MessageDelegator.abd(fnr2);
        } else {
            for (int i = 0; i < n2; ++i) {
                dea dea3 = new dea();
                dea3.caq = rcw2.wfy() ? rcw2.aam(afmArray) : afmArray;
                dea3.gjm = 1;
                dea3.ResourceType = n3;
                ArrayList arrayList = ner.rzj();
                dds.aaa(dea3, arrayList);
                ddr[] ddrArray = new ddr[arrayList.size()];
                arrayList.toArray(ddrArray);
                SFSessionObjectPlayer sFSessionObjectPlayer = this.aauv.axi().hgs();
                if (sFSessionObjectPlayer == null) {
                    return;
                }
                fnr fnr3 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
                fnr3.hig = SFFunctionConstants.nin;
                fnr3.SourceObjectGUID = this.aauv.aek();
                fnr3.TargetObjectGUID = sFSessionObjectPlayer.bet().getGUID();
                fnr3.nra = ddrArray;
                fnr3.ahuw = true;
                this.MessageDelegator.abd(fnr3);
            }
        }
    }

    private void aae(fwl fwl2) {
        block0 : switch (fwl2.rjq) {
            case 7: {
                int n = fwl2.hqo();
                if (!fwl2.agf) {
                    switch (n) {
                        case 1: {
                            this.aab(false, nfb.bsxm.fjh());
                            break;
                        }
                        case 2: {
                            this.aac(false, "Item could not be removed from inventory.");
                            break;
                        }
                        case 3: {
                            this.aad(false, "Item could not be removed from inventory.");
                            break;
                        }
                        default: {
                            nhv.aav(5, "SFStoreManagerServer", "handleInventoryOperationReceipt() Unknown transaction type: " + n);
                        }
                    }
                    return;
                }
                switch (n) {
                    case 1: {
                        this.aauv.agj(SFDarkfallConstants.aag(this.aauz, this.aava));
                        this.aauv.agl(this.aauz);
                        if (this.aauv.ayl() != null) {
                            this.aauv.ayl().evf(this.aauz);
                        }
                        String string = "UPDATE darkfall.login_characters SET Race = " + this.aauz + ", Gender=" + this.aava + " WHERE AccountID = " + this.aauv.aei() + " and CharacterID = " + this.aauv.getGUID().getObjectSpaceGUID() + " and GameID = 1;";
                        this.aaa(string, false, this.aauv.getGUID().getObjectSpaceGUID(), SFStoreManagerServer$QueryType.OTHER);
                        this.aab(this.odg, this.ili, this.ord);
                        this.aab(true, "");
                        break block0;
                    }
                    case 2: {
                        this.aab(this.odg, this.ili, this.ord);
                        this.aac(true, "");
                        break block0;
                    }
                    case 3: {
                        this.aauv.acy(this.aave);
                        this.aab(this.odg, this.ili, this.ord);
                        this.aad(true, "Clan name change is a success to " + this.aave);
                        break block0;
                    }
                }
                nhv.aav(5, "SFStoreManagerServer", "handleInventoryOperationReceipt() Unknown transaction type: " + n);
                break;
            }
        }
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ngg2 != null);
        fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.GUID, sFGUID);
        fvt2.aihv = new SFGUID[]{sFGUID2};
        fvt2.osj = new ngg[]{ngg2};
        this.MessageDelegator.abd(fvt2);
    }

    private void ate(String string) {
        fbj fbj2 = (fbj)this.MessageDelegator.aap(13931, this.getGUID(), net.aagg);
        fbj2.fjk = string;
        fbj2.acom = true;
        this.MessageDelegator.abd(fbj2);
    }

    private void aaa(fbk fbk2) {
        if (!fbk2.agmt) {
            this.aauv.awc();
        }
        String string = "SELECT ClanName FROM clan_names WHERE GameID=" + SFDarkfallConfig.abkw + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   ClanName=" + ebq.aoj(this.aave);
        this.aaa(string, false, this.aauv.auz().getNodeID(), SFStoreManagerServer$QueryType.CLAN_NAME_CHECK);
    }

    private void aaa(fbm fbm2) {
        if (fbm2.agmt) {
            this.khz();
        } else {
            this.aad(false, "Failed to udpate due to a database issue contact support or a GM");
        }
    }

    private void khy() {
        fbl fbl2 = (fbl)this.MessageDelegator.aap(13943, this.getGUID(), net.aagg);
        fbl2.fjk = this.aauv.awc();
        fbl2.aave = this.aave;
        fbl2.acom = true;
        this.MessageDelegator.abd(fbl2);
    }

    private void khz() {
        if (this.aave != null && !this.aave.isEmpty()) {
            fvy fvy2 = (fvy)this.MessageDelegator.aap(7953, this.GUID, this.odg);
            fvy2.ili = this.ili;
            fvy2.ord = this.ord;
            fvy2.aiic = 1;
            fvy2.aiid = false;
            fvy2.blt(3);
            this.MessageDelegator.abd(fvy2);
        }
    }

    private void kia() {
        String string = "Call updateClanName(" + this.aauv.auz().getGUID() + ", " + ebq.aoj(this.aave) + ", " + ebq.aoj(this.aauv.awc()) + ", " + this.aauv.aei() + ");";
        this.aaa(string, false, this.aauv.auz().getObjectSpaceGUID(), SFStoreManagerServer$QueryType.CLAN_NAME_UPDATE);
    }

    private void aaa(rsz rsz2) {
        String[] stringArray;
        String string = rsz.cnx(rsz2.aai);
        if (string == null) {
            this.aaa(rsz2, rsz2.aai, 3);
            return;
        }
        rsd rsd2 = new rsd(rsz2, string, this.MessageDelegator.fcs().TotalTime);
        if (rsz2.cqyr) {
            if (this.aaa(this.cqnp)) {
                this.aaa(rsz2, string, 5);
                return;
            }
            stringArray = rsz2.ili;
            if (rsz2.ili != null) {
                rsz2.ili = net.abd(this.aauv.getGUID().getNodeID(), rsz2.ili);
            }
            if (this.bxt(rsz2.ili) == null) {
                nhv.aav(3, "SFStoreManagerServer", "Game time gift refused: no tradable Game Time Token " + String.valueOf(rsz2.ili) + " (client " + String.valueOf(stringArray) + ") for account " + this.aauv.aei() + ", or no character in the world to take it from.");
                this.aaa(rsz2, string, 4);
                return;
            }
            this.cqnp = rsd2;
        } else {
            if (this.aaa(this.cqnq)) {
                this.aaa(rsz2, string, 5);
                return;
            }
            this.cqnq = rsd2;
        }
        stringArray = string.split(" ");
        String string2 = "SELECT AccountID, CharacterID, FirstName, LastName FROM darkfall.login_characters WHERE Enabled = 1 AND GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND FirstName = " + ebq.aoj(stringArray[0]) + " AND LastName = " + ebq.aoj(stringArray[1]) + " LIMIT 1";
        this.aaa(string2, "Darkfall_Read", new eai(SFStoreManagerServer$QueryType.GIFT_LOOKUP, 0, rsd2));
    }

    private void aab(noo noo2, eai eai2) {
        switch (eai2.aavl.ordinal()) {
            case 4: {
                this.aaa(noo2, eai2.cqoa);
                break;
            }
            case 5: {
                this.aab(noo2, eai2.cqoa);
                break;
            }
            case 6: {
                this.abb(noo2);
                break;
            }
            default: {
                if (noo2.lrj() == 0) break;
                nhv.aav(5, "SFStoreManagerServer", "Game time gift log row for account " + this.aauv.aei() + " was not written: SQL error " + noo2.lrj() + ".");
            }
        }
    }

    private void aaa(noo noo2, rsd rsd2) {
        Object object;
        if (rsd2.cqnt.cqyr && rsd2 == this.cqnp && !this.aaa(rsd2)) {
            nhv.aav(3, "SFStoreManagerServer", "Game time gift: the lookup for '" + rsd2.cqnu + "' (account " + this.aauv.aei() + ") answered after the timeout; nothing was taken.");
            this.aaa(rsd2, rsd2.cqnu, 0);
            return;
        }
        if (rsd2 != (rsd2.cqnt.cqyr ? this.cqnp : this.cqnq)) {
            nhv.aav(3, "SFStoreManagerServer", "Game time gift: dropped a late " + (rsd2.cqnt.cqyr ? "commit" : "lookup") + " answer for '" + rsd2.cqnu + "' (account " + this.aauv.aei() + ").");
            return;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFStoreManagerServer", "Game time gift lookup of '" + rsd2.cqnu + "' for account " + this.aauv.aei() + " failed: SQL error " + noo2.lrj() + ".");
            this.aaa(rsd2, rsd2.cqnu, 0);
            return;
        }
        int n = -1;
        int n2 = -1;
        Object object2 = rsd2.cqnu;
        nop[] nopArray = noo2.sql();
        if (nopArray != null && nopArray.length > 0 && nopArray[0].sqn() != null && nopArray[0].sqn().length == 4) {
            object = nopArray[0].sqn();
            try {
                n = Integer.parseInt(object[0].toString());
                n2 = Integer.parseInt(object[1].toString());
            }
            catch (NumberFormatException numberFormatException) {
                n = -1;
            }
            if (object[2] instanceof noq && object[3] instanceof noq) {
                object2 = ((noq)object[2]).exk() + " " + ((noq)object[3]).exk();
            }
        }
        if (n <= 0) {
            this.aaa(rsd2, rsd2.cqnu, 3);
            return;
        }
        if (!rsd2.cqnt.cqyr) {
            this.aaa(rsd2, (String)object2, 1);
            return;
        }
        if (!this.bxu(rsd2.cqnt.ili)) {
            this.aaa(rsd2, (String)object2, 4);
            return;
        }
        rsd2.cqnw = true;
        rsd2.cqnx = n;
        rsd2.cqny = n2;
        rsd2.cqnz = object2;
        nhv.aav(3, "SFStoreManagerServer", "Game time gift: took 1 token from account " + this.aauv.aei() + " character " + this.aauv.getGUID().getObjectSpaceGUID() + "; granting 30 days to account " + n + " ('" + (String)object2 + "').");
        object = "UPDATE Accounts.user SET subend = GREATEST(IFNULL(subend, NOW()), NOW()) + INTERVAL 30 DAY WHERE AccountID = " + n;
        this.aaa((String)object, "Accounts", new eai(SFStoreManagerServer$QueryType.GIFT_GRANT, 0, rsd2));
    }

    private void aab(noo noo2, rsd rsd2) {
        if (noo2.lrj() != 0 || noo2.sqm() <= 0) {
            nhv.aav(5, "SFStoreManagerServer", "Game time gift from account " + this.aauv.aei() + " to account " + rsd2.cqnx + " ('" + rsd2.cqnz + "') was NOT granted (SQL error " + noo2.lrj() + ", rows " + noo2.sqm() + "); handing the token back.");
            this.xre();
            this.aaa(rsd2, rsd2.cqnz, 0);
            return;
        }
        nhv.aav(3, "SFStoreManagerServer", "Game time gift: account " + this.aauv.aei() + " gave 30 days to account " + rsd2.cqnx + " character " + rsd2.cqny + " ('" + rsd2.cqnz + "').");
        String string = "INSERT INTO game_time_gift_log (GiverAccountID, GiverCharacterID, RecipientAccountID, RecipientCharacterID, RecipientName, GameID, WorldID, Days) VALUES(" + this.aauv.aei() + ", " + this.aauv.getGUID().getObjectSpaceGUID() + ", " + rsd2.cqnx + ", " + rsd2.cqny + ", " + ebq.aoj(rsd2.cqnz) + ", " + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", 30)";
        this.aaa(string, "Darkfall", new eai(SFStoreManagerServer$QueryType.OTHER, 0, rsd2));
        this.aaa(rsd2, rsd2.cqnz, 2);
        if (rsd2.cqnx == this.aauv.aei()) {
            long l = System.currentTimeMillis();
            this.aauv.aai(Math.max(this.aauv.bat(), l) + 2592000000L);
            return;
        }
        String string2 = "SELECT FirstName, LastName FROM darkfall.login_characters WHERE Enabled = 1 AND GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND AccountID = " + rsd2.cqnx;
        this.aaa(string2, "Darkfall_Read", new eai(SFStoreManagerServer$QueryType.GIFT_ONLINE_CHECK, 0, rsd2));
    }

    private void abb(noo noo2) {
        if (noo2.lrj() != 0 || noo2.sql() == null) {
            return;
        }
        for (nop nop2 : noo2.sql()) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length != 2 || !(nojArray[0] instanceof noq) || !(nojArray[1] instanceof noq)) continue;
            this.cnu(((noq)nojArray[0]).exk() + " " + ((noq)nojArray[1]).exk());
        }
    }

    private void cnu(String string) {
        int n = this.cqns++;
        this.cqnr.add(n);
        gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.getGUID(), net.aagg);
        gdz2.nhn = n;
        gdz2.aai = string;
        this.MessageDelegator.abd(gdz2);
    }

    private void aad(gdz gdz2) {
        if (!this.cqnr.remove(gdz2.nhn) || gdz2.dbz == null) {
            return;
        }
        rsy rsy2 = (rsy)this.MessageDelegator.aap(28430, this.getGUID(), gdz2.dbz);
        rsy2.cqyp = this.aauv.awb() != null ? this.aauv.awb() : "";
        rsy2.eyk = 30;
        this.MessageDelegator.abd(rsy2);
    }

    private void aaa(rsy rsy2) {
        if (this.aauv.bba() != null) {
            this.aauv.bba().wmn();
        }
        if (!this.aauv.awu() || this.aauv.axt() <= 0) {
            return;
        }
        String string = rsy2.cqyp != null ? rsy2.cqyp : "";
        String string2 = nfb.cyjb.aad(new nly(String.valueOf(rsy2.eyk)), new nly(string)).fjh();
        bpy bpy2 = new bpy(this.MessageDelegator.kbu(), 0.0, string2, new String[]{SFConfirmationDialogConstants$ButtonTypes.Accept.name()});
        bpy2.Title = nfb.cyja.fjh();
        bpy2.mfa = 0;
        SFGUID sFGUID = net.aal(net.nlu, this.aauv.axt(), this.aauv.getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.getGUID(), sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        nhv.aav(3, "SFStoreManagerServer", "Game time gift: showed account " + this.aauv.aei() + " the popup for " + rsy2.eyk + " days from '" + string + "'.");
    }

    private boolean aaa(rsd rsd2) {
        return rsd2 != null && (rsd2.cqnw || this.MessageDelegator.fcs().TotalTime - rsd2.cqnv < 60.0);
    }

    private cdi bxt(SFGUID sFGUID) {
        cux cux2 = this.aauv.axi();
        if (sFGUID == null || cux2 == null || cux2.hgt() || cux2.hag() == null) {
            return null;
        }
        cdi cdi2 = cux2.haj().ase(sFGUID);
        if (cdi2 == null || cdi2.getResourceType() != SFResourceConstants.uec) {
            return null;
        }
        return cdi2;
    }

    private boolean bxu(SFGUID sFGUID) {
        boolean bl;
        ngg ngg2;
        cdi cdi2 = this.bxt(sFGUID);
        if (cdi2 == null) {
            return false;
        }
        cec cec2 = (cec)this.aauv.axi().hag().fgb();
        ngg ngg3 = ngg2 = bxs.aaa(cec2, cdi2) ? null : cec2.fmj().aax(cdi2.getGUID(), true);
        if (ngg2 == null) {
            nhv.aav(3, "SFStoreManagerServer", "Game time gift refused: token " + String.valueOf(cdi2.getGUID()) + " of account " + this.aauv.aei() + " is held by another operation.");
            return false;
        }
        if (cdi2.fnz()) {
            bl = cec2.aaa(cdi2.getGUID(), ngg2, 1);
            if (cec2.ase(cdi2.getGUID()) != null) {
                cec2.fmj().aaa(cdi2.getGUID(), ngg2);
            }
        } else {
            bl = cec2.abh(cdi2);
            cec2.fmj().aaa(cdi2.getGUID(), ngg2);
        }
        return bl;
    }

    private void xre() {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.aauv.getGUID(), this.aauv.getGUID());
        fww2.ResourceTypes = new int[]{SFResourceConstants.uec};
        fww2.ahtg = new int[]{1};
        fww2.acom = true;
        this.aauv.receiveMessage(fww2);
    }

    private void aaa(rsd rsd2, String string, int n) {
        if (rsd2 == this.cqnp) {
            this.cqnp = null;
        }
        if (rsd2 == this.cqnq) {
            this.cqnq = null;
        }
        this.aaa(rsd2.cqnt, string, n);
    }

    private void aaa(rsz rsz2, String string, int n) {
        rta rta2 = (rta)this.MessageDelegator.aap(28429, this.getGUID(), rsz2.aej());
        rta2.aai = string != null ? string : "";
        rta2.cqyr = rsz2.cqyr;
        rta2.agn = n;
        this.MessageDelegator.abd(rta2);
    }
}

