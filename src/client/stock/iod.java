// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew$Mode;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iod {
    public final SFEnchantmentConstants$EnchantmentSlotTypes arfx;
    public final SFPoint arfy;
    public final ioe arfz;
    public final float arga;
    public final hry argb;
    private hsc arbx;
    private final SFComponentText argc;
    final /* synthetic */ SFComponentInventoryEnchantingNew argd;

    public iod(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, SFPoint sFPoint) {
        this.argd = sFComponentInventoryEnchantingNew;
        this.arfx = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.arfy = sFPoint;
        SFSize sFSize = sFComponentInventoryEnchantingNew.aaf(this.arfx);
        this.arfz = new ioe(sFComponentInventoryEnchantingNew, sFComponentInventoryEnchantingNew.nde(), null, sFPoint, sFSize, sFComponentInventoryEnchantingNew.aae(this.arfx), sFEnchantmentConstants$EnchantmentSlotTypes);
        sFComponentInventoryEnchantingNew.aal(this.arfz);
        this.argc = new inz(sFComponentInventoryEnchantingNew.nde(), null, new SFPoint(sFPoint.X, sFPoint.Y + sFSize.H / 2 - 7), new SFSize(sFSize.W, 14), sFComponentInventoryEnchantingNew.nde().awwd, nfb.brhx.fjh());
        sFComponentInventoryEnchantingNew.aal(this.argc);
        azp azp2 = SFEnchantmentConstants.aaa(this.arfx);
        this.arga = azp2.hhb;
        this.argb = hry.cxk(azp2.hhc);
    }

    public void bch(boolean bl) {
        this.argc.bew(!bl);
    }

    public void bbd(String string) {
        this.argc.bdx(string);
    }

    public void aus(boolean bl) {
        this.arfz.aus(bl);
    }

    public final SFPoint nez() {
        return new SFRectangle(this.arfy, this.arfz.ovl()).getCenterPoint();
    }

    public final void aav(hsc hsc2) {
        if (nle.aaj(this.arbx, hsc2)) {
            return;
        }
        if (this.arbx != null) {
            this.arbx.mhs();
        }
        this.arbx = hsc2;
    }

    public final hsc nfa() {
        return this.arbx;
    }

    public final void nfb() {
        this.arfz.ous();
        this.argc.ous();
        if (this.arbx != null) {
            this.arbx.mhs();
        }
    }

    public final int nfc() {
        return this.arfz.ovm().Y + this.arfz.ovu();
    }

    public final boolean aaw(hsc hsc2) {
        if (this.arfx == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            if (this.argd.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE) {
                return this.argd.cyz(hsc2.aobs.Type);
            }
            return SFResourceConstants.bri(hsc2.aobs.Type);
        }
        if (this.argd.arbb == null) {
            return false;
        }
        if (this.argd.aas(hsc2) != this.arfx.ordinal()) {
            return false;
        }
        if (this.argd.aac(this.arfx.EnchantmentType)) {
            return false;
        }
        if (!hsc2.aobs.aab(this.argb)) {
            return false;
        }
        if (this.arbx != null) {
            return false;
        }
        hsf hsf2 = this.argd.ndf().aofz.aag(hsa.aoeh);
        if (hsf2 == null) {
            return false;
        }
        return SFEnchantmentConstants.aaa(hsc2.mkj(), this.arfx, hsf2.mkr());
    }

    public String toString() {
        return null;
    }
}

