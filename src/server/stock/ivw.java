// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ivw
extends jfy
implements lct {
    private Map jjy = kvs.cgJ();
    private Map jjz = kvs.cgJ();
    private Map jjA = kvs.cgJ();
    private Map jjB = kvs.cgJ();
    private boolean jjC = false;
    private hjk huB = null;
    private Set dyC = kvs.cgA();
    private Map jjD = kvs.cgz();
    private Map jjE = kvs.cgz();
    private int cmP = 1;
    private Set jjF = kvs.cgA();
    private Set jjG = kvs.cgA();
    private Set jjH = kvs.cgA();
    private SFVector3 Position;
    private double jjI = 0.0;
    private static final double jjJ = 300.0;
    private static final double jjK = 120.0;
    private static final double jjL = 600.0;
    private static final float jjM = 10.0f;

    public ivw() {
        super(true);
        this.huB = new hjk();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jjI = this.MessageDelegator.yx().TotalTime + 300.0 + izc.g(120.0, 600.0, Math.random());
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = new SFVector3(sFVector3);
    }

    private int bKN() {
        return this.cmP++;
    }

    public void c(kdo kdo2) {
        if (kdo2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "restoreVendorInventory(): OwnedVendorStorage is null");
            assert (false);
            return;
        }
        this.huB.a(kdo2);
    }

    public void d(kdo kdo2) {
        if (kdo2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "restoreVendorInventory(): OwnedVendorStorage is null");
            assert (false);
            return;
        }
        this.huB.b(kdo2);
    }

    private void a(fda fda2, SFOwnedVendorError sFOwnedVendorError) {
        if (sFOwnedVendorError == null || sFOwnedVendorError == SFOwnedVendorError.OK) {
            sFOwnedVendorError = SFOwnedVendorError.InternalError;
        }
        switch (fda2.caC()) {
            case 11799: {
                gxs gxs2 = (gxs)this.MessageDelegator.a(11800, this.getGUID(), fda2.cC());
                gxs2.a(sFOwnedVendorError);
                gxs2.bu = ((epd)fda2).bu;
                this.MessageDelegator.w(gxs2);
                break;
            }
            case 11792: {
                evt evt2 = this.a((bru)fda2);
                evt2.a(sFOwnedVendorError);
                this.MessageDelegator.w(evt2);
                break;
            }
            case 11796: {
                fgu fgu2 = (fgu)this.MessageDelegator.a(11797, this.getGUID(), fda2.cC());
                fgu2.a(sFOwnedVendorError);
                fgu2.bu = ((gbu)fda2).bu;
                this.MessageDelegator.w(fgu2);
                break;
            }
            case 11801: {
                bcz bcz2 = (bcz)this.MessageDelegator.a(11802, this.getGUID(), fda2.cC());
                bcz2.a(sFOwnedVendorError);
                bcz2.bu = ((eyw)fda2).bu;
                this.MessageDelegator.w(bcz2);
                break;
            }
            case 11798: 
            case 11803: {
                break;
            }
            default: {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "sendFailResponse(): Can't handle " + fda2);
                assert (false);
                break;
            }
        }
    }

    private evt a(bru bru2) {
        evt evt2 = (evt)this.MessageDelegator.a(11793, this.getGUID(), bru2.cC());
        evt2.a(bru2);
        evt2.a(SFOwnedVendorError.OK);
        return evt2;
    }

    private void a(int n2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        cis cis2 = ((inn)this.fZT).Dy(n2);
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "sendChatMessage(): Could not find InteractingClient " + n2);
            return;
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), cis2.dGk);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKN = 0;
        heu2.aKO = new hbe[]{new lns(this.fZT.getVendorName())};
        this.MessageDelegator.d(heu2);
    }

    private void b(frj frj2) {
        for (SFGUID sFGUID : this.dyC) {
            frj frj3 = (frj)this.MessageDelegator.a(11794, this.getGUID(), sFGUID);
            frj3.a(frj2);
            frj3.j(-1);
            this.MessageDelegator.w(frj3);
        }
    }

    private void a(ijd ijd2, ixa ixa2) {
        ft ft2 = new ft();
        ft2.jZ = ixa2.ey();
        ft2.jW = ixa2.eo();
        ft2.ResourceType = ixa2.br();
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.getGUID(), ijd2.aNO.getOSGUID());
        itz2.bu = -1;
        itz2.aYS = 0;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = ijd2.aNO;
        itz2.jhq = true;
        itz2.ctM = new ft[]{ft2};
        this.MessageDelegator.w(itz2);
    }

    private boolean e(gzx gzx2) {
        return this.jjy.containsKey(gzx2);
    }

    private boolean b(gzx gzx2, int n2) {
        if (!gzx2.isValid()) {
            return false;
        }
        if (this.jjy.containsKey(gzx2)) {
            return false;
        }
        this.jjy.put(gzx2, n2);
        return true;
    }

    private boolean c(gzx gzx2, int n2) {
        if (!gzx2.isValid()) {
            return false;
        }
        if (!this.jjy.containsKey(gzx2)) {
            return false;
        }
        if ((Integer)this.jjy.get(gzx2) != n2) {
            return false;
        }
        this.jjy.remove(gzx2);
        return true;
    }

    private void f(ixa ixa2) {
        frj frj2 = (frj)this.MessageDelegator.a(11794, this.getGUID(), this.getGUID());
        frj2.RV = 5;
        frj2.bu = -1;
        frj2.bkg = ixa2.bLf();
        frj2.jW = ixa2.eo();
        frj2.bkh = ixa2.bLg();
        this.b(frj2);
    }

    private void g(ixa ixa2) {
        frj frj2 = (frj)this.MessageDelegator.a(11794, this.getGUID(), this.getGUID());
        frj2.RV = 4;
        frj2.bu = -1;
        frj2.bkg = ixa2.bLf();
        this.b(frj2);
    }

    private void h(ixa ixa2) {
        frj frj2 = (frj)this.MessageDelegator.a(11794, this.getGUID(), this.getGUID());
        frj2.Mb = SFGUID.RESERVED_GUID;
        frj2.RV = 3;
        frj2.bu = -1;
        frj2.bkg = ixa2.bLf();
        frj2.jW = ixa2.eo();
        frj2.jZ = ixa2.ey();
        frj2.ResourceType = ixa2.br();
        frj2.bkh = ixa2.bLg();
        this.b(frj2);
    }

    private boolean a(gbu gbu2) {
        return true;
    }

    private boolean a(hls hls2) {
        return true;
    }

    private boolean a(eyw eyw2) {
        return true;
    }

    private boolean b(bru bru2) {
        switch (bru2.RV) {
            case 1: {
                if (bru2.bkd < 0 || bru2.bkd >= 10 || bru2.bke == null || bru2.bke.length() > 100) break;
                return true;
            }
            case 2: {
                if (bru2.bkf < 0 || bru2.ResourceName == null || bru2.ResourceName.length() > 100 || !hsj.bvJ().contains(bru2.ResourceName)) break;
                return true;
            }
            case 3: {
                if (bru2.bkg == null || !bru2.bkg.isValid() || bru2.Mb == null || bru2.Mb.getNodeID() != bru2.cC().getNodeID() || bru2.bkh < 0) break;
                return true;
            }
            case 5: {
                if (bru2.bkg == null || !bru2.bkg.isValid() || bru2.bkh < 0) break;
                return true;
            }
            case 4: {
                if (bru2.bkg == null || !bru2.bkg.isValid()) break;
                return true;
            }
        }
        dkh.c(5, "SFInteractionLogicOwnedVendorServer", "sanityCheckMessage(): Invalid SFInteractionOwnedVendorUpdateRequestMessage from " + bru2.cC());
        return false;
    }

    private boolean a(epd epd2) {
        boolean bl2 = true;
        bl2 = bl2 && epd2.fuG != null;
        bl2 = bl2 && epd2.fuH != null;
        bl2 = bl2 && epd2.ResourceTypes != null;
        bl2 = bl2 && epd2.aMt != null;
        bl2 = bl2 && epd2.fuG.length == epd2.fuH.length;
        bl2 = bl2 && epd2.fuG.length == epd2.aMt.length;
        bl2 = bl2 && epd2.fuG.length == epd2.ResourceTypes.length;
        boolean bl3 = bl2 = bl2 && epd2.fuG.length <= 200;
        if (!bl2) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "sanityCheckMessage(): Invalid SFInteractionOwnedVendorBuyRequestMessage from " + epd2.cC());
            return false;
        }
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11796: {
                if (!this.a((gbu)sFMessageBase)) break;
                this.a((fda)sFMessageBase);
                break;
            }
            case 11798: {
                if (!this.a((hls)sFMessageBase)) break;
                this.a((fda)sFMessageBase);
                break;
            }
            case 11792: {
                if (!this.b((bru)sFMessageBase)) break;
                this.a((fda)sFMessageBase);
                break;
            }
            case 11799: {
                if (!this.a((epd)sFMessageBase)) break;
                this.a((fda)sFMessageBase);
                break;
            }
            case 11801: {
                if (!this.a((eyw)sFMessageBase)) break;
                this.a((fda)sFMessageBase);
                break;
            }
            case 11803: {
                this.a((fda)sFMessageBase);
                break;
            }
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 7951: {
                this.b((dxj)sFMessageBase);
                break;
            }
            case 7958: {
                this.a((gu)sFMessageBase);
                break;
            }
            case 5634: {
                this.b((kjg)sFMessageBase);
                break;
            }
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 20229: {
                this.a((iqi)sFMessageBase);
                break;
            }
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            case 26632: {
                this.a((guq)sFMessageBase);
                break;
            }
            case 8001: {
                this.a((hpl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hpl hpl2) {
        if ((hpl2.iuB & 8) == 0) {
            return;
        }
        if (this.huB == null) {
            return;
        }
        inn inn2 = (inn)this.fZT;
        LinkedList linkedList = kvs.cgD();
        inn2.n(linkedList);
        for (ixa[] ixaArray : linkedList) {
            if (!this.jjF.contains(ixaArray.ano)) continue;
            this.jjH.add(ixaArray.ano);
            inn2.Dz(ixaArray.ano);
            this.a(ixaArray.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_DISCONNECT_PLAYER_ISBUSY);
        }
        ixa[] ixaArray = this.huB.brd();
        if (ixaArray == null) {
            return;
        }
        for (ixa ixa2 : ixaArray) {
            if (this.e(ixa2.bLf())) continue;
            jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
            jlr2.gP = 0;
            jlr2.M = hpl2.cC().getObjectSpaceGUID();
            jlr2.a(SFMiddlewareLogMessage$LogEventType.Account);
            jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
            jlr2.bD = "Owned Vendor Wipe by " + hpl2.mo.getObjectSpaceGUID();
            jlr2.jKd = "" + ixa2.br() + " " + ixa2.eo();
            this.MessageDelegator.b(jlr2);
            this.huB.d(ixa2.bLf());
            this.g(ixa2);
        }
        this.huB.zs(0);
    }

    private void a(guq guq2) {
        dij[] dijArray;
        cbz cbz2 = (cbz)this.MessageDelegator.a(26633, this.getGUID(), guq2.sk);
        cbz2.j(guq2.ac());
        cbz2.cV = guq2.cV;
        cbz2.dxa = 4;
        ixa[] ixaArray = null;
        if (this.huB != null) {
            ixaArray = this.huB.brd();
        }
        if (ixaArray == null) {
            dijArray = new dij[]{};
        } else {
            dijArray = new dij[ixaArray.length];
            for (int i2 = 0; i2 < ixaArray.length; ++i2) {
                dijArray[i2] = new dij();
                dijArray[i2].jW = ixaArray[i2].eo();
                dijArray[i2].ResourceType = ixaArray[i2].br();
            }
        }
        cbz2.j(guq2.ac());
        cbz2.dwZ = dijArray;
        this.MessageDelegator.d(cbz2);
    }

    private void a(aw aw2) {
        int n2 = aw2.ac();
        if (n2 == -1) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleFunctionCompletionResultMessage(): Tag isn't set - likely item restore");
            return;
        }
        if (this.jjA.containsKey(n2)) {
            this.e(aw2);
        } else if (this.jjz.containsKey(n2)) {
            this.d(aw2);
        } else if (this.jjB.containsKey(n2)) {
            this.c(aw2);
        } else {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleFunctionCompletionResultMessage(): Couldn't find state for tag " + n2);
            assert (false);
        }
    }

    @Override
    public void b(cis cis2) {
        super.b(cis2);
        mak mak2 = (mak)this.MessageDelegator.a(11803, cis2.dGk, this.getGUID());
        mak2.ano = cis2.ano;
        this.MessageDelegator.w(mak2);
    }

    @Override
    public void a(cis cis2) {
        super.a(cis2);
        this.DZ(cis2.ano);
    }

    private void DZ(int n2) {
        if (this.jjH.remove(n2)) {
            return;
        }
        if (this.jjF.remove(n2)) {
            this.a(n2, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_OWNER);
        } else if (this.jjG.remove(n2)) {
            this.a(n2, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_PLAYER_PURCHASE);
        } else {
            this.a(n2, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GOODBYE_PLAYER_NOPURCHASE);
        }
    }

    private void a(ijd ijd2, mak mak2) {
        inn inn2 = (inn)this.fZT;
        cis cis2 = inn2.Dy(ijd2.ano);
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "processClientUpdateMessage(): Couldn't find SFInteractingClient for node id " + ijd2.ano);
            return;
        }
        eqp eqp2 = (eqp)this.MessageDelegator.a(11804, this.getGUID(), cis2.dGk);
        eqp2.fwr = ijd2.fwr;
        eqp2.fws = true;
        if (ijd2.fwr) {
            this.MessageDelegator.d(eqp2);
            this.jjF.add(ijd2.ano);
            this.a(ijd2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_OWNER);
            ArrayList arrayList = kvs.cgy();
            inn2.n(arrayList);
            for (cis cis3 : arrayList) {
                if (this.jjF.contains(cis3.ano)) continue;
                this.jjH.add(cis3.ano);
                inn2.Dz(cis3.ano);
                this.a(cis3.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_DISCONNECT_PLAYER_ISBUSY);
            }
        } else if (this.jjF.isEmpty()) {
            this.MessageDelegator.d(eqp2);
            if (this.huB.bra()) {
                this.a(ijd2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_HAVEITEMS);
            } else {
                this.a(ijd2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_NOITEMS);
            }
        } else {
            eqp2.fws = false;
            this.MessageDelegator.d(eqp2);
            this.jjH.add(ijd2.ano);
            inn2.Dz(ijd2.ano);
            this.a(ijd2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_GREET_PLAYER_ISBUSY);
        }
    }

    private void a(ijd ijd2, gbu gbu2) {
        fgu fgu2 = (fgu)this.MessageDelegator.a(11797, this.getGUID(), gbu2.cC());
        fgu2.j(gbu2.ac());
        fgu2.bvf = gbu2.bvf;
        if ((gbu2.bvf & 1) != 0) {
            fgu2.gcg = this.huB.brb();
        }
        if ((gbu2.bvf & 2) != 0) {
            if (!ijd2.fwr) {
                this.a(gbu2, SFOwnedVendorError.NoAccess);
                return;
            }
            fgu2.gci = this.huB.brc();
        }
        if ((gbu2.bvf & 4) != 0) {
            fgu2.gch = this.huB.brd();
        }
        if ((gbu2.bvf & 8) != 0) {
            if (!ijd2.fwr) {
                this.a(gbu2, SFOwnedVendorError.NoAccess);
                return;
            }
            fgu2.gcf = this.huB.bre();
        }
        this.MessageDelegator.w(fgu2);
    }

    private void a(ijd ijd2, hls hls2) {
        if (hls2.ioR) {
            this.dyC.add(hls2.cC());
        } else {
            this.dyC.remove(hls2.cC());
        }
    }

    private void a(fda fda2) {
        if (this.fZT == null) {
            this.MessageDelegator.w(fda2);
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(fda2.cC().getNodeID());
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): Could not find InteractingClient for " + fda2.cC());
            this.a(fda2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        if (cis2.cQe == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): SessionHandlerGUID is null for " + cis2);
            this.a(fda2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        SFGUID sFGUID = bvd.jH(cis2.cQe.getObjectSpaceGUID());
        if (sFGUID == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "collectClientInfoForMessage(): PSOGUID is null for " + cis2);
            this.a(fda2, SFOwnedVendorError.NotEnoughInformation);
            return;
        }
        ijd ijd2 = (ijd)this.jjD.get(sFGUID);
        if (ijd2 == null) {
            ijd2 = new ijd(null);
            ijd2.ano = fda2.cC().getNodeID();
            ijd2.kT = sFGUID;
            this.jjD.put(sFGUID, ijd2);
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), sFGUID);
            ggn2.hkm = false;
            ggn2.aNN = 1;
            this.MessageDelegator.w(ggn2);
        }
        ijd2.fHF.add(fda2);
    }

    private void a(apm apm2) {
        ijd ijd2 = (ijd)this.jjD.get(apm2.cC());
        if (ijd2 != null) {
            if (apm2.aau == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Could not get PhysicalObjectGUID for " + ijd2.kT);
                this.a(ijd2);
            } else {
                if (ijd2.OB != null) {
                    dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Already have PlayerObjectGUID " + ijd2.OB);
                    this.a(ijd2);
                    return;
                }
                ijd2.OB = apm2.aau;
                ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), ijd2.OB);
                ggn2.hkm = false;
                ggn2.aNN = 680;
                this.MessageDelegator.w(ggn2);
            }
        } else {
            SFGUID sFGUID = bvd.jH(apm2.cC().getObjectSpaceGUID());
            if (sFGUID == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Could not create PSOGUID from " + apm2.cC());
                return;
            }
            ijd2 = (ijd)this.jjD.get(sFGUID);
            if (ijd2 == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): Can't find associated ClientInfo for " + apm2);
                assert (false);
                return;
            }
            if (apm2.aNO == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): InventoryGUID not set for " + sFGUID);
                this.a(ijd2);
                return;
            }
            if (apm2.aNR == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoGUIDResponseMessage(): BankGUID not set for " + sFGUID);
                this.a(ijd2);
                return;
            }
            ijd2.aNO = apm2.aNO;
            ijd2.L = apm2.L;
            ijd2.aNR = apm2.aNR;
            jzd jzd2 = (jzd)this.MessageDelegator.a(20228, this.getGUID(), this.fZT.DI());
            jzd2.kT = ijd2.kT;
            this.MessageDelegator.w(jzd2);
        }
    }

    private void a(iqi iqi2) {
        ijd ijd2 = (ijd)this.jjD.get(iqi2.kT);
        if (ijd2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleVendorPermissionResponseMessage(): Can't find associated ClientInfo for " + iqi2);
            assert (false);
            return;
        }
        ijd2.iTJ = true;
        ijd2.fwr = iqi2.fwr;
        this.a(ijd2);
    }

    private void a(ijd ijd2) {
        block8: for (fda fda2 : ijd2.fHF) {
            if (ijd2.iTJ) {
                switch (fda2.caC()) {
                    case 11799: {
                        this.a(ijd2, (epd)fda2);
                        continue block8;
                    }
                    case 11792: {
                        this.a(ijd2, (bru)fda2);
                        continue block8;
                    }
                    case 11798: {
                        this.a(ijd2, (hls)fda2);
                        continue block8;
                    }
                    case 11796: {
                        this.a(ijd2, (gbu)fda2);
                        continue block8;
                    }
                    case 11801: {
                        this.a(ijd2, (eyw)fda2);
                        continue block8;
                    }
                    case 11803: {
                        this.a(ijd2, (mak)fda2);
                        continue block8;
                    }
                }
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "clientInfoCollected(): Unhandled message " + fda2);
                assert (false);
                continue;
            }
            this.a(fda2, SFOwnedVendorError.NotEnoughInformation);
        }
        this.jjD.remove(ijd2.kT);
    }

    private void a(ijd ijd2, eyw eyw2) {
        if (!ijd2.fwr) {
            this.a(eyw2, SFOwnedVendorError.NoAccess);
            return;
        }
        if (this.huB.bre() == 0) {
            this.a(eyw2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        ft ft2 = new ft();
        ft2.jW = this.huB.bre();
        ft2.ResourceType = lft.las;
        ft2.jZ = null;
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.getGUID(), ijd2.aNO.getOSGUID());
        itz2.bu = -1;
        itz2.aYS = 0;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = ijd2.aNO;
        itz2.jhq = false;
        itz2.ctM = new ft[]{ft2};
        this.MessageDelegator.w(itz2);
        bcz bcz2 = (bcz)this.MessageDelegator.a(11802, this.getGUID(), eyw2.cC());
        bcz2.bu = eyw2.bu;
        this.MessageDelegator.w(bcz2);
        this.huB.zs(0);
    }

    private void a(ijd ijd2, epd epd2) {
        Object object;
        int n2;
        if (ijd2.fwr) {
            this.a(epd2, SFOwnedVendorError.NoAccess);
            return;
        }
        long l2 = 0L;
        if (epd2.fuG.length == 0) {
            this.a(epd2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        for (n2 = 0; n2 < epd2.fuG.length; ++n2) {
            gzx gzx2 = epd2.fuG[n2];
            if (gzx2 == null) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (!gzx2.isValid()) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            object = this.huB.c(gzx2);
            if (object == null) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (this.e(gzx2)) {
                this.a(epd2, SFOwnedVendorError.LockFailed);
                return;
            }
            if (((ixa)object).br() != epd2.ResourceTypes[n2]) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((ixa)object).bLg() != epd2.fuH[n2]) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((ixa)object).bLg() == 0) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (((ixa)object).zu()) {
                if (((ixa)object).eo() < epd2.aMt[n2]) {
                    this.a(epd2, SFOwnedVendorError.ItemNotFound);
                    return;
                }
            } else if (epd2.aMt[n2] != 1) {
                this.a(epd2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if ((l2 += (long)epd2.aMt[n2] * (long)epd2.fuH[n2]) < Integer.MAX_VALUE) continue;
            this.a(epd2, SFOwnedVendorError.TooManyItems);
            return;
        }
        n2 = this.bKN();
        for (int i2 = 0; i2 < epd2.fuG.length; ++i2) {
            object = epd2.fuG[i2];
            this.b((gzx)object, n2);
        }
        hvl hvl2 = new hvl(null);
        this.jjB.put(n2, hvl2);
        hvl2.iBT = epd2;
        hvl2.hJg = ijd2;
        hvl2.iBU = l2 / 10L;
        if (l2 % 10L != 0L) {
            ++hvl2.iBU;
        }
        if (epd2.fuF) {
            hvl2.aNO = ijd2.aNR;
            hvl2.iBV = kfd.z(hvl2.iBU);
        } else {
            hvl2.iBV = 0L;
            hvl2.aNO = ijd2.aNO;
        }
        hvl2.iBW = kfd.A(hvl2.iBU);
        object = (kja)this.MessageDelegator.a(7981, this.getGUID(), hvl2.aNO);
        ((kja)object).ResourceType = lft.las;
        ((kja)object).jW = (int)(hvl2.iBU + hvl2.iBV);
        ((kja)object).bu = n2;
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void b(dmz dmz2) {
        Object object;
        int n2 = dmz2.ac();
        hvl hvl2 = (hvl)this.jjB.get(n2);
        if (hvl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): No ItemBuyState found for tag " + n2);
            assert (false);
            return;
        }
        if (!dmz2.ewz) {
            for (int i2 = 0; i2 < hvl2.iBT.fuG.length; ++i2) {
                this.c(hvl2.iBT.fuG[i2], n2);
            }
            this.a(hvl2.iBT, SFOwnedVendorError.NotEnoughGold);
            this.jjB.remove(n2);
            return;
        }
        boolean bl2 = true;
        for (int i3 = 0; i3 < hvl2.iBT.fuG.length; ++i3) {
            object = this.huB.c(hvl2.iBT.fuG[i3]);
            if (object == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + hvl2.iBT.fuG[i3] + " no longer present");
                bl2 = false;
                break;
            }
            if (((ixa)object).zu() && hvl2.iBT.aMt[i3] > ((ixa)object).eo()) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + hvl2.iBT.fuG[i3] + " quantity mismatch");
                bl2 = false;
                break;
            }
            if (((ixa)object).br() == hvl2.iBT.ResourceTypes[i3]) continue;
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Item at " + hvl2.iBT.fuG[i3] + " resourcetype mismatch");
            bl2 = false;
            break;
        }
        if (!bl2) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryResourceRemoveResponseMessage(): Something failed, refunding " + (hvl2.iBU + hvl2.iBV) + " gold to " + hvl2.hJg.kT);
            ft ft2 = new ft();
            ft2.jW = (int)(hvl2.iBU + hvl2.iBV);
            ft2.ResourceType = lft.las;
            ft2.jZ = null;
            object = (itz)this.MessageDelegator.a(9229, this.getGUID(), hvl2.aNO.getOSGUID());
            ((itz)object).bu = -1;
            ((itz)object).aYS = 0;
            ((itz)object).bt = lmr.lnS;
            ((itz)object).SourceObjectGUID = this.GUID;
            ((itz)object).TargetObjectGUID = hvl2.aNO;
            ((itz)object).jhq = true;
            ((itz)object).ctM = new ft[]{ft2};
            this.MessageDelegator.w((SFMessageBase)object);
            for (int i4 = 0; i4 < hvl2.iBT.fuG.length; ++i4) {
                this.c(hvl2.iBT.fuG[i4], n2);
            }
            this.a(hvl2.iBT, SFOwnedVendorError.InternalError);
            this.jjB.remove(n2);
            return;
        }
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.getGUID(), hvl2.hJg.aNO.getOSGUID());
        itz2.bu = n2;
        itz2.aYS = 8;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = hvl2.hJg.aNO;
        itz2.jhq = true;
        itz2.ctM = new ft[hvl2.iBT.fuG.length];
        for (int i5 = 0; i5 < hvl2.iBT.fuG.length; ++i5) {
            ixa ixa2 = this.huB.c(hvl2.iBT.fuG[i5]);
            ft ft3 = new ft();
            ft3.jZ = ixa2.ey();
            ft3.jW = hvl2.iBT.aMt[i5];
            ft3.ResourceType = ixa2.br();
            itz2.ctM[i5] = ft3;
        }
        this.MessageDelegator.w(itz2);
    }

    private void c(aw aw2) {
        int n2 = aw2.ac();
        hvl hvl2 = (hvl)this.jjB.get(n2);
        if (hvl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "itemBuyHandleFunctionCompletionResultMessage(): No ItemBuyState found for tag " + n2);
            assert (false);
            return;
        }
        if (!aw2.bs) {
            ft ft2 = new ft();
            ft2.jW = (int)(hvl2.iBU + hvl2.iBV);
            ft2.ResourceType = lft.las;
            ft2.jZ = null;
            itz itz2 = (itz)this.MessageDelegator.a(9229, this.getGUID(), hvl2.aNO.getOSGUID());
            itz2.bu = n2;
            itz2.aYS = 0;
            itz2.bt = lmr.lnS;
            itz2.SourceObjectGUID = this.GUID;
            itz2.TargetObjectGUID = hvl2.aNO;
            itz2.jhq = true;
            itz2.ctM = new ft[]{ft2};
            this.MessageDelegator.w(itz2);
            for (int i2 = 0; i2 < hvl2.iBT.fuG.length; ++i2) {
                this.c(hvl2.iBT.fuG[i2], n2);
            }
            this.a(hvl2.iBT, SFOwnedVendorError.InternalError);
            this.jjB.remove(n2);
            return;
        }
        for (int i3 = 0; i3 < hvl2.iBT.fuG.length; ++i3) {
            gzx gzx2 = hvl2.iBT.fuG[i3];
            ixa ixa2 = this.huB.c(gzx2);
            if (ixa2 == null) {
                dkh.c(5, "SFInteractionLogicOwnedVendorServer", "itemBuyHandleFunctionCompletionResultMessage(): Item at " + gzx2 + " no longer exists");
                continue;
            }
            if (ixa2.zu() && ixa2.eo() > hvl2.iBT.aMt[i3]) {
                ixa2.aa(ixa2.eo() - hvl2.iBT.aMt[i3]);
                this.f(ixa2);
            } else {
                this.huB.d(gzx2);
                this.g(ixa2);
            }
            this.c(gzx2, n2);
        }
        this.jjG.add(hvl2.hJg.ano);
        this.huB.zt((int)(hvl2.iBU - hvl2.iBW));
        gxs gxs2 = (gxs)this.MessageDelegator.a(11800, this.getGUID(), hvl2.iBT.cC());
        gxs2.bu = hvl2.iBT.bu;
        this.MessageDelegator.w(gxs2);
        this.jjB.remove(n2);
    }

    private void a(ijd ijd2, bru bru2) {
        if (!ijd2.fwr) {
            this.a(bru2, SFOwnedVendorError.NoAccess);
            return;
        }
        if (bru2.Mb != null) {
            bru2.Mb = bvd.d(this.getGUID().getNodeID(), bru2.Mb);
        }
        if (bru2.RV == 1) {
            if (bru2.bkd < 0 || bru2.bkd >= 10) {
                this.a(bru2, SFOwnedVendorError.InvalidCategory);
                return;
            }
            if (this.huB.C(bru2.bkd, bru2.bke)) {
                for (SFGUID sFGUID : this.dyC) {
                    frj frj2 = (frj)this.MessageDelegator.a(11794, this.getGUID(), sFGUID);
                    frj2.a(bru2);
                    frj2.bu = -1;
                    this.MessageDelegator.d(frj2);
                }
            }
            evt evt2 = this.a(bru2);
            this.MessageDelegator.w(evt2);
        } else if (bru2.RV == 2) {
            if (hsj.bvJ().hv(bru2.ResourceName) == null) {
                this.a(bru2, SFOwnedVendorError.InvalidResource);
                return;
            }
            if (this.huB.B(bru2.ResourceName, bru2.bkf)) {
                for (SFGUID sFGUID : this.dyC) {
                    frj frj3 = (frj)this.MessageDelegator.a(11794, this.getGUID(), sFGUID);
                    frj3.a(bru2);
                    frj3.bu = -1;
                    this.MessageDelegator.d(frj3);
                }
            }
        } else if (bru2.RV == 3) {
            this.b(ijd2, bru2);
        } else if (bru2.RV == 4) {
            this.c(ijd2, bru2);
        } else {
            boolean bl2;
            int n2;
            ixa ixa2 = this.huB.c(bru2.bkg);
            if (ixa2 == null) {
                this.a(bru2, SFOwnedVendorError.ItemNotFound);
                return;
            }
            if (this.e(bru2.bkg)) {
                this.a(bru2, SFOwnedVendorError.LockFailed);
            }
            if ((n2 = bru2.bkh) < 0) {
                n2 = 0;
            }
            if (n2 > 100000000) {
                n2 = 100000000;
            }
            boolean bl3 = bl2 = n2 != ixa2.bLg();
            if (bl2) {
                ixa2.En(n2);
            }
            evt evt3 = this.a(bru2);
            if (bl2) {
                for (SFGUID sFGUID : this.dyC) {
                    frj frj4 = (frj)this.MessageDelegator.a(11794, this.getGUID(), sFGUID);
                    frj4.a(bru2);
                    frj4.ResourceType = ixa2.br();
                    frj4.jZ = ixa2.ey();
                    frj4.jW = ixa2.eo();
                    this.MessageDelegator.d(frj4);
                }
            }
            this.MessageDelegator.w(evt3);
        }
    }

    private void b(ijd ijd2, bru bru2) {
        if (this.huB.c(bru2.bkg) != null) {
            this.a(bru2, SFOwnedVendorError.SlotTaken);
            return;
        }
        int n2 = this.bKN();
        if (!this.b(bru2.bkg, n2)) {
            this.a(bru2, SFOwnedVendorError.SlotTaken);
            return;
        }
        kzl kzl2 = new kzl(null);
        kzl2.hJh = bru2;
        kzl2.hJg = ijd2;
        this.jjz.put(n2, kzl2);
        this.Ea(n2);
    }

    private void a(int n2, SFOwnedVendorError sFOwnedVendorError) {
        kzl kzl2 = (kzl)this.jjz.get(n2);
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "failAddition(): No SFItemAdditionState for tag " + n2);
            assert (false);
            return;
        }
        if (kzl2.rZ != null) {
            fnm fnm2 = (fnm)this.MessageDelegator.a(7952, this.getGUID(), kzl2.hJg.aNO);
            fnm2.eJx = new ajo[]{kzl2.rZ};
            fnm2.ie = new SFGUID[]{kzl2.hJh.Mb};
            this.MessageDelegator.w(fnm2);
        }
        this.jjz.remove(n2);
        this.c(kzl2.hJh.bkg, n2);
        this.a(kzl2.hJh, sFOwnedVendorError);
    }

    private void Ea(int n2) {
        kzl kzl2 = (kzl)this.jjz.get(n2);
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n2);
            assert (false);
            return;
        }
        vm vm2 = (vm)this.MessageDelegator.a(7949, this.getGUID(), kzl2.hJg.aNO);
        vm2.ie = new SFGUID[]{kzl2.hJh.Mb};
        vm2.jse = true;
        vm2.bu = n2;
        this.MessageDelegator.w(vm2);
        kei kei2 = (kei)this.MessageDelegator.a(7957, this.getGUID(), kzl2.hJg.aNO);
        kei2.kna = new SFGUID[]{kzl2.hJh.Mb};
        kei2.ia = 2;
        kei2.bu = n2;
        this.MessageDelegator.w(kei2);
    }

    private void Eb(int n2) {
        kzl kzl2 = (kzl)this.jjz.get(n2);
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n2);
            assert (false);
            return;
        }
        assert (kzl2.kQZ);
        assert (kzl2.kQY);
        if (kzl2.rZ == null) {
            this.a(n2, SFOwnedVendorError.LockFailed);
            return;
        }
        cex cex2 = (cex)hsj.bvJ().pi(kzl.a(kzl2));
        if (cex2 == null) {
            this.a(n2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        if (kzl.a(kzl2) == lft.las) {
            this.a(n2, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (hsj.bvJ().isDescendant(kzl.a(kzl2), lft.laj)) {
            this.a(n2, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (lft.Km(kzl.a(kzl2))) {
            this.a(n2, SFOwnedVendorError.InvalidItemType);
            return;
        }
        if (kzl.b(kzl2) > 20000) {
            this.a(n2, SFOwnedVendorError.TooManyItems);
            return;
        }
        if (cex2.zu()) {
            kzl2.kQX = true;
            kzl2.kRa = true;
            this.Ec(n2);
        } else {
            kzl2.kQX = false;
            klv klv2 = (klv)this.MessageDelegator.a(5633, this.getGUID(), kzl2.hJh.Mb);
            klv2.kxj = 4;
            klv2.j(n2);
            this.MessageDelegator.w(klv2);
        }
    }

    private void Ec(int n2) {
        kzl kzl2 = (kzl)this.jjz.get(n2);
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n2);
            assert (false);
            return;
        }
        assert (kzl2.kRa);
        acy acy2 = (acy)this.MessageDelegator.a(7940, this.getGUID(), kzl2.hJg.aNO);
        acy2.Mb = kzl2.hJh.Mb;
        acy2.ahZ = kzl2.rZ;
        acy2.aia = !kzl2.kQX;
        acy2.bu = n2;
        this.MessageDelegator.w(acy2);
    }

    private void Ed(int n2) {
        SFMessageBase sFMessageBase;
        kzl kzl2 = (kzl)this.jjz.get(n2);
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep2(): No SFItemAdditionState for tag " + n2);
            assert (false);
            return;
        }
        assert (kzl2.kRa);
        if (!kzl2.kRb) {
            this.a(n2, SFOwnedVendorError.ItemRemovalFailed);
            return;
        }
        ixa ixa2 = new ixa(kzl.a(kzl2), kzl.c(kzl2), kzl.b(kzl2), kzl2.hJh.bkg, kzl2.hJh.bkh);
        if (!this.huB.e(ixa2)) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "doAdditionStep4(): addItem failed");
            assert (false);
            this.a(kzl2.hJg, ixa2);
            this.a(n2, SFOwnedVendorError.InternalError);
            return;
        }
        if (kzl2.rZ != null) {
            sFMessageBase = (fnm)this.MessageDelegator.a(7952, this.getGUID(), kzl2.hJg.aNO);
            ((fnm)sFMessageBase).eJx = new ajo[]{kzl2.rZ};
            ((fnm)sFMessageBase).ie = new SFGUID[]{kzl2.hJh.Mb};
            this.MessageDelegator.w(sFMessageBase);
        }
        this.h(ixa2);
        sFMessageBase = this.a(kzl2.hJh);
        this.MessageDelegator.w(sFMessageBase);
        this.jjz.remove(n2);
        this.c(kzl2.hJh.bkg, n2);
    }

    private void b(dxj dxj2) {
        kzl kzl2 = (kzl)this.jjz.get(dxj2.ac());
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryItemLockResponseMessage(" + dxj2 + "): No SFItemAdditionState for tag " + dxj2.ac());
            return;
        }
        if (dxj2.eJx != null && dxj2.eJx.length == 1) {
            kzl2.rZ = dxj2.eJx[0];
        }
        kzl2.kQY = true;
        if (kzl2.kQY && kzl2.kQZ) {
            this.Eb(dxj2.ac());
        }
    }

    private void a(gu gu2) {
        kzl kzl2 = (kzl)this.jjz.get(gu2.ac());
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryItemLockResponseMessage(" + gu2 + "): No SFItemAdditionState for tag " + gu2.ac());
            return;
        }
        if (gu2.lv != null && gu2.lv.length == 1 && gu2.lv[0] != null) {
            kzl.a(kzl2, gu2.lv[0].ResourceType);
            kzl.b(kzl2, gu2.lv[0].jW);
        } else {
            this.a(gu2.ac(), SFOwnedVendorError.ItemNotFound);
        }
        kzl2.kQZ = true;
        if (kzl2.kQY && kzl2.kQZ) {
            this.Eb(gu2.ac());
        }
    }

    private void b(kjg kjg2) {
        kzl kzl2 = (kzl)this.jjz.get(kjg2.ac());
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleObjectInfoAttributeResponseMessage(" + kjg2 + "): No SFItemAdditionState for tag " + kjg2.ac());
            return;
        }
        kzl.a(kzl2, kjg2.jZ);
        kzl2.kRa = true;
        this.Ec(kjg2.ac());
    }

    private void a(kvq kvq2) {
        kzl kzl2 = (kzl)this.jjz.get(kvq2.ac());
        if (kzl2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryOperationReceiptMessage(" + kvq2 + "): No SFItemAdditionState for tag " + kvq2.ac());
            return;
        }
        if (kvq2.FO != 2) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "handleInventoryOperationReceiptMessage(): Operation isn't REMOVE_ITEM");
            return;
        }
        kzl2.kRb = kvq2.fm;
        this.Ed(kvq2.ac());
    }

    private void d(aw aw2) {
        assert (false);
    }

    private void c(ijd ijd2, bru bru2) {
        if (this.huB.c(bru2.bkg) == null) {
            this.a(bru2, SFOwnedVendorError.ItemNotFound);
            return;
        }
        int n2 = this.bKN();
        if (!this.b(bru2.bkg, n2)) {
            this.a(bru2, SFOwnedVendorError.SlotTaken);
            return;
        }
        gut gut2 = new gut(null);
        gut2.hJh = bru2;
        gut2.hJg = ijd2;
        this.jjA.put(n2, gut2);
        gut2.cNP = this.huB.c(gut2.hJh.bkg);
        this.huB.d(gut2.hJh.bkg);
        ft ft2 = new ft();
        ft2.jZ = gut2.cNP.ey();
        ft2.jW = gut2.cNP.eo();
        ft2.ResourceType = gut2.cNP.br();
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.getGUID(), gut2.hJg.aNO.getOSGUID());
        itz2.bu = n2;
        itz2.aYS = 8;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = gut2.hJg.aNO;
        itz2.jhq = true;
        itz2.ctM = new ft[]{ft2};
        this.MessageDelegator.w(itz2);
    }

    private void e(aw aw2) {
        int n2 = aw2.ac();
        gut gut2 = (gut)this.jjA.get(n2);
        if (gut2 == null) {
            dkh.c(5, "SFInteractionLogicOwnedVendorServer", "itemDeletionHandleFunctionCompletionResultMessage(): No SFItemDeletionState for tag " + n2);
            assert (false);
            return;
        }
        if (!aw2.bs) {
            this.huB.e(gut2.cNP);
            this.jjA.remove(n2);
            this.c(gut2.hJh.bkg, n2);
            this.a(gut2.hJh, SFOwnedVendorError.ItemCreationFailed);
            return;
        }
        this.g(gut2.cNP);
        evt evt2 = this.a(gut2.hJh);
        this.MessageDelegator.w(evt2);
        this.jjA.remove(n2);
        this.c(gut2.hJh.bkg, n2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.jjI) {
            return;
        }
        this.jjI = sFGameTime.TotalTime + izc.g(120.0, 600.0, Math.random());
        if (!this.huB.bra()) {
            return;
        }
        if (this.Position == null) {
            return;
        }
        fcb fcb2 = (fcb)this.MessageDelegator.a(2347, this.getGUID(), bvd.cWb);
        fcb2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_OWNED_VENDOR_SPAM_GOODS);
        fcb2.eiH = this.Position;
        fcb2.SphereRadius = 10.0f;
        this.MessageDelegator.d(fcb2);
    }
}

