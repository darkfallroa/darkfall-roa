// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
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

    @Override
    protected hus mfr() {
        Object object;
        Object object2;
        Object object3;
        assert (this.aomz != null);
        assert (this.aomz != this.amlx.mfz().aofx.okg());
        assert (this.aomz != this.amlx.mfz().aofs.ohn());
        assert (this.aomz != this.amlx.mfz().aofz.aumt);
        SFComponentInventory sFComponentInventory = this.oru();
        SFPoint sFPoint = this instanceof jvf ? this.amlx.annr.anff : jux.aab(this.amlx, this.avyf);
        SFSize sFSize = this.avyf.aau(this.avyg.aorp.axdw.axud.piq());
        if (this.aomz.aoly.adi(3080) != null && this.aomz.aoly.adi(3081) != null) {
            object3 = this.aomz.aoly.adi(3080);
            object2 = this.aomz.aoly.adi(3081);
            object = new SFSize(((afx)object2).aop(), ((afx)object3).aop());
            sFPoint = jux.aab(this.amlx, (SFSize)object);
            sFSize = ((SFSize)object).aau(this.avyg.aorp.axdw.axud.piq());
        }
        if (this instanceof jvr) {
            sFPoint = this.amlx.abn(sFSize);
        }
        if (this.aomz.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER || this.aomz.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
            object3 = new hus(this.amlx, null, sFPoint, sFSize, this.avyg, new kea[0]);
        } else {
            object2 = new hus[1];
            object = sFComponentInventory;
            object2[0] = object3 = new hus(this.amlx, null, sFPoint, sFSize, this.avyg, new hvc(this.aomz.mls()), new kec(this.avyn), new hvd(true), new ked(this.amlx.annr.amoj, new SFSize(2000, 2000)), new hva(this.whc()), new huz(!this.yog() ? null : new qmb(this, (hus[])object2, (SFComponentInventory)object)));
        }
        ((kdw)object3).aaz(sFComponentInventory);
        return object3;
    }

    protected boolean yog() {
        return true;
    }

    @Override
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

    @Override
    protected void lxh() {
        super.lxh();
        if (this.aomz != null) {
            this.ahp(false);
        }
    }

    @Override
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
        this.aomz.mlx().aaa(bl, this.avyh);
        this.aomz.mly().aaa(bl, this.avyi);
        this.aomz.mlz().aaa(bl, this.avyj);
        this.aomz.mmd().aaa(bl, this.avyk);
        this.aomz.mme().aaa(bl, this.avyl);
        this.amlx.oyy().aaa(bl, this.avym);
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

