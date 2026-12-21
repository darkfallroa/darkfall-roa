// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvt
extends lay
implements ndu {
    final kvt bakw;
    private final ixk bakx;
    final SFGuiDarkfall baky;
    private final nkq bakz;
    private final double bala = 1.0;
    private final nie balb = new nie();
    private static final int balc = 2000;
    private static final nen bald = new nen(2000);
    private int bale = 1;
    public kkp balf;
    public htr argr;

    public void aaa(SFComponent sFComponent, int n, int n2) {
        if (sFComponent == null || this.bakx == null) {
            return;
        }
        if (sFComponent.ovj() != this.bakx) {
            this.bakx.aal(sFComponent);
        }
        sFComponent.abk(new SFPoint(n, n2));
        sFComponent.ovx();
    }

    public void aac(SFComponent sFComponent, int n, int n2) {
        if (this.bakx == null) {
            return;
        }
        int n3 = sFComponent == null ? 0 : sFComponent.ovt() + n * 2;
        int n4 = 240 + n3 + 18;
        this.bakx.frq(n4);
        if (sFComponent != null) {
            this.aaa(sFComponent, Math.max(0, this.bakx.ovt() - n4 + n), n2);
        }
    }

    public void aad(SFComponent sFComponent, int n, int n2) {
        if (sFComponent == null || this.bakx == null) {
            return;
        }
        int n3 = this.bakx.yqs();
        lfl lfl2 = n3 > 0 ? this.bakx.frr(n3 - 1) : null;
        int n4 = lfl2 == null ? n : this.bakx.aaa((SFComponent)lfl2, (SFPoint)new SFPoint((int)lfl2.ovt(), (int)0)).X + n;
        this.aaa(sFComponent, n4, n2);
    }

    public SFComponentInventory vdx() {
        SFComponent sFComponent = this.bakx.pqa();
        return sFComponent instanceof SFComponentInventory ? (SFComponentInventory)sFComponent : null;
    }

    public kvt(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, htr htr2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        boolean bl;
        this.baky = sFGuiDarkfall;
        this.argr = htr2;
        this.bakz = new nkq(this.baky.mfz().bcam, false);
        this.bakx = new ixk(this.baky, "", new SFPoint(-10, 0), sFSize, this.baky.axco, false, false);
        this.bakw = this;
        this.bakx.aaa(new kvu(this));
        this.aaa(nfb.bsrw.fjh(), new int[]{SFResourceConstants.ulb, SFResourceConstants.uiz, SFResourceConstants.ugj, SFResourceConstants.uks}, false, false);
        this.aaa(nfb.bsrv.fjh(), new int[]{SFResourceConstants.ulr, SFResourceConstants.umh}, true, false);
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = this.argr.aoma;
        boolean bl2 = bl = sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION;
        if (bl) {
            this.bakx.aaa(new kvv(this));
        }
        this.argr.mml();
        this.bakx.czy(0);
        this.aal(this.bakx);
    }

    private void aaa(String string, int[] nArray, boolean bl, boolean bl2) {
        this.argr.acc(nArray);
        this.bakx.aaa(new kvw(this, string, nArray, bl, bl2));
    }

    private void aaa(String string, htr htr2) {
        this.bakx.aaa(new kvx(this, string, htr2));
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ahp(true);
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = this.argr.aoma;
        if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION) {
            this.baky.aaa(SFTutorialTopics.BANK);
        }
    }

    @Override
    public void cne() {
        this.ahp(false);
        rxh.mxx();
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        if (this.bakx.oxr() != null) {
            return this.bakx.oxr().ddz(n);
        }
        return true;
    }

    @Override
    public void lzw() {
        this.bakx.aak(this.ovl().aau(new SFSize(18, 0)));
        super.lzw();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aac(sFPersistence);
    }

    private boolean aac(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            sFPersistence.persist("BankTabs", this.balb);
        }
        for (SFComponent sFComponent : this.bakx.oxp()) {
            if (!(sFComponent instanceof ndu)) continue;
            SFPersistentStore$Direction sFPersistentStore$Direction = sFPersistence.isReading() ? SFPersistentStore$Direction.INPUT : SFPersistentStore$Direction.OUTPUT;
            ndu ndu2 = (ndu)((Object)sFComponent);
            this.balb.aae(sFPersistentStore$Direction).persist(this.bakx.ppz().mth() + "Tab", ndu2);
        }
        if (sFPersistence.isWriting()) {
            sFPersistence.persist("BankTabs", this.balb);
        }
        return sFPersistence.isReading();
    }

    public void aaa(SFPersistentStore$Direction sFPersistentStore$Direction, SFComponent sFComponent, String string) {
        SFPersistence sFPersistence = this.balb.aae(sFPersistentStore$Direction);
        if (sFComponent instanceof ndu) {
            ndu ndu2 = (ndu)((Object)sFComponent);
            sFPersistence.persist(string, ndu2);
        }
    }

    private void ahp(boolean bl) {
    }
}

