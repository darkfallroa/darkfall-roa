// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class dix {
    public final ln esz;
    public final cxx esA;
    public buk esB = null;
    public dvo esC = null;

    public dix(ln ln2, cxx cxx2) {
        assert (ln2 != null);
        this.esz = ln2;
        this.esA = cxx2;
    }

    public float aqj() {
        if (SFEnchantmentConstants$EnchantmentSlotTypes.isRareIngredient(this.esz.sa)) {
            return 5.0f;
        }
        efr efr2 = (efr)lft.cf(this.esB.br(), 1088);
        if (efr2 == null) {
            dkh.c(5, "SFEnchantmentSlot", "getQuality() Could not find attribute 'Quality' for resource '" + this.esB.getResourceName() + "'");
            return 0.0f;
        }
        return efr2.OX();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentSlot: SlotType=");
        stringBuilder.append((Object)this.esz.sa);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.esB);
        return stringBuilder.toString();
    }

    public ba eS(float f2) {
        if (this.esC != null) {
            return new ba(true);
        }
        if (this.esB == null) {
            ba ba2 = new ba(false);
            if (this.esz.sa == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
                ba2.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ITEM_NOT_FOUND;
                hbe[] hbeArray = new hbe[1];
                SFEnchantmentConstants$EnchantmentSlotTypes cfr_ignored_0 = this.esz.sa;
                hbeArray[0] = new lns(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.name());
                ba2.bH = hbeArray;
            } else {
                ba2.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_NOT_FOUND;
                ba2.bH = new hbe[]{new lns(this.esz.sa.SlotType.name())};
            }
            return ba2;
        }
        if (this.esz.sb > this.esB.eo()) {
            dkh.c(5, "SFEnchantmentSlot", "validateInventoryItem() RequiredQuantity=" + this.esz.sb);
            dkh.c(5, "SFEnchantmentSlot", "validateInventoryItem() Item.Quantity=" + this.esB.eo());
            ba ba3 = new ba(false);
            ba3.bG = this.esz.sa == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_ITEM_QUANTITY : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_INGREDIENT_QUANTITY;
            ba3.bH = new hbe[]{new lns(this.esB.getDisplayName())};
            return ba3;
        }
        if (this.esz.sa == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && !lft.Jf(this.esB.br())) {
            ba ba4 = new ba(false);
            ba4.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED;
            ba4.bH = new hbe[]{new lns(this.esB.getDisplayName())};
            return ba4;
        }
        if (!hsj.bvJ().isDescendant(this.esB.br(), this.esz.sc)) {
            ba ba5 = new ba(false);
            ba5.bG = this.esz.sa == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_ITEM : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_INGREDIENT;
            ba5.bH = new hbe[]{new lns(this.esB.getDisplayName())};
            return ba5;
        }
        if (hwh.e(this.esz.sa) && !hwh.t(this.esB.br(), f2)) {
            dkh.c(5, "SFEnchantmentSlot", "validateInventoryItem() Resource '" + this.esB.getResourceName() + "' does not contain valid quality.");
            ba ba6 = new ba(false);
            ba6.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_QUALITY_TOO_HIGH;
            ba6.bH = new hbe[]{new lns(this.esB.getDisplayName())};
            return ba6;
        }
        return new ba(true);
    }
}

