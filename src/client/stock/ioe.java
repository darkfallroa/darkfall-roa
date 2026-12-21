// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ioe
extends kvo {
    private final SFEnchantmentConstants$EnchantmentSlotTypes arge;
    private final nkh argf;
    private nkh argg;
    private boolean arfj;
    private boolean yug;
    final /* synthetic */ SFComponentInventoryEnchantingNew argh;

    public ioe(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        this.argh = sFComponentInventoryEnchantingNew;
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, nkh2);
        this.arfj = false;
        this.yug = false;
        this.arge = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.argf = nkh2;
        this.argg = nkh2;
    }

    public void aus(boolean bl) {
        this.yug = bl;
        this.argg = bl ? this.argh.nde().annr.amux : this.argf;
        this.aag(this.argg);
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.yug) {
            this.arfj = true;
        }
    }

    @Override
    public void mgl() {
        super.mgl();
        this.arfj = false;
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.arfj) {
            this.arfj = false;
            this.argh.aah(this.arge);
        }
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.yug) {
            this.aag(this.argh.nde().annr.amuq);
        }
    }

    @Override
    public void muh() {
        super.muh();
        this.aag(this.argg);
    }

    @Override
    public SFCursor mpq() {
        return this.yug ? super.mpq() : this.argh.nde().axkp;
    }
}

