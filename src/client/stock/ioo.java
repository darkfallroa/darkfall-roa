// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class ioo
extends SFComponentInventory {
    private final ndk arhf = new iop(this);
    private final ndk arhg = new ioq(this);
    private static final int arhh = 6;
    private static final kuw arhi = new kuw(nfb.bqlc);
    private static final long arhj = 3000L;
    kdw arhk;
    private long arhl = 0L;
    int arhm = 8;
    private int arhn = 2;
    SFComponentText arho;
    private lfp arhp;
    SFComponentText arhq;
    private lev arhr;
    private laz arhs;
    private List arht = new ArrayList();
    private List arhu = ner.rzj();
    private SFRuneBookPositions arhv;
    private agh[] arhw;
    private long arhx = 0L;

    public ioo(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, null);
        afx afx2;
        int n;
        kxa kxa2 = new kxa(new kbp("Arial", 11, 800, false), sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        int n2 = 6;
        this.arhv = this.aqzq.aoly.cxp(1472);
        if (this.arhv == null) {
            return;
        }
        this.arhw = this.arhv.aqa();
        n2 = this.arhw.length;
        int n3 = 80;
        int n4 = 15;
        int n5 = 395;
        int n6 = n2 / 2;
        this.arhr = new lev((kbr)sFGuiDarkfall, null, new SFPoint(-1, -1), new SFSize(755, 464), sFGuiDarkfall.axaf);
        this.aal(this.arhr);
        this.arhs = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(735, 0), lbb2);
        this.arhr.pvk().ouf().aaa(this.arhs);
        hry hry2 = hry.cxk(this.aqzq.aoly.aobs.Type);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(55, 17), new SFSize(36, 28), new nkh(new SFSize(60, 44), hry2.fja().btxv, true));
        this.arhs.aal(kvo2);
        this.arhq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(105, 15), new SFSize(225, 28), kxa2, htr2.mls().fjh());
        this.arhs.aal(this.arhq);
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(385, 13), new SFSize(32, 32), new nkh(new SFSize(64, 64), "gui/resources/teleportation_shard_01.dds", true));
        this.arhs.aal(kvo3);
        this.arho = new SFComponentText(sFGuiDarkfall, null, new SFPoint(430, 15), new SFSize(300, 28), kxa2, "Charges: ");
        this.arhs.aal(this.arho);
        int n7 = 0;
        for (n = 0; n < n2; ++n) {
            int n8 = Math.round(n / n6) + 1;
            int n9 = n8 == 1 ? n4 : n5;
            int n10 = n8 == 1 ? n3 * (n + 1) : n3 * (n7++ + 1);
            huj huj2 = this.aaa(new SFPoint(n9, n10), new nkh(new SFSize(64, 64), "gui/resources/teleport_rune_01.dds"));
            this.arhu.add(huj2);
            huj2.cxv(n);
            huj2.azm(this.arhw[n].amo);
            huj2.azl(this.arhw[n].czc);
            huj2.aht(this.arhw[n].czd);
            ivv ivv2 = new ivv((kbr)sFGuiDarkfall, null, huj2, this);
            this.arhs.aal(ivv2);
            this.arht.add(ivv2);
        }
        n = n3 * n6 + 80;
        if (n < this.arhr.ovu()) {
            n = this.arhr.ovu() - 4;
            this.arhs.ddw(this.arhr.ovt() - 5);
        }
        this.arhs.ddx(n);
        this.arhp = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(608, 15), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Add Charge");
        this.arhs.aal(this.arhp);
        if (this.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN) {
            this.arhp.bga(true);
        }
        if ((afx2 = this.aqzq.aoly.adi(1266)) != null) {
            this.arhm = afx2.aop();
        }
        this.bci(true);
    }

    @Override
    public void cne() {
        this.bci(false);
        super.cne();
    }

    public void aaa(huj huj2) {
        if (huj2 == null) {
            axfu.bro("slot is null");
            return;
        }
        if (huj2.mop().equals(SFVector3.ZERO)) {
            return;
        }
        if (this.aqzq == null) {
            axfu.bro("Inventory is null");
            return;
        }
        if (this.aqzq.aoly == null) {
            axfu.bro("Inventory.Item is null");
            return;
        }
        if (!this.aqzq.aoly.mke()) {
            this.bbe("Rune book \"" + this.arhq.pqo() + "\" must be equipped to use.");
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.arhl < 3000L) {
            this.bbe("Please wait before activating another rune.");
            return;
        }
        this.arhl = l;
        this.aqzq.aoly.cxq(9648).aat(huj2.mop());
        this.nbj().mfz().aofz.abj(this.aqzq.aoly);
        this.nbj().mfz().aofz.aau(this.aqzq.aoly);
    }

    @Override
    public boolean cww(int n) {
        if (this.arhr.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 10;
            int n3 = n2 * n;
            this.arhs.ddv(this.arhs.ovo() + n3);
        }
        return super.cww(n);
    }

    void aab(huj huj2) {
        hsc hsc2;
        if (huj2 == null) {
            return;
        }
        if (this.ndc().aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER) {
            return;
        }
        SFVector3 sFVector3 = huj2.mop();
        SFRuneBookPositions sFRuneBookPositions = this.aqzq.aoly.cxp(1472);
        if (sFRuneBookPositions != null) {
            for (int i = 0; i < sFRuneBookPositions.aqa().length; ++i) {
                agh agh2 = sFRuneBookPositions.aqa()[i];
                if (!sFVector3.equals(agh2.czd)) continue;
                this.aqzq.aaa(this.aqzq.aoly, agh2.czd);
                this.bcd(false);
            }
        }
        if ((hsc2 = this.aac(huj2)) == null) {
            return;
        }
        this.nbj().mfz().aaa(hsc2, false);
    }

    private huj aaa(SFPoint sFPoint, nkh nkh2) {
        nkh nkh3 = new nkh(new SFSize(64, 64), "gui/resources/runestone_01.dds");
        return new huj(sFPoint, nkh2, nkh3);
    }

    @Override
    public SFPoint aal(hsc hsc2) {
        return SFPoint.ZERO;
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        return false;
    }

    private hsc aac(huj huj2) {
        SFVector3 sFVector3 = huj2.mop();
        for (hsc hsc2 : nle.aaa(this.aqzq.mmo(), hsc.class)) {
            agh[] aghArray;
            SFRuneBookPositions sFRuneBookPositions = hsc2.cxp(1472);
            for (agh agh2 : aghArray = sFRuneBookPositions.aqa()) {
                if (agh2 == null || sFVector3 != agh2.czd) continue;
                return hsc2;
            }
        }
        return null;
    }

    @Override
    public void bcd(boolean bl) {
        Object object3;
        agh[] aghArray2;
        super.bcd(bl);
        for (agh[] aghArray2 : nle.aaa(this.aqzq.mmo(), hsc.class)) {
            Object object2;
            afx afx2 = aghArray2.adi(1264);
            if (afx2 == null || (object2 = this.aan((hsc)aghArray2)) == null) continue;
            ((SFComponent)object2).bew(false);
            ((SFComponent)object2).aaa(new SFPoint(0, 0), 0.5f);
        }
        SFRuneBookPositions sFRuneBookPositions = this.aqzq.aoly.cxp(1472);
        if (sFRuneBookPositions == null) {
            return;
        }
        aghArray2 = sFRuneBookPositions.aqa();
        int n = 0;
        for (Object object3 : this.arht) {
            ((ivv)object3).nob().azm(aghArray2[n].amo);
            ((ivv)object3).nob().aht(aghArray2[n].czd);
            ((ivv)object3).nnx();
            ++n;
        }
        int n2 = 0;
        object3 = this.aqzq.aoly.adi(1248);
        if (object3 != null) {
            n2 = ((afx)object3).aop();
        }
        this.arho.bdx("Charges: " + n2 + "/" + this.arhm);
        int n3 = this.axfv.axkj.ryl();
        if ((long)n3 < this.arhx + 2L) {
            return;
        }
        this.arhx = n3;
    }

    void nff() {
        if (this.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER || this.aqzq.aolx.aoma == SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN || this.ndf().aoft.omm()) {
            return;
        }
        int n = 0;
        afx afx2 = this.aqzq.aoly.adi(1248);
        if (afx2 != null) {
            n = afx2.aop();
        }
        if (n >= this.arhm) {
            this.bbe("This rune book is already fully charged.");
            return;
        }
        if (++n > this.arhm) {
            this.bbe("This rune book is already fully charged.");
            return;
        }
        int n2 = this.nfg();
        int n3 = n2 / this.arhn;
        if (n3 < 1) {
            this.bbe("You do not have enough portal shards (x2) to add a charge to this rune book.");
            return;
        }
        this.arho.bdx("Charges: " + n + "/" + this.arhm);
        this.aqzq.aab(this.aqzq.aoly, 1);
    }

    private void bbe(String string) {
        this.nde().aaa(string, null, new kuw[]{arhi}, null, arhi, arhi, new ior(this));
    }

    private int nfg() {
        int n = 0;
        htr htr2 = this.ndf().aofz.aumr;
        if (htr2 == null) {
            return 0;
        }
        for (hsc hsc2 : nle.aaa(htr2.mmo(), hsc.class)) {
            if (hsc2.aobs.Type != SFResourceConstants.uun) continue;
            n += hsc2.mjz();
        }
        return n;
    }

    private SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bci(boolean bl) {
        this.arhp.pti().aaa(bl, this.arhf);
        this.aqzq.aoly.mih().aaa(bl, new ios(this));
        this.aqzq.mme().aaa(bl, this.arhg);
    }

    public agh[] nfh() {
        return this.arhw;
    }

    public void aab(agh[] aghArray) {
        this.arhw = aghArray;
    }

    public SFRuneBookPositions nfi() {
        return this.arhv;
    }

    public void aac(String string, SFVector3 sFVector3) {
        this.aqzq.aaa(this.aqzq.aoly, string, sFVector3);
    }
}

