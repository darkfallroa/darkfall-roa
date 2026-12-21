// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class ivv
extends kay {
    private kdw asie;
    private static final kuw asif = new kuw(nfb.bqla);
    private static final kuw asig = new kuw(nfb.bqlb);
    private final ndk asih = new ivw(this);
    private final ndk asii = new ivx(this);
    private final ndk asij = new ivy(this);
    private final ndk asik = new ivz(this);
    private final ndk asil = new iwa(this);
    private final huj asim;
    private SFGuiDarkfall amkp;
    private lft asin;
    private SFComponentText asio;
    private SFComponentText asip;
    private lft asiq;
    private igy arkt;
    private lft asir;
    SFComponentText asis;
    private ioo asit;
    private static final neo asiu = new neo(24);

    public ivv(kbr kbr2, String string, huj huj2, ioo ioo2) {
        super(kbr2, string, huj2.aopd, new SFSize(328, 72));
        this.amkp = (SFGuiDarkfall)kbr2;
        this.asim = huj2;
        this.asit = ioo2;
        kvo kvo2 = new kvo(kbr2, null, SFPoint.ZERO, null, new nkh(new SFSize(328, 72), "gui/runebook/rune_slot_border.dds"));
        this.aal(kvo2);
        kvo kvo3 = new kvo(kbr2, null, new SFPoint(0, 5), null, huj2.aopf);
        this.aal(kvo3);
        kvo3.bew(huj2.mop() != null);
        this.asio = new SFComponentText(kbr2, null, new SFPoint(75, 5), new SFSize(300, 18), this.amkp.awwn, "Empty Slot");
        this.aal(this.asio);
        this.asip = new SFComponentText(kbr2, null, new SFPoint(75, 20), new SFSize(250, 30), this.amkp.awwz, "");
        this.aal(this.asip);
        this.asiq = new lft(kbr2, null, new SFPoint(this.ovt() - 20, 20), new SFSize(12, 12), SFControlButton$Mode.Click, ((SFGuiDarkfall)kbr2).awyr, new nki(12, 12, "gui/runebook/edit_button.dds", "gui/runebook/edit_button.dds", true, true));
        this.aal(this.asiq);
        this.asiq.pti().aaa(true, new iwb(this));
        this.asiq.bew(true);
        this.asir = new lft(kbr2, null, new SFPoint(this.ovt() - 30, this.ovu() - 32), new SFSize(32, 32), SFControlButton$Mode.Click, ((SFGuiDarkfall)kbr2).awyr, new nki(32, 32, "gui/runebook/trashbin.dds", "gui/runebook/trashbin.dds", true, true));
        this.aal(this.asir);
        this.asir.pti().aaa(true, new iwc(this));
        this.asir.bew(true);
    }

    public final void nnx() {
        if (this.asim.mop() == null || this.asim.mop().equals(SFVector3.ZERO)) {
            this.asio.bdx("Empty Slot");
            if (this.asip != null) {
                this.asip.ous();
                this.asip = null;
            }
            if (this.asin != null) {
                this.asin.ous();
                this.asin = null;
            }
            if (this.asir != null) {
                this.asir.ous();
                this.asir = null;
            }
            if (this.asis != null) {
                this.asis.ous();
                this.asis = null;
            }
            this.asiq.bew(true);
            this.bdb(false);
        } else {
            boolean bl = this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN;
            this.asio.bdx(this.asim.moo());
            if (this.asip == null) {
                this.asip = new SFComponentText(this.amkp, null, new SFPoint(75, 20), new SFSize(250, 15), this.amkp.awwz, "Activate to teleport to " + this.asim.moo());
                this.aal(this.asip);
            }
            if (this.asin == null && !bl) {
                nki nki2 = new nki(this.asim.aope);
                this.asin = new lft((kbr)this.amkp, null, new SFPoint(0, 5), null, SFControlButton$Mode.Click, this.amkp.awyr, nki2);
                this.aal(this.asin);
            }
            if (this.asir == null && !bl) {
                this.asir = new lft((kbr)this.amkp, null, new SFPoint(this.ovt() - 22, this.ovu() - 32), new SFSize(32, 32), SFControlButton$Mode.Click, this.amkp.awyr, new nki(32, 32, "gui/runebook/trashbin.dds", "gui/runebook/trashbin.dds", true, true));
                this.aal(this.asir);
            }
            if (this.asis == null) {
                this.asis = new SFComponentText(this.amkp, null, new SFPoint(75, 45), new SFSize(250, 20), this.amkp.awwp, this.asim.mop().toString());
                this.aal(this.asis);
            }
            this.asiq.bew(false);
            this.asir.bew(false);
            this.nny();
            this.bdb(true);
        }
    }

    public final void nny() {
        if (this.asim.moo() != null) {
            this.asio.bdx(this.asim.moo());
        }
        if (this.asim.mon() != null) {
            this.asip.bdx(this.asim.mon());
        }
        if (this.asim.mop() != null) {
            this.asis.bdx(this.asim.mop().toString());
        }
        if (this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN) {
            this.asir.bew(true);
            this.asiq.bew(true);
            this.asin.bga(true);
        }
    }

    void nnz() {
        if (this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN) {
            return;
        }
        SFRectangle sFRectangle = this.asip.ovv();
        sFRectangle = this.amkp.ozp().aaa((SFComponent)this, sFRectangle);
        this.arkt = new igy(this.amkp, null, sFRectangle.getLocation(), sFRectangle.getSize(), new nly(this.asip.pqo()), this.asik, this.amkp.awzp);
        this.amkp.aaa("label edit modality", (SFComponent)this.arkt);
        this.bda(true);
        this.arkt.owt();
    }

    private void bda(boolean bl) {
        this.arkt.oux().aaa(bl, this.asil);
        this.asip.bew(bl);
    }

    void nji() {
        this.nof();
        this.nog();
    }

    void noa() {
        this.nof();
        this.bda(false);
        this.arkt = null;
    }

    public huj nob() {
        return this.asim;
    }

    void noc() {
        if (this.asie == null) {
            return;
        }
        kup kup2 = (kup)this.asie.pcu();
        this.asie = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == asif) {
            this.asit.aab(this.asim);
        }
    }

    void nod() {
        if (this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.asit.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN) {
            return;
        }
        this.asie = this.amkp.mfz().mkz().aaa("Are you sure you want to delete this entry?", "This action will remove this entry from the book and is not reversable. Your teleport rune will be lost forver.", new kuw[]{asif, asig}, "Are you Sure", asif, asig, this.asih);
    }

    void noe() {
        this.asit.aaa(this.asim);
    }

    @Override
    public void cne() {
        super.cne();
        this.bdb(false);
    }

    private void bdb(boolean bl) {
        if (this.asin != null) {
            this.asin.pti().aaa(bl, this.asii);
        }
        if (this.asir != null) {
            this.asir.pti().aaa(bl, this.asij);
        }
    }

    private void nof() {
        String string = this.arkt.mzq();
        if (!string.equals(this.asip.pqo())) {
            this.asip.bdx(string);
            this.asim.azl(string);
            agh[] aghArray = this.asit.nfh();
            SFRuneBookPositions sFRuneBookPositions = this.asit.nfi();
            int n = 0;
            for (agh agh2 : aghArray) {
                if (agh2.amo.toLowerCase().equals(this.asim.moo().toLowerCase())) {
                    aghArray[n].czc = string;
                    this.asit.nfi().aaa(aghArray);
                    this.asit.aac(string, aghArray[n].czd);
                }
                ++n;
            }
            sFRuneBookPositions.aaa(aghArray);
        }
    }

    private void nog() {
        this.amkp.aav(this.arkt);
    }
}

