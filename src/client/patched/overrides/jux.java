// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class jux
extends hpd {
    protected final SFSize avyf;
    protected final hvf avyg;
    private final ndk avyh = new juy(this);
    private final ndk avyi = new juz(this);
    private final ndk avyj = new jva(this);
    private final ndk avyk = new jvb(this);
    private final ndk avyl = new jvc(this);
    private final ndk avym = new jvd(this);
    public final ndk avyn = new jve(this);
    protected htr aomz;

    public jux(SFGuiDarkfall sFGuiDarkfall, String string, String string2, SFSize sFSize, hvf hvf2, boolean bl, boolean bl2, boolean bl3, boolean bl4, lml lml2, boolean bl5) {
        super(sFGuiDarkfall, string, string2, 4 | (bl ? 1 : 0) | (bl2 ? 2 : 0) | (bl3 ? 64 : 0) | (bl4 ? 128 : 272) | (bl5 ? 8 : 0), lml2);
        this.avyf = sFSize;
        this.avyg = hvf2;
    }

    public htr ndc() {
        return this.aomz;
    }

    public void aah(htr htr2) {
        if (this.aomz != null) {
            if (this.aomz.mmg()) {
                this.aomz.mmk();
                if (this.mfm()) {
                    this.mfp();
                }
            }
            this.ahp(false);
        }
        this.aomz = htr2;
        if (this.aomz != null) {
            this.ahp(true);
            if (this.aomz.mmg()) {
                this.mfo();
            }
        }
    }

    protected boolean whc() {
        return this.cxe(256);
    }

    protected hus mfr() {
        SFComponentInventory sFComponentInventory;
        afx afx2;
        Object object;
        assert (this.aomz != null);
        assert (this.aomz != this.amlx.mfz().aofx.okg());
        assert (this.aomz != this.amlx.mfz().aofs.ohn());
        assert (this.aomz != this.amlx.mfz().aofz.aumt);
        SFComponentInventory sFComponentInventory2 = this.oru();
        SFPoint sFPoint = this instanceof jvf ? this.amlx.annr.anff : jux.aab(this.amlx, this.avyf);
        SFSize sFSize = this.avyf.aau(this.avyg.aorp.axdw.axud.piq());
        if (this.aomz.aoly.adi(3080) != null && this.aomz.aoly.adi(3081) != null) {
            object = this.aomz.aoly.adi(3080);
            afx2 = this.aomz.aoly.adi(3081);
            sFComponentInventory = new SFSize(afx2.aop(), object.aop());
            sFPoint = jux.aab(this.amlx, (SFSize)sFComponentInventory);
            sFSize = sFComponentInventory.aau(this.avyg.aorp.axdw.axud.piq());
        }
        if (this instanceof jvr) {
            sFPoint = this.amlx.abn(sFSize);
        }
        if (this.aomz.aoma == SFInventoryConstants.InventoryType.INVENTORY_LOOT_MONSTER || this.aomz.aoma == SFInventoryConstants.InventoryType.INVENTORY_LOOT_PLAYER) {
            object = new hus(this.amlx, null, sFPoint, sFSize, this.avyg, new kea[0]);
        } else {
            afx2 = new hus[1];
            sFComponentInventory = sFComponentInventory2;
            afx2[0] = object = new hus(this.amlx, null, sFPoint, sFSize, this.avyg, new kea[]{new hvc(this.aomz.mls()), new kec(this.avyn), new hvd(true), new ked(this.amlx.annr.amoj, new SFSize(2000, 2000)), new hva(this.whc()), new huz((ndk)(!this.yog() ? null : new qmb(this, (hus[])afx2, sFComponentInventory)))});
        }
        object.aaz((SFComponent)sFComponentInventory2);
        return object;
    }

    protected boolean yog() {
        return true;
    }

    protected void bax(boolean bl) {
        if (bl) {
            if (this.aomz != null && !this.aomz.mmg()) {
                this.aomz.mmi();
                return;
            }
        } else if (this.aomz != null && this.aomz.mmg()) {
            this.aomz.mmk();
            return;
        }
        super.bax(bl);
    }

    protected void lxh() {
        super.lxh();
        if (this.aomz != null) {
            this.ahp(false);
        }
    }

    protected void mfh() {
        if (this.aomz != null) {
            this.aomz.mmi();
        }
    }

    protected abstract SFComponentInventory oru();

    protected void orv() {
        this.aah(null);
    }

    protected void orw() {
        if (this.mfm()) {
            nlg nlg2 = this.aomz.mls();
            this.mfl().aah(nlg2);
        }
    }

    private static final SFPoint aab(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        SFRectangle sFRectangle = new SFRectangle(SFPoint.ZERO, sFGuiDarkfall.axln.ovl());
        sFRectangle = sFRectangle.newExpanded(-(sFRectangle.W / 3), -(sFRectangle.H / 3));
        SFPoint sFPoint = sFRectangle.newRandomPoint(sFGuiDarkfall.mfz().aofp);
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }

    private String orx() {
        return null;
    }

    private void ahp(boolean bl) {
        this.aomz.mlx().aaa(bl, (ndm)this.avyh);
        this.aomz.mly().aaa(bl, (ndm)this.avyi);
        this.aomz.mlz().aaa(bl, (ndm)this.avyj);
        this.aomz.mmd().aaa(bl, (ndm)this.avyk);
        this.aomz.mme().aaa(bl, (ndm)this.avyl);
        this.amlx.oyy().aaa(bl, (ndm)this.avym);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jux jux2) {
        return jux2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jux jux2) {
        return jux2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aac(jux jux2) {
        return jux2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aad(jux jux2) {
        return jux2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aae(jux jux2) {
        return jux2.amlx;
    }
}

