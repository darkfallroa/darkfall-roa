// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;

public class ln {
    public final SFEnchantmentConstants$EnchantmentSlotTypes sa;
    public final int sb;
    public final int sc;

    public ln(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, int n2, int n3) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        assert (n2 > 0);
        assert (n3 > 0);
        this.sa = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.sb = n2;
        this.sc = n3;
    }

    public String hQ() {
        return hsj.bvJ().getName(this.sc);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentSlotInfo: SlotType=");
        stringBuilder.append((Object)this.sa);
        stringBuilder.append(" RequiredQuantity=");
        stringBuilder.append(this.sb);
        stringBuilder.append(" RequiredResourceType='");
        stringBuilder.append(this.hQ());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

