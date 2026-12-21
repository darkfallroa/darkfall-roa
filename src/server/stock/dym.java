// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;

class dym
implements hcz {
    final /* synthetic */ jap eHO;

    dym(jap jap2) {
        this.eHO = jap2;
    }

    @Override
    public final void w() {
        clk clk2 = (clk)jap.d(this.eHO).getSelectedItem();
        if (clk2 == null) {
            return;
        }
        if (jap.d((jap)this.eHO).aJI.J(clk2)) {
            boolean bl2 = jap.d((jap)this.eHO).aJI.K(clk2);
            jap.d(this.eHO).a(clk2, !bl2, true);
        } else {
            eis eis2 = this.eHO.cN().aHN.kNV;
            if (!clk2.agc().a(eis2, this.eHO.fhC, false)) {
                return;
            }
            this.eHO.cN().a(clk2, this.eHO, null, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal());
        }
    }
}

