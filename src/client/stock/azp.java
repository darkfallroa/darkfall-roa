// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFGamelogicInfo;

public class azp {
    public final SFEnchantmentConstants$EnchantmentSlotTypes hha;
    public final int hhb;
    public final int hhc;

    public azp(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, int n, int n2) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        assert (n > 0);
        assert (n2 > 0);
        this.hha = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.hhb = n;
        this.hhc = n2;
    }

    public String chm() {
        return SFGamelogicInfo.sby().dww(this.hhc);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentSlotInfo: SlotType=");
        stringBuilder.append((Object)this.hha);
        stringBuilder.append(" RequiredQuantity=");
        stringBuilder.append(this.hhb);
        stringBuilder.append(" RequiredResourceType='");
        stringBuilder.append(this.chm());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

