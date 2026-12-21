// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

class fwg {
    public final SFEnchantmentConstants$EnchantmentSlotTypes eHK;
    public final SFPoint anf;
    private final att aEX;
    public final float eHL;
    public final aur eHM;
    private clk eHN;
    final /* synthetic */ bis ewr;

    public fwg(bis bis2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, SFPoint sFPoint) {
        this.ewr = bis2;
        this.eHK = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.anf = sFPoint;
        this.aEX = new att(bis2.fvt, (String)null, sFPoint, bis.a(bis2, this.eHK), bis.b(bis2, this.eHK));
        bis2.c(this.aEX);
        ln ln2 = hwh.d(this.eHK);
        this.eHL = ln2.sb;
        this.eHM = aur.gb(ln2.sc);
    }

    public final SFPoint getCenterPoint() {
        return new SFRectangle(this.anf, this.aEX.getSize()).getCenterPoint();
    }

    public final void g(clk clk2) {
        if (eoq.f(this.eHN, clk2)) {
            return;
        }
        if (this.eHN != null) {
            this.eHN.dispose();
        }
        this.eHN = clk2;
    }

    public final clk awm() {
        return this.eHN;
    }

    public final void dispose() {
        this.aEX.remove();
        if (this.eHN != null) {
            this.eHN.dispose();
        }
    }

    public final int getY2() {
        return this.aEX.aFX().Y + this.aEX.getHeight();
    }

    public final boolean h(clk clk2) {
        if (this.eHK == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            return lft.Jf(clk2.hWb.Type);
        }
        if (!clk2.hWb.c(this.eHM)) {
            return false;
        }
        if (this.eHN != null) {
            return false;
        }
        gft gft2 = this.ewr.cN().aHN.d(bie.ctS);
        if (gft2 == null) {
            return false;
        }
        return hwh.a(clk2.agi(), this.eHK, gft2.getLevel());
    }

    public String toString() {
        return null;
    }

    static /* synthetic */ att b(fwg fwg2) {
        return fwg2.aEX;
    }
}

