// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class ccw {
    public final azp ohp;
    public final ccx ohq;
    public cdi ohr = null;
    public cel ohs = null;

    public ccw(azp azp2, ccx ccx2) {
        assert (azp2 != null);
        this.ohp = azp2;
        this.ohq = ccx2;
    }

    public float flz() {
        if (SFEnchantmentConstants$EnchantmentSlotTypes.isRareIngredient(this.ohp.hha)) {
            return 5.0f;
        }
        if (this.ohr == null) {
            return 0.0f;
        }
        afu afu2 = (afu)SFResourceConstants.adv(this.ohr.getResourceType(), 1088);
        if (afu2 == null) {
            nhv.aav(5, "SFEnchantmentSlot", "getQuality() Could not find attribute 'Quality' for resource '" + this.ohr.getResourceName() + "'");
            return 0.0f;
        }
        return afu2.aom();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentSlot: SlotType=");
        stringBuilder.append((Object)this.ohp.hha);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.ohr);
        return stringBuilder.toString();
    }

    public ayz ahg(float f) {
        if (this.ohs != null) {
            return new ayz(true);
        }
        if (this.ohr == null) {
            ayz ayz2 = new ayz(false);
            if (this.ohp.hha == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
                ayz2.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ITEM_NOT_FOUND;
                nlg[] nlgArray = new nlg[1];
                SFEnchantmentConstants$EnchantmentSlotTypes cfr_ignored_0 = this.ohp.hha;
                nlgArray[0] = new nly(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.name());
                ayz2.hcg = nlgArray;
            } else {
                ayz2.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_NOT_FOUND;
                ayz2.hcg = new nlg[]{new nly(this.ohp.hha.SlotType.name())};
            }
            return ayz2;
        }
        if (this.ohp.hhb > this.ohr.byd()) {
            nhv.aav(5, "SFEnchantmentSlot", "validateInventoryItem() RequiredQuantity=" + this.ohp.hhb);
            nhv.aav(5, "SFEnchantmentSlot", "validateInventoryItem() Item.Quantity=" + this.ohr.byd());
            ayz ayz3 = new ayz(false);
            ayz3.hcf = this.ohp.hha == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_ITEM_QUANTITY : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_INGREDIENT_QUANTITY;
            ayz3.hcg = new nlg[]{new nly(this.ohr.getDisplayName())};
            return ayz3;
        }
        if (this.ohp.hha == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && !SFResourceConstants.bri(this.ohr.getResourceType())) {
            ayz ayz4 = new ayz(false);
            ayz4.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED;
            ayz4.hcg = new nlg[]{new nly(this.ohr.getDisplayName())};
            return ayz4;
        }
        if (!SFGamelogicInfo.sby().adz(this.ohr.getResourceType(), this.ohp.hhc)) {
            ayz ayz5 = new ayz(false);
            ayz5.hcf = this.ohp.hha == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_ITEM : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INVALID_INGREDIENT;
            ayz5.hcg = new nlg[]{new nly(this.ohr.getDisplayName())};
            return ayz5;
        }
        if (SFEnchantmentConstants.aab(this.ohp.hha) && !SFEnchantmentConstants.aaf(this.ohr.getResourceType(), f)) {
            nhv.aav(5, "SFEnchantmentSlot", "validateInventoryItem() Resource '" + this.ohr.getResourceName() + "' does not contain valid quality.");
            ayz ayz6 = new ayz(false);
            ayz6.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_QUALITY_TOO_HIGH;
            ayz6.hcg = new nlg[]{new nly(this.ohr.getDisplayName())};
            return ayz6;
        }
        return new ayz(true);
    }
}

