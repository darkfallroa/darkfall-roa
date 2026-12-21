// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cbx
extends bzo {
    private Set ock = ner.rzl();
    private static final int[] cnkw = new int[]{8};
    private static final int[] cnkx = new int[]{13};
    private static boolean cnky = false;

    public cbx() {
        super(true);
    }

    @Override
    protected void aaa(fun fun2) {
        SFFactionQuartermasterEntry sFFactionQuartermasterEntry;
        if (fun2.nvw == null) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() PlayerInventoryGUID is null.");
            return;
        }
        if (fun2.ili == null) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() ItemGUID is null.");
            return;
        }
        if (fun2.aigp <= 0) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() ItemQuantity is invalid.");
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(fun2.aej().getNodeID());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() Could not find an InteractingClient with NodeID=" + fun2.aej().getNodeID());
            return;
        }
        if (this.ock.contains(cbm2.dcl)) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() Logic on node " + cbm2.dcl + " already has a pending transaction.");
            this.ars(fun2.aej());
            return;
        }
        int n = net.dwk(fun2.nvw.getObjectSpaceGUID());
        fun2.nvw = net.acu(fun2.nvw, n);
        fun2.ili = net.acu(fun2.ili, this.GUID.getNodeID());
        cen cen2 = this.nuz.fgc().atf(fun2.ili);
        if (cen2 == null) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionRequest() ItemRep " + String.valueOf(fun2.ili) + " was not found.");
            return;
        }
        fun2.gdu = cen2.getResourceType();
        SFFactionQuartermasterEntry sFFactionQuartermasterEntry2 = sFFactionQuartermasterEntry = SFGamelogicInfo.yro().isEnabled() ? SFGamelogicInfo.yro().entryForVendor(this.nuz.fge()) : null;
        if (sFFactionQuartermasterEntry == null && SFFactionQuartermasterConfig.looksLikeQuartermaster(this.nuz.fge())) {
            if (!cnky) {
                cnky = true;
                nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "faction quartermaster " + this.nuz.fge() + " is not in factionquartermaster.xml (or the file is off): its sales are refused");
            }
            return;
        }
        if (sFFactionQuartermasterEntry != null) {
            fun2.yzq = 13;
            fun2.SkillType = sFFactionQuartermasterEntry.Alliance;
            fun2.yzx = cen2.getResourceType();
            fun2.ork = SFGamelogicInfo.yro().rowIndexFor(sFFactionQuartermasterEntry, cen2.getResourceType(), cen2.wml());
            roc.aaa((ccb)this.nuz, this.MessageDelegator, this.GUID, fun2, cnkx, this.nuz.fge());
            return;
        }
        int n2 = SFSlayerConfig.getSlayerBuyKind(cen2.getResourceType());
        if (n2 != -1) {
            fun2.yzq = 8;
            fun2.SkillType = n2;
            roc.aaa((ccb)this.nuz, this.MessageDelegator, this.GUID, fun2, cnkw, this.nuz.fge());
            return;
        }
        assert ((double)cen2.cbu() > 0.0);
        fun2.aigq = cen2.cbu();
        this.ock.add(cbm2.dcl);
        fun2.blt(cbm2.dcl);
        fun2.yzq = 3;
        drk drk2 = ((ccb)this.nuz).fkh();
        drk2.aaa(this.GUID, fun2);
        String string = "INSERT INTO vendor_buy_log (`GameID`,`WorldID`,`CharacterID`,`Vendor`,`Item`,`ItemCost`,`Quantity`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + fun2.dqd.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(this.nuz.fge()) + "," + fun2.gdu + "," + fun2.aigq + "," + fun2.aigp + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    protected void aaa(fuo fuo2) {
        cbm cbm2;
        if (fuo2.hqo() == -1) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionResponse() MessageTag is invalid.");
            return;
        }
        Integer n = new Integer(fuo2.hqo());
        if (!this.ock.contains(n)) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionResponse() Transaction with messagetag " + fuo2.hqo() + " was not found.");
            return;
        }
        this.ock.remove(n);
        if (fuo2.aigr) {
            // empty if block
        }
        if ((cbm2 = ((ccb)this.nuz).bba(fuo2.hqo())) == null) {
            nhv.aav(5, "SFInteractionLogicSellToPlayerServer", "handleTransactionResponse() Could not find an InteractingClient with NodeID=" + fuo2.hqo());
            return;
        }
        fuo2.aal(this.GUID);
        fuo2.bfa(net.acu(this.GUID, cbm2.dcl));
        this.MessageDelegator.abd(fuo2);
    }

    private void ars(SFGUID sFGUID) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = false;
        fuo2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
        this.MessageDelegator.abd(fuo2);
    }
}

