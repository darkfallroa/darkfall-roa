// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;

public class jvb
extends enx {
    private cuf gPE = null;
    private hty iqj = null;
    private int jRL = 0;
    private boolean jRM = false;
    private List jRN = kvs.cgD();

    public jvb() {
        super(true);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void a(dfp dfp2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(this.br());
        assert (sFInventoryConstants$InventoryType != null);
        le le2 = new le();
        le2.d(sFInventoryConstants$InventoryType);
        le2.setGUID(this.MessageDelegator.DT());
        this.iqj = new hty();
        this.iqj.setGUID(this.MessageDelegator.DT());
        this.iqj.setObjectType(115);
        this.iqj.S(lft.lcT);
        this.iqj.eR().setGUID(this.MessageDelegator.DT());
        this.iqj.eR().a(le2);
        if (dfp2 != null) {
            gjv gjv2 = new gjv(this.MessageDelegator);
            gjv2.a(dfp2.ah, this.iqj);
        }
        this.MessageDelegator.a(this.iqj);
    }

    protected void b(dfp dfp2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(this.br());
        assert (sFInventoryConstants$InventoryType != null);
        le le2 = new le();
        le2.d(sFInventoryConstants$InventoryType);
        le2.setGUID(this.MessageDelegator.DT());
        this.iqj = new hty();
        this.iqj.setGUID(this.MessageDelegator.DT());
        this.iqj.setObjectType(115);
        this.iqj.S(lft.lcT);
        this.iqj.eR().setGUID(this.MessageDelegator.DT());
        this.iqj.eR().a(le2);
        if (dfp2 != null) {
            gjv gjv2 = new gjv(this.MessageDelegator);
            gjv2.a(dfp2.ah, this.iqj);
        }
        this.MessageDelegator.a(this.iqj);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.iqj != null) {
            this.iqj.bxj();
            this.MessageDelegator.bv(this.iqj.getGUID());
            this.iqj = null;
        }
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void bUZ() {
        this.gPE = null;
    }

    public void jo() {
        this.q();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gPE != null && this.gPE.a(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.caC()) {
            case 25860: {
                this.a((lkm)sFMessageBase);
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
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            case 7190: {
                this.a((esm)sFMessageBase);
                break;
            }
            case 7192: {
                this.a((inv)sFMessageBase);
                break;
            }
            case 7194: {
                this.b((kzv)sFMessageBase);
                break;
            }
            case 7196: {
                this.a((bkr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void save() {
        if (this.jRM) {
            dkh.c(4, "SFLocalStorageObjectServer", "save(): Already saving");
            return;
        }
        if (this.iqj == null) {
            this.a((dfp)null);
        }
        this.jRM = true;
        gpq gpq2 = (gpq)this.MessageDelegator.a(7193, this.getGUID(), this.getGUID());
        gpq2.hxu = true;
        this.receiveMessage(gpq2);
    }

    private void b(kzv kzv2) {
        assert (this.jRM);
        this.jRM = false;
    }

    private void a(guq guq2) {
        dij[] dijArray;
        cbz cbz2 = (cbz)this.MessageDelegator.a(26633, this.getGUID(), guq2.sk);
        cbz2.j(guq2.ac());
        cbz2.cV = guq2.cV;
        cbz2.dxa = 3;
        gkw[] gkwArray = null;
        if (this.iqj != null) {
            gkwArray = this.iqj.eR().rK().ccW().apb();
        }
        if (gkwArray == null) {
            dijArray = new dij[]{};
        } else {
            dijArray = new dij[gkwArray.length];
            for (int i2 = 0; i2 < gkwArray.length; ++i2) {
                dijArray[i2] = new dij();
                dijArray[i2].jW = gkwArray[i2].jW;
                dijArray[i2].ResourceType = gkwArray[i2].ResourceType;
            }
        }
        cbz2.j(guq2.ac());
        cbz2.dwZ = dijArray;
        this.MessageDelegator.d(cbz2);
    }

    private void a(hpl hpl2) {
        if ((hpl2.iuB & 4) != 0 && this.iqj != null) {
            gxu gxu2 = (gxu)this.iqj.eR().rK();
            gkw[] gkwArray = gxu2.ccW().apb();
            if (gkwArray != null) {
                for (gkw gkw2 : gkwArray) {
                    if (lft.Km(gkw2.ResourceType)) continue;
                    jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
                    jlr2.gP = 0;
                    jlr2.M = hpl2.cC().getObjectSpaceGUID();
                    jlr2.a(SFMiddlewareLogMessage$LogEventType.Account);
                    jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    jlr2.bD = "Local Bank Wipe by " + hpl2.mo.getObjectSpaceGUID();
                    jlr2.jKd = "" + gkw2.ResourceType + " " + gkw2.jW;
                    this.MessageDelegator.b(jlr2);
                }
            }
            wf wf2 = (wf)this.MessageDelegator.a(7976, this.getGUID(), this.iqj.eR().getGUID());
            wf2.FO = 2;
            this.MessageDelegator.x(wf2);
        }
    }

    public void bVa() {
        if (this.jRL == 0) {
            this.a((dfp)null);
        } else {
            hqt hqt2 = (hqt)this.MessageDelegator.a(7195, this.getGUID(), bvd.cEh);
            hqt2.a(SFPersistenceStorableCategory.LOCAL_STORAGE);
            hqt2.aG = this.jRL;
            hqt2.Sequence = 0;
            this.MessageDelegator.d(hqt2);
        }
    }

    private void a(bkr bkr2) {
        this.a((dfp)bkr2.aH);
    }

    private void a(lkm lkm2) {
        dkh.c(5, "SFLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() This message should not really be handled here. Will just give access to everyone.");
        exh exh2 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
        this.MessageDelegator.a(lkm2, exh2);
        if (this.iqj == null) {
            exh2.aeC = false;
        } else {
            exh2.aeC = true;
            exh2.aNR = this.iqj.getGUID();
            exh2.fGM = this.br();
        }
        this.MessageDelegator.w(exh2);
    }

    public final hty bsI() {
        return this.iqj;
    }

    public final void b(hty hty2) {
        this.iqj = hty2;
    }

    public int bVb() {
        return this.jRL;
    }

    public void FR(int n2) {
        this.jRL = n2;
    }

    private void a(gpq gpq2) {
        if (!this.jRN.isEmpty()) {
            this.jRN.add(gpq2);
            return;
        }
        this.jRN.add(gpq2);
        if (this.jRL == 0) {
            lrr lrr2 = (lrr)this.MessageDelegator.a(7189, this.getGUID(), bvd.cEh);
            lrr2.fzX = this.getGUID();
            lrr2.a(SFPersistenceStorableCategory.LOCAL_STORAGE);
            lrr2.cxD = 1;
            this.MessageDelegator.d(lrr2);
        } else {
            this.bVc();
        }
    }

    private void a(esm esm2) {
        if (this.jRL != 0) {
            dkh.c(5, "SFLocalStorageObjectServer", "handlePersistenceManagerGUIDAllocationResponseMessage: PersistenceIndex already set to " + this.jRL);
            assert (false);
        } else {
            this.jRL = esm2.aCu[0].getObjectSpaceGUID();
        }
        this.bVc();
    }

    private void bVc() {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.a(SFPersistenceStorableCategory.LOCAL_STORAGE);
        ab2.aG = this.jRL;
        ab2.Sequence = 0;
        gjv gjv2 = new gjv(this.MessageDelegator);
        dfp dfp2 = new dfp();
        dfp2.ah = gjv2.c(this.iqj, this.jRL, true);
        ab2.aH = dfp2;
        this.MessageDelegator.d(ab2);
    }

    private void a(inv inv2) {
        for (gpq gpq2 : this.jRN) {
            kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
            kzv2.bu = gpq2.bu;
            kzv2.fm = inv2.fm;
            this.MessageDelegator.d(kzv2);
        }
        this.jRN.clear();
    }
}

