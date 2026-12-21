// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cbq
extends bzn
implements cgj {
    private Map ocp = ner.rzt();
    private Map ocq = ner.rzt();
    private Map ocr = ner.rzt();
    private Map ocs = ner.rzt();
    private boolean oct = false;
    private due ocu = null;
    private Set ddi = ner.rzl();
    private Map ocv = ner.rzk();
    private Map ocw = ner.rzk();
    private int nhc = 1;
    private Set ocx = ner.rzl();
    private Set ocy = ner.rzl();
    private Set ocz = ner.rzl();
    private SFVector3 Position;
    private double oda = 0.0;
    private static final double odb = 300.0;
    private static final double odc = 120.0;
    private static final double odd = 600.0;
    private static final float ode = 10.0f;

    public cbq() {
        super(true);
        this.ocu = new due();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.oda = this.MessageDelegator.fcs().TotalTime + 300.0 + nhd.aah(120.0, 600.0, Math.random());
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = new SFVector3(sFVector3);
    }

    private int fgl() {
        return this.nhc++;
    }

    public void aaa(mcf mcf2) {
        if (mcf2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "restoreVendorInventory(): OwnedVendorStorage is null");
            assert (false);
            return;
        }
        this.ocu.aad(mcf2);
    }

    public void aab(mcf mcf2) {
        if (mcf2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "restoreVendorInventory(): OwnedVendorStorage is null");
            assert (false);
            return;
        }
        this.ocu.aae(mcf2);
    }

    private void aaa(ftr ftr2, SFOwnedVendorError sFOwnedVendorError) {
        if (sFOwnedVendorError == null || sFOwnedVendorError == SFOwnedVendorError.OK) {
            sFOwnedVendorError = SFOwnedVendorError.InternalError;
        }
        switch (ftr2.kor()) {
            case 11799: {
                ftu ftu2 = (ftu)this.MessageDelegator.aap(11800, this.getGUID(), ftr2.aej());
                ftu2.aaa(sFOwnedVendorError);
                ftu2.nhn = ((ftt)ftr2).nhn;
                this.MessageDelegator.abd(ftu2);
                break;
            }
            case 11792: {
                fue fue2 = this.aab((fud)ftr2);
                fue2.aaa(sFOwnedVendorError);
                this.MessageDelegator.abd(fue2);
                break;
            }
            case 11796: {
                ftz ftz2 = (ftz)this.MessageDelegator.aap(11797, this.getGUID(), ftr2.aej());
                ftz2.aaa(sFOwnedVendorError);
                ftz2.nhn = ((fty)ftr2).nhn;
                this.MessageDelegator.abd(ftz2);
                break;
            }
            case 11801: {
                fug fug2 = (fug)this.MessageDelegator.aap(11802, this.getGUID(), ftr2.aej());
                fug2.aaa(sFOwnedVendorError);
                fug2.nhn = ((fuf)ftr2).nhn;
                this.MessageDelegator.abd(fug2);
                break;
            }
            case 11798: 
            case 11803: {
                break;
            }
            default: {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "sendFailResponse(): Can't handle " + String.valueOf(ftr2));
                assert (false);
                break;
            }
        }
    }

    private fue aab(fud fud2) {
        fue fue2 = (fue)this.MessageDelegator.aap(11793, this.getGUID(), fud2.aej());
        fue2.aaa(fud2);
        fue2.aaa(SFOwnedVendorError.OK);
        return fue2;
    }

    private void aaa(int n, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        cbm cbm2 = ((ccb)this.nuz).bba(n);
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "sendChatMessage(): Could not find InteractingClient " + n);
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), cbm2.oci);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.jth = 0;
        euj2.agbe = new nlg[]{new nly(this.nuz.fge())};
        this.MessageDelegator.abc(euj2);
    }

    private void aab(fuc fuc2) {
        for (SFGUID sFGUID : this.ddi) {
            fuc fuc3 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), sFGUID);
            fuc3.aaa(fuc2);
            fuc3.blt(-1);
            this.MessageDelegator.abd(fuc3);
        }
    }

    private void aaa(cbr cbr2, duf duf2) {
        ddr ddr2 = new ddr();
        ddr2.caq = duf2.bpj();
        ddr2.gjm = duf2.byd();
        ddr2.ResourceType = duf2.getResourceType();
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbr2.odg.getOSGUID());
        fnr2.nhn = -1;
        fnr2.ahvp = 0;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = cbr2.odg;
        fnr2.ahuw = true;
        fnr2.nra = new ddr[]{ddr2};
        this.MessageDelegator.abd(fnr2);
    }

    private boolean aaa(dug dug2) {
        return this.ocp.containsKey(dug2);
    }

    private boolean aaa(dug dug2, int n) {
        if (!dug2.isValid()) {
            return false;
        }
        if (this.ocp.containsKey(dug2)) {
            return false;
        }
        this.ocp.put(dug2, n);
        return true;
    }

    private boolean aab(dug dug2, int n) {
        if (!dug2.isValid()) {
            return false;
        }
        if (!this.ocp.containsKey(dug2)) {
            return false;
        }
        if ((Integer)this.ocp.get(dug2) != n) {
            return false;
        }
        this.ocp.remove(dug2);
        return true;
    }

    private void aaa(duf duf2) {
        fuc fuc2 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), this.getGUID());
        fuc2.afnn = 5;
        fuc2.nhn = -1;
        fuc2.zhg = duf2.jok();
        fuc2.gjm = duf2.byd();
        fuc2.aifw = duf2.jol();
        this.aab(fuc2);
    }

    private void aab(duf duf2) {
        fuc fuc2 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), this.getGUID());
        fuc2.afnn = 4;
        fuc2.nhn = -1;
        fuc2.zhg = duf2.jok();
        this.aab(fuc2);
    }

    private void aac(duf duf2) {
        fuc fuc2 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), this.getGUID());
        fuc2.ili = SFGUID.RESERVED_GUID;
        fuc2.afnn = 3;
        fuc2.nhn = -1;
        fuc2.zhg = duf2.jok();
        fuc2.gjm = duf2.byd();
        fuc2.caq = duf2.bpj();
        fuc2.ResourceType = duf2.getResourceType();
        fuc2.aifw = duf2.jol();
        this.aab(fuc2);
    }

    private boolean aab(fty fty2) {
        return true;
    }

    private boolean aab(fua fua2) {
        return true;
    }

    private boolean aab(fuf fuf2) {
        return true;
    }

    private boolean aac(fud fud2) {
        switch (fud2.afnn) {
            case 1: {
                if (fud2.aift < 0 || fud2.aift >= 10 || fud2.aifu == null || fud2.aifu.length() > 100) break;
                return true;
            }
            case 2: {
                if (fud2.aifv < 0 || fud2.ResourceName == null || fud2.ResourceName.length() > 100 || !SFGamelogicInfo.sby().aje(fud2.ResourceName)) break;
                return true;
            }
            case 3: {
                if (fud2.zhg == null || !fud2.zhg.isValid() || fud2.ili == null || fud2.ili.getNodeID() != fud2.aej().getNodeID() || fud2.aifw < 0) break;
                return true;
            }
            case 5: {
                if (fud2.zhg == null || !fud2.zhg.isValid() || fud2.aifw < 0) break;
                return true;
            }
            case 4: {
                if (fud2.zhg == null || !fud2.zhg.isValid()) break;
                return true;
            }
        }
        nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "sanityCheckMessage(): Invalid SFInteractionOwnedVendorUpdateRequestMessage from " + String.valueOf(fud2.aej()));
        return false;
    }

    private boolean aab(ftt ftt2) {
        boolean bl = true;
        bl = bl && ftt2.aife != null;
        bl = bl && ftt2.aiff != null;
        bl = bl && ftt2.ResourceTypes != null;
        bl = bl && ftt2.ahtg != null;
        bl = bl && ftt2.aife.length == ftt2.aiff.length;
        bl = bl && ftt2.aife.length == ftt2.ahtg.length;
        bl = bl && ftt2.aife.length == ftt2.ResourceTypes.length;
        boolean bl2 = bl = bl && ftt2.aife.length <= 200;
        if (!bl) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "sanityCheckMessage(): Invalid SFInteractionOwnedVendorBuyRequestMessage from " + String.valueOf(ftt2.aej()));
            return false;
        }
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11796: {
                if (!this.aab((fty)sFMessageBase)) break;
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 11798: {
                if (!this.aab((fua)sFMessageBase)) break;
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 11792: {
                if (!this.aac((fud)sFMessageBase)) break;
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 11799: {
                if (!this.aab((ftt)sFMessageBase)) break;
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 11801: {
                if (!this.aab((fuf)sFMessageBase)) break;
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 11803: {
                this.aaa((ftr)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 7951: {
                this.aaa((fvv)sFMessageBase);
                break;
            }
            case 7958: {
                this.aaa((fvs)sFMessageBase);
                break;
            }
            case 5634: {
                this.aac((gdr)sFMessageBase);
                break;
            }
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 20229: {
                this.aaa((hfc)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 26632: {
                this.aaa((gbr)sFMessageBase);
                break;
            }
            case 8001: {
                this.aaa((fxr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fxr fxr2) {
        if ((fxr2.aimg & 8) == 0) {
            return;
        }
        if (this.ocu == null) {
            return;
        }
        ccb ccb2 = (ccb)this.nuz;
        LinkedList linkedList = ner.rzo();
        ccb2.aaq(linkedList);
        for (duf[] dufArray : linkedList) {
            if (!this.ocx.contains(dufArray.dcl)) continue;
            this.ocz.add(dufArray.dcl);
            ccb2.bbb(dufArray.dcl);
            this.aaa(dufArray.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_DISCONNECT_PLAYER_ISBUSY);
        }
        duf[] dufArray = this.ocu.joh();
        if (dufArray == null) {
            return;
        }
        for (duf duf2 : dufArray) {
            if (this.aaa(duf2.jok())) continue;
            SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
            sFMiddlewareLogMessage.aol = 0;
            sFMiddlewareLogMessage.dfe = fxr2.aej().getObjectSpaceGUID();
            sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
            sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
            sFMiddlewareLogMessage.gnq = "Owned Vendor Wipe by " + fxr2.agms.getObjectSpaceGUID();
            sFMiddlewareLogMessage.biur = duf2.getResourceType() + " " + duf2.byd();
            this.MessageDelegator.aab(sFMiddlewareLogMessage);
            this.ocu.aac(duf2.jok());
            this.aab(duf2);
        }
        this.ocu.cdw(0);
    }

    private void aaa(gbr gbr2) {
        cdj[] cdjArray;
        gbs gbs2 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs2.blt(gbr2.hqo());
        gbs2.dqb = gbr2.dqb;
        gbs2.aisb = 4;
        duf[] dufArray = null;
        if (this.ocu != null) {
            dufArray = this.ocu.joh();
        }
        if (dufArray == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[dufArray.length];
            for (int i = 0; i < dufArray.length; ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = dufArray[i].byd();
                cdjArray[i].ResourceType = dufArray[i].getResourceType();
            }
        }
        gbs2.blt(gbr2.hqo());
        gbs2.aisa = cdjArray;
        this.MessageDelegator.abc(gbs2);
    }

    private void aaa(fnl fnl2) {
        int n = fnl2.hqo();
        if (n == -1) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleFunctionCompletionResultMessage(): Tag isn't set - likely item restore");
            return;
        }
        if (this.ocr.containsKey(n)) {
            this.aae(fnl2);
        } else if (this.ocq.containsKey(n)) {
            this.aad(fnl2);
        } else if (this.ocs.containsKey(n)) {
            this.aac(fnl2);
        } else {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleFunctionCompletionResultMessage(): Couldn't find state for tag " + n);
            assert (false);
        }
    }

    @Override
    public void aaa(cbm cbm2) {
        super.aaa(cbm2);
        ftv ftv2 = (ftv)this.MessageDelegator.aap(11803, cbm2.oci, this.getGUID());
        ftv2.dcl = cbm2.dcl;
        this.MessageDelegator.abd(ftv2);
    }

    @Override
    public void aab(cbm cbm2) {
        super.aab(cbm2);
        this.bat(cbm2.dcl);
    }

    private void bat(int n) {
        if (this.ocz.remove(n)) {
            return;
        }
        if (this.ocx.remove(n)) {
            this.aaa(n, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_OWNER);
        } else if (this.ocy.remove(n)) {
            this.aaa(n, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_PLAYER_PURCHASE);
        } else {
            this.aaa(n, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_PLAYER_NOPURCHASE);
        }
    }

    private void aaa(cbr cbr2, ftv ftv2) {
        ccb ccb2 = (ccb)this.nuz;
        cbm cbm2 = ccb2.bba(cbr2.dcl);
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "processClientUpdateMessage(): Couldn't find SFInteractingClient for node id " + cbr2.dcl);
            return;
        }
        ftw ftw2 = (ftw)this.MessageDelegator.aap(11804, this.getGUID(), cbm2.oci);
        ftw2.nvs = cbr2.nvs;
        ftw2.nvt = true;
        if (cbr2.nvs) {
            this.MessageDelegator.abc(ftw2);
            this.ocx.add(cbr2.dcl);
            this.aaa(cbr2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_OWNER);
            ArrayList arrayList = ner.rzj();
            ccb2.aaq(arrayList);
            for (cbm cbm3 : arrayList) {
                if (this.ocx.contains(cbm3.dcl)) continue;
                this.ocz.add(cbm3.dcl);
                ccb2.bbb(cbm3.dcl);
                this.aaa(cbm3.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_DISCONNECT_PLAYER_ISBUSY);
            }
        } else if (this.ocx.isEmpty()) {
            this.MessageDelegator.abc(ftw2);
            if (this.ocu.joe()) {
                this.aaa(cbr2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_HAVEITEMS);
            } else {
                this.aaa(cbr2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_NOITEMS);
            }
        } else {
            ftw2.nvt = false;
            this.MessageDelegator.abc(ftw2);
            this.ocz.add(cbr2.dcl);
            ccb2.bbb(cbr2.dcl);
            this.aaa(cbr2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_ISBUSY);
        }
    }

    private void aaa(cbr cbr2, fty fty2) {
        ftz ftz2 = (ftz)this.MessageDelegator.aap(11797, this.getGUID(), fty2.aej());
        ftz2.blt(fty2.hqo());
        ftz2.aifl = fty2.aifl;
        if ((fty2.aifl & 1) != 0) {
            ftz2.zhc = this.ocu.jof();
        }
        if ((fty2.aifl & 2) != 0) {
            if (!cbr2.nvs) {
                this.aaa(fty2, SFOwnedVendorError.NoAccess);
                return;
            }
            ftz2.aifn = this.ocu.jog();
        }
        if ((fty2.aifl & 4) != 0) {
            ftz2.aifm = this.ocu.joh();
        }
        if ((fty2.aifl & 8) != 0) {
            if (!cbr2.nvs) {
                this.aaa(fty2, SFOwnedVendorError.NoAccess);
                return;
            }
            ftz2.zhb = this.ocu.joi();
        }
        this.MessageDelegator.abd(ftz2);
    }

    private void aaa(cbr cbr2, fua fua2) {
        if (fua2.ahhx) {
            this.ddi.add(fua2.aej());
        } else {
            this.ddi.remove(fua2.aej());
        }
    }

    private void aaa(ftr ftr2) {
        if (this.nuz == null) {
            this.MessageDelegator.abd(ftr2);
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(ftr2.aej().getNodeID());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): Could not find InteractingClient for " + String.valueOf(ftr2.aej()));
            this.aaa(ftr2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        if (cbm2.och == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): SessionHandlerGUID is null for " + String.valueOf(cbm2));
            this.aaa(ftr2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        SFGUID sFGUID = net.dwn(cbm2.och.getObjectSpaceGUID());
        if (sFGUID == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): PSOGUID is null for " + String.valueOf(cbm2));
            this.aaa(ftr2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        cbr cbr2 = (cbr)this.ocv.get(sFGUID);
        if (cbr2 == null) {
            cbr2 = new cbr();
            cbr2.dcl = ftr2.aej().getNodeID();
            cbr2.dbz = sFGUID;
            this.ocv.put(sFGUID, cbr2);
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), sFGUID);
            gdv2.aiwr = false;
            gdv2.aiwq = 1;
            this.MessageDelegator.abd(gdv2);
        }
        cbr2.ely.add(ftr2);
    }

    private void aab(gdw gdw2) {
        cbr cbr2 = (cbr)this.ocv.get(gdw2.aej());
        if (cbr2 != null) {
            if (gdw2.nla == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Could not get PhysicalObjectGUID for " + String.valueOf(cbr2.dbz));
                this.aaa(cbr2);
            } else {
                if (cbr2.eiy != null) {
                    nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Already have PlayerObjectGUID " + String.valueOf(cbr2.eiy));
                    this.aaa(cbr2);
                    return;
                }
                cbr2.eiy = gdw2.nla;
                gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), cbr2.eiy);
                gdv2.aiwr = false;
                gdv2.aiwq = 680;
                this.MessageDelegator.abd(gdv2);
            }
        } else {
            SFGUID sFGUID = net.dwn(gdw2.aej().getObjectSpaceGUID());
            if (sFGUID == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Could not create PSOGUID from " + String.valueOf(gdw2.aej()));
                return;
            }
            cbr2 = (cbr)this.ocv.get(sFGUID);
            if (cbr2 == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Can't find associated ClientInfo for " + String.valueOf(gdw2));
                assert (false);
                return;
            }
            if (gdw2.odg == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): InventoryGUID not set for " + String.valueOf(sFGUID));
                this.aaa(cbr2);
                return;
            }
            if (gdw2.odh == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): BankGUID not set for " + String.valueOf(sFGUID));
                this.aaa(cbr2);
                return;
            }
            cbr2.odg = gdw2.odg;
            cbr2.esz = gdw2.esz;
            cbr2.odh = gdw2.odh;
            hfb hfb2 = (hfb)this.MessageDelegator.aap(20228, this.getGUID(), this.nuz.fgd());
            hfb2.dbz = cbr2.dbz;
            this.MessageDelegator.abd(hfb2);
        }
    }

    private void aaa(hfc hfc2) {
        cbr cbr2 = (cbr)this.ocv.get(hfc2.dbz);
        if (cbr2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleVendorPermissionResponseMessage(): Can't find associated ClientInfo for " + String.valueOf(hfc2));
            assert (false);
            return;
        }
        cbr2.odi = true;
        cbr2.nvs = hfc2.nvs;
        this.aaa(cbr2);
    }

    private void aaa(cbr cbr2) {
        block8: for (ftr ftr2 : cbr2.ely) {
            if (cbr2.odi) {
                switch (ftr2.kor()) {
                    case 11799: {
                        this.aaa(cbr2, (ftt)ftr2);
                        continue block8;
                    }
                    case 11792: {
                        this.aaa(cbr2, (fud)ftr2);
                        continue block8;
                    }
                    case 11798: {
                        this.aaa(cbr2, (fua)ftr2);
                        continue block8;
                    }
                    case 11796: {
                        this.aaa(cbr2, (fty)ftr2);
                        continue block8;
                    }
                    case 11801: {
                        this.aaa(cbr2, (fuf)ftr2);
                        continue block8;
                    }
                    case 11803: {
                        this.aaa(cbr2, (ftv)ftr2);
                        continue block8;
                    }
                }
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "clientInfoCollected(): Unhandled message " + String.valueOf(ftr2));
                assert (false);
                continue;
            }
            this.aaa(ftr2, SFOwnedVendorError.NotEnoughInformation);
        }
        this.ocv.remove(cbr2.dbz);
    }

    private void aaa(cbr cbr2, fuf fuf2) {
        if (!cbr2.nvs) {
            this.aaa(fuf2, SFOwnedVendorError.NoAccess);
            return;
        }
        if (this.ocu.joi() == 0) {
            this.aaa(fuf2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        ddr ddr2 = new ddr();
        ddr2.gjm = this.ocu.joi();
        ddr2.ResourceType = SFResourceConstants.ukv;
        ddr2.caq = null;
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbr2.odg.getOSGUID());
        fnr2.nhn = -1;
        fnr2.ahvp = 0;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = cbr2.odg;
        fnr2.ahuw = false;
        fnr2.nra = new ddr[]{ddr2};
        this.MessageDelegator.abd(fnr2);
        fug fug2 = (fug)this.MessageDelegator.aap(11802, this.getGUID(), fuf2.aej());
        fug2.nhn = fuf2.nhn;
        this.MessageDelegator.abd(fug2);
        this.ocu.cdw(0);
    }

    private void aaa(cbr cbr2, ftt ftt2) {
        Object object;
        int n;
        if (cbr2.nvs) {
            this.aaa(ftt2, SFOwnedVendorError.NoAccess);
            return;
        }
        long l = 0L;
        if (ftt2.aife.length == 0) {
            this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        for (n = 0; n < ftt2.aife.length; ++n) {
            dug dug2 = ftt2.aife[n];
            if (dug2 == null) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (!dug2.isValid()) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            object = this.ocu.aab(dug2);
            if (object == null) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (this.aaa(dug2)) {
                this.aaa(ftt2, SFOwnedVendorError.LockFailed);
                return;
            }
            if (((duf)object).getResourceType() != ftt2.ResourceTypes[n]) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((duf)object).jol() != ftt2.aiff[n]) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((duf)object).jol() == 0) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((duf)object).fnz()) {
                if (((duf)object).byd() < ftt2.ahtg[n]) {
                    this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                    return;
                }
            } else if (ftt2.ahtg[n] != 1) {
                this.aaa(ftt2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if ((l += (long)ftt2.ahtg[n] * (long)ftt2.aiff[n]) < Integer.MAX_VALUE) continue;
            this.aaa(ftt2, SFOwnedVendorError.TooManyItems);
            return;
        }
        n = this.fgl();
        for (int i = 0; i < ftt2.aife.length; ++i) {
            object = ftt2.aife[i];
            this.aaa((dug)object, n);
        }
        cbt cbt2 = new cbt();
        this.ocs.put(n, cbt2);
        cbt2.odr = ftt2;
        cbt2.odj = cbr2;
        cbt2.ods = l / 10L;
        if (l % 10L != 0L) {
            ++cbt2.ods;
        }
        if (ftt2.aifd) {
            cbt2.odg = cbr2.odh;
            cbt2.odt = dui.abc(cbt2.ods);
        } else {
            cbt2.odt = 0L;
            cbt2.odg = cbr2.odg;
        }
        cbt2.odu = dui.abd(cbt2.ods);
        object = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), cbt2.odg);
        ((fwz)object).ResourceType = SFResourceConstants.ukv;
        ((fwz)object).gjm = (int)(cbt2.ods + cbt2.odt);
        ((fwz)object).nhn = n;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(fxa fxa2) {
        Object object;
        int n = fxa2.hqo();
        cbt cbt2 = (cbt)this.ocs.get(n);
        if (cbt2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): No ItemBuyState found for tag " + n);
            assert (false);
            return;
        }
        if (!fxa2.aikt) {
            for (int i = 0; i < cbt2.odr.aife.length; ++i) {
                this.aab(cbt2.odr.aife[i], n);
            }
            this.aaa(cbt2.odr, SFOwnedVendorError.NotEnoughGold);
            this.ocs.remove(n);
            return;
        }
        boolean bl = true;
        for (int i = 0; i < cbt2.odr.aife.length; ++i) {
            object = this.ocu.aab(cbt2.odr.aife[i]);
            if (object == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + String.valueOf(cbt2.odr.aife[i]) + " no longer present");
                bl = false;
                break;
            }
            if (((duf)object).fnz() && cbt2.odr.ahtg[i] > ((duf)object).byd()) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + String.valueOf(cbt2.odr.aife[i]) + " quantity mismatch");
                bl = false;
                break;
            }
            if (((duf)object).getResourceType() == cbt2.odr.ResourceTypes[i]) continue;
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + String.valueOf(cbt2.odr.aife[i]) + " resourcetype mismatch");
            bl = false;
            break;
        }
        if (!bl) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Something failed, refunding " + (cbt2.ods + cbt2.odt) + " gold to " + String.valueOf(cbt2.odj.dbz));
            ddr ddr2 = new ddr();
            ddr2.gjm = (int)(cbt2.ods + cbt2.odt);
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.caq = null;
            object = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbt2.odg.getOSGUID());
            ((fnr)object).nhn = -1;
            ((fnr)object).ahvp = 0;
            ((fnr)object).hig = SFFunctionConstants.nin;
            ((fnr)object).SourceObjectGUID = this.GUID;
            ((fnr)object).TargetObjectGUID = cbt2.odg;
            ((fnr)object).ahuw = true;
            ((fnr)object).nra = new ddr[]{ddr2};
            this.MessageDelegator.abd((SFMessageBase)object);
            for (int i = 0; i < cbt2.odr.aife.length; ++i) {
                this.aab(cbt2.odr.aife[i], n);
            }
            this.aaa(cbt2.odr, SFOwnedVendorError.InternalError);
            this.ocs.remove(n);
            return;
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbt2.odj.odg.getOSGUID());
        fnr2.nhn = n;
        fnr2.ahvp = 8;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = cbt2.odj.odg;
        fnr2.ahuw = true;
        fnr2.nra = new ddr[cbt2.odr.aife.length];
        for (int i = 0; i < cbt2.odr.aife.length; ++i) {
            duf duf2 = this.ocu.aab(cbt2.odr.aife[i]);
            ddr ddr3 = new ddr();
            ddr3.caq = duf2.bpj();
            ddr3.gjm = cbt2.odr.ahtg[i];
            ddr3.ResourceType = duf2.getResourceType();
            fnr2.nra[i] = ddr3;
        }
        this.MessageDelegator.abd(fnr2);
    }

    private void aac(fnl fnl2) {
        int n = fnl2.hqo();
        cbt cbt2 = (cbt)this.ocs.get(n);
        if (cbt2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "itemBuyHandleFunctionCompletionResultMessage(): No ItemBuyState found for tag " + n);
            assert (false);
            return;
        }
        if (!fnl2.ahuc) {
            ddr ddr2 = new ddr();
            ddr2.gjm = (int)(cbt2.ods + cbt2.odt);
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.caq = null;
            fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbt2.odg.getOSGUID());
            fnr2.nhn = n;
            fnr2.ahvp = 0;
            fnr2.hig = SFFunctionConstants.nin;
            fnr2.SourceObjectGUID = this.GUID;
            fnr2.TargetObjectGUID = cbt2.odg;
            fnr2.ahuw = true;
            fnr2.nra = new ddr[]{ddr2};
            this.MessageDelegator.abd(fnr2);
            for (int i = 0; i < cbt2.odr.aife.length; ++i) {
                this.aab(cbt2.odr.aife[i], n);
            }
            this.aaa(cbt2.odr, SFOwnedVendorError.InternalError);
            this.ocs.remove(n);
            return;
        }
        for (int i = 0; i < cbt2.odr.aife.length; ++i) {
            dug dug2 = cbt2.odr.aife[i];
            duf duf2 = this.ocu.aab(dug2);
            if (duf2 == null) {
                nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "itemBuyHandleFunctionCompletionResultMessage(): Item at " + String.valueOf(dug2) + " no longer exists");
                continue;
            }
            if (duf2.fnz() && duf2.byd() > cbt2.odr.ahtg[i]) {
                duf2.akx(duf2.byd() - cbt2.odr.ahtg[i]);
                this.aaa(duf2);
            } else {
                this.ocu.aac(dug2);
                this.aab(duf2);
            }
            this.aab(dug2, n);
        }
        this.ocy.add(cbt2.odj.dcl);
        this.ocu.cdx((int)(cbt2.ods - cbt2.odu));
        ftu ftu2 = (ftu)this.MessageDelegator.aap(11800, this.getGUID(), cbt2.odr.aej());
        ftu2.nhn = cbt2.odr.nhn;
        this.MessageDelegator.abd(ftu2);
        this.ocs.remove(n);
    }

    private void aaa(cbr cbr2, fud fud2) {
        if (!cbr2.nvs) {
            this.aaa(fud2, SFOwnedVendorError.NoAccess);
            return;
        }
        if (fud2.ili != null) {
            fud2.ili = net.abd(this.getGUID().getNodeID(), fud2.ili);
        }
        if (fud2.afnn == 1) {
            if (fud2.aift < 0 || fud2.aift >= 10) {
                this.aaa(fud2, SFOwnedVendorError.InvalidCategory);
                return;
            }
            if (this.ocu.aaq(fud2.aift, fud2.aifu)) {
                for (SFGUID sFGUID : this.ddi) {
                    fuc fuc2 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), sFGUID);
                    fuc2.aaa(fud2);
                    fuc2.nhn = -1;
                    this.MessageDelegator.abc(fuc2);
                }
            }
            fue fue2 = this.aab(fud2);
            this.MessageDelegator.abd(fue2);
        } else if (fud2.afnn == 2) {
            if (SFGamelogicInfo.sby().brf(fud2.ResourceName) == null) {
                this.aaa(fud2, SFOwnedVendorError.InvalidResource);
                return;
            }
            if (this.ocu.aao(fud2.ResourceName, fud2.aifv)) {
                for (SFGUID sFGUID : this.ddi) {
                    fuc fuc3 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), sFGUID);
                    fuc3.aaa(fud2);
                    fuc3.nhn = -1;
                    this.MessageDelegator.abc(fuc3);
                }
            }
        } else if (fud2.afnn == 3) {
            this.aab(cbr2, fud2);
        } else if (fud2.afnn == 4) {
            this.aac(cbr2, fud2);
        } else {
            boolean bl;
            int n;
            duf duf2 = this.ocu.aab(fud2.zhg);
            if (duf2 == null) {
                this.aaa(fud2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (this.aaa(fud2.zhg)) {
                this.aaa(fud2, SFOwnedVendorError.LockFailed);
            }
            if ((n = fud2.aifw) < 0) {
                n = 0;
            }
            if (n > 100000000) {
                n = 100000000;
            }
            boolean bl2 = bl = n != duf2.jol();
            if (bl) {
                duf2.cdy(n);
            }
            fue fue3 = this.aab(fud2);
            if (bl) {
                for (SFGUID sFGUID : this.ddi) {
                    fuc fuc4 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), sFGUID);
                    fuc4.aaa(fud2);
                    fuc4.ResourceType = duf2.getResourceType();
                    fuc4.caq = duf2.bpj();
                    fuc4.gjm = duf2.byd();
                    this.MessageDelegator.abc(fuc4);
                }
            }
            this.MessageDelegator.abd(fue3);
        }
    }

    private void aab(cbr cbr2, fud fud2) {
        if (this.ocu.aab(fud2.zhg) != null) {
            this.aaa(fud2, SFOwnedVendorError.SlotTaken);
            return;
        }
        int n = this.fgl();
        if (!this.aaa(fud2.zhg, n)) {
            this.aaa(fud2, SFOwnedVendorError.SlotTaken);
            return;
        }
        cbs cbs2 = new cbs();
        cbs2.odk = fud2;
        cbs2.odj = cbr2;
        this.ocq.put(n, cbs2);
        this.bau(n);
    }

    private void aaa(int n, SFOwnedVendorError sFOwnedVendorError) {
        cbs cbs2 = (cbs)this.ocq.get(n);
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "failAddition(): No SFItemAdditionState for tag " + n);
            assert (false);
            return;
        }
        if (cbs2.odl != null) {
            fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.getGUID(), cbs2.odj.odg);
            fvt2.osj = new ngg[]{cbs2.odl};
            fvt2.aihv = new SFGUID[]{cbs2.odk.ili};
            this.MessageDelegator.abd(fvt2);
        }
        this.ocq.remove(n);
        this.aab(cbs2.odk.zhg, n);
        this.aaa(cbs2.odk, sFOwnedVendorError);
    }

    private void bau(int n) {
        cbs cbs2 = (cbs)this.ocq.get(n);
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n);
            assert (false);
            return;
        }
        fvu fvu2 = (fvu)this.MessageDelegator.aap(7949, this.getGUID(), cbs2.odj.odg);
        fvu2.aihv = new SFGUID[]{cbs2.odk.ili};
        fvu2.acom = true;
        fvu2.nhn = n;
        this.MessageDelegator.abd(fvu2);
        fvr fvr2 = (fvr)this.MessageDelegator.aap(7957, this.getGUID(), cbs2.odj.odg);
        fvr2.aihu = new SFGUID[]{cbs2.odk.ili};
        fvr2.aft = 2;
        fvr2.nhn = n;
        this.MessageDelegator.abd(fvr2);
    }

    private void bav(int n) {
        cbs cbs2 = (cbs)this.ocq.get(n);
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n);
            assert (false);
            return;
        }
        assert (cbs2.odo);
        assert (cbs2.odn);
        if (cbs2.odl == null) {
            this.aaa(n, SFOwnedVendorError.LockFailed);
            return;
        }
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cbs2.ResourceType);
        if (njb2 == null) {
            this.aaa(n, SFOwnedVendorError.ItemNotFound);
            return;
        }
        if (cbs2.ResourceType == SFResourceConstants.ukv) {
            this.aaa(n, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (SFGamelogicInfo.sby().adz(cbs2.ResourceType, SFResourceConstants.ukc) || SFGamelogicInfo.sby().adz(cbs2.ResourceType, SFResourceConstants.urt)) {
            this.aaa(n, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (SFResourceConstants.bup(cbs2.ResourceType) || SFResourceConstants.bug(cbs2.ResourceType) || SFResourceConstants.erl(cbs2.ResourceType) || SFResourceConstants.fdk(cbs2.ResourceType) || SFGamelogicInfo.sby().adz(cbs2.ResourceType, SFResourceConstants.vfy)) {
            this.aaa(n, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (cbs2.gjm > 20000) {
            this.aaa(n, SFOwnedVendorError.TooManyItems);
            return;
        }
        if (njb2.fnz()) {
            cbs2.odm = true;
            cbs2.odp = true;
            this.baw(n);
        } else {
            cbs2.odm = false;
            gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.getGUID(), cbs2.odk.ili);
            gdq2.aiwd = 4;
            gdq2.blt(n);
            this.MessageDelegator.abd(gdq2);
        }
    }

    private void baw(int n) {
        cbs cbs2 = (cbs)this.ocq.get(n);
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n);
            assert (false);
            return;
        }
        assert (cbs2.odp);
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.getGUID(), cbs2.odj.odg);
        fws2.ili = cbs2.odk.ili;
        fws2.ord = cbs2.odl;
        fws2.aikh = !cbs2.odm;
        fws2.nhn = n;
        this.MessageDelegator.abd(fws2);
    }

    private void bax(int n) {
        SFMessageBase sFMessageBase;
        cbs cbs2 = (cbs)this.ocq.get(n);
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n);
            assert (false);
            return;
        }
        assert (cbs2.odp);
        if (!cbs2.odq) {
            this.aaa(n, SFOwnedVendorError.ItemRemovalFailed);
            return;
        }
        duf duf2 = new duf(cbs2.ResourceType, cbs2.caq, cbs2.gjm, cbs2.odk.zhg, cbs2.odk.aifw);
        if (!this.ocu.aad(duf2)) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep4(): addItem failed");
            assert (false);
            this.aaa(cbs2.odj, duf2);
            this.aaa(n, SFOwnedVendorError.InternalError);
            return;
        }
        if (cbs2.odl != null) {
            sFMessageBase = (fvt)this.MessageDelegator.aap(7952, this.getGUID(), cbs2.odj.odg);
            ((fvt)sFMessageBase).osj = new ngg[]{cbs2.odl};
            ((fvt)sFMessageBase).aihv = new SFGUID[]{cbs2.odk.ili};
            this.MessageDelegator.abd(sFMessageBase);
        }
        this.aac(duf2);
        sFMessageBase = this.aab(cbs2.odk);
        this.MessageDelegator.abd(sFMessageBase);
        this.ocq.remove(n);
        this.aab(cbs2.odk.zhg, n);
    }

    private void aaa(fvv fvv2) {
        cbs cbs2 = (cbs)this.ocq.get(fvv2.hqo());
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryItemLockResponseMessage(" + String.valueOf(fvv2) + "): No SFItemAdditionState for tag " + fvv2.hqo());
            return;
        }
        if (fvv2.osj != null && fvv2.osj.length == 1) {
            cbs2.odl = fvv2.osj[0];
        }
        cbs2.odn = true;
        if (cbs2.odn && cbs2.odo) {
            this.bav(fvv2.hqo());
        }
    }

    private void aaa(fvs fvs2) {
        cbs cbs2 = (cbs)this.ocq.get(fvs2.hqo());
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryItemLockResponseMessage(" + String.valueOf(fvs2) + "): No SFItemAdditionState for tag " + fvs2.hqo());
            return;
        }
        if (fvs2.oba != null && fvs2.oba.length == 1 && fvs2.oba[0] != null) {
            cbs2.ResourceType = fvs2.oba[0].ResourceType;
            cbs2.gjm = fvs2.oba[0].gjm;
        } else {
            this.aaa(fvs2.hqo(), SFOwnedVendorError.ItemNotFound);
        }
        cbs2.odo = true;
        if (cbs2.odn && cbs2.odo) {
            this.bav(fvs2.hqo());
        }
    }

    private void aac(gdr gdr2) {
        cbs cbs2 = (cbs)this.ocq.get(gdr2.hqo());
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoAttributeResponseMessage(" + String.valueOf(gdr2) + "): No SFItemAdditionState for tag " + gdr2.hqo());
            return;
        }
        cbs2.caq = gdr2.caq;
        cbs2.odp = true;
        this.baw(gdr2.hqo());
    }

    private void aaa(fwl fwl2) {
        cbs cbs2 = (cbs)this.ocq.get(fwl2.hqo());
        if (cbs2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryOperationReceiptMessage(" + String.valueOf(fwl2) + "): No SFItemAdditionState for tag " + fwl2.hqo());
            return;
        }
        if (fwl2.rjq != 2) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryOperationReceiptMessage(): Operation isn't REMOVE_ITEM");
            return;
        }
        cbs2.odq = fwl2.agf;
        this.bax(fwl2.hqo());
    }

    private void aad(fnl fnl2) {
        assert (false);
    }

    private void aac(cbr cbr2, fud fud2) {
        if (this.ocu.aab(fud2.zhg) == null) {
            this.aaa(fud2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        int n = this.fgl();
        if (!this.aaa(fud2.zhg, n)) {
            this.aaa(fud2, SFOwnedVendorError.SlotTaken);
            return;
        }
        cbu cbu2 = new cbu();
        cbu2.odk = fud2;
        cbu2.odj = cbr2;
        this.ocr.put(n, cbu2);
        cbu2.odw = this.ocu.aab(cbu2.odk.zhg);
        this.ocu.aac(cbu2.odk.zhg);
        ddr ddr2 = new ddr();
        ddr2.caq = cbu2.odw.bpj();
        ddr2.gjm = cbu2.odw.byd();
        ddr2.ResourceType = cbu2.odw.getResourceType();
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.getGUID(), cbu2.odj.odg.getOSGUID());
        fnr2.nhn = n;
        fnr2.ahvp = 8;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = cbu2.odj.odg;
        fnr2.ahuw = true;
        fnr2.nra = new ddr[]{ddr2};
        this.MessageDelegator.abd(fnr2);
    }

    private void aae(fnl fnl2) {
        int n = fnl2.hqo();
        cbu cbu2 = (cbu)this.ocr.get(n);
        if (cbu2 == null) {
            nhv.aav(5, "SFInteractionLogicOwnedVendorServer", "itemDeletionHandleFunctionCompletionResultMessage(): No SFItemDeletionState for tag " + n);
            assert (false);
            return;
        }
        if (!fnl2.ahuc) {
            this.ocu.aad(cbu2.odw);
            this.ocr.remove(n);
            this.aab(cbu2.odk.zhg, n);
            this.aaa(cbu2.odk, SFOwnedVendorError.ItemCreationFailed);
            return;
        }
        this.aab(cbu2.odw);
        fue fue2 = this.aab(cbu2.odk);
        this.MessageDelegator.abd(fue2);
        this.ocr.remove(n);
        this.aab(cbu2.odk.zhg, n);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.oda) {
            return;
        }
        this.oda = sFGameTime.TotalTime + nhd.aah(120.0, 600.0, Math.random());
        if (!this.ocu.joe()) {
            return;
        }
        if (this.Position == null) {
            return;
        }
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.getGUID(), net.bozb);
        eud2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_SPAM_GOODS);
        eud2.agbk = this.Position;
        eud2.SphereRadius = 10.0f;
        this.MessageDelegator.abc(eud2);
    }
}

