// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

class ing {
    public final SFEnchantmentConstants$EnchantmentSlotTypes arbs;
    public final SFPoint arbt;
    final kvo arbu;
    public final float arbv;
    public final hry arbw;
    private hsc arbx;
    final /* synthetic */ imz arby;

    public ing(imz imz2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, SFPoint sFPoint) {
        this.arby = imz2;
        this.arbs = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.arbt = sFPoint;
        this.arbu = new kvo(imz2.axfv, null, sFPoint, imz2.aaf(this.arbs), imz2.aae(this.arbs));
        imz2.aal(this.arbu);
        azp azp2 = SFEnchantmentConstants.aaa(this.arbs);
        this.arbv = azp2.hhb;
        this.arbw = hry.cxk(azp2.hhc);
    }

    public final SFPoint ndr() {
        return new SFRectangle(this.arbt, this.arbu.ovl()).getCenterPoint();
    }

    public final void aaq(hsc hsc2) {
        if (nle.aaj(this.arbx, hsc2)) {
            return;
        }
        if (this.arbx != null) {
            this.arbx.mhs();
        }
        this.arbx = hsc2;
    }

    public final hsc nds() {
        return this.arbx;
    }

    public final void ndt() {
        this.arbu.ous();
        if (this.arbx != null) {
            this.arbx.mhs();
        }
    }

    public final int ndu() {
        return this.arbu.ovm().Y + this.arbu.ovu();
    }

    public final boolean aar(hsc hsc2) {
        if (this.arbs == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            return SFResourceConstants.brh(hsc2.aobs.Type);
        }
        if (!hsc2.aobs.aab(this.arbw)) {
            return false;
        }
        if (this.arbx != null) {
            return false;
        }
        hsf hsf2 = this.arby.ndf().aofz.aag(hsa.aoeh);
        if (hsf2 == null) {
            return false;
        }
        return SFEnchantmentConstants.aaa(hsc2.mkj(), this.arbs, hsf2.mkr());
    }

    public String toString() {
        return null;
    }
}

