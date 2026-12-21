// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class axq
extends axn {
    private deh hcs = null;
    private ddz[] Ingredients = null;
    private cey[] hct = null;
    private cey hcu = null;

    public axq() {
        this.hcb = SFConstraintConstants.ConstraintTypes.CRAFTING_INGREDIENT_CONSTRAINT;
    }

    public cey[] cfa() {
        return this.hct;
    }

    public ddz[] wmu() {
        return this.Ingredients;
    }

    public int[] aaa(deh deh2) {
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)"getAvailableIngredientQuantities() Recipe is null.");
            return null;
        }
        ddz[] ddzArray = dhc.aac(this.hce, deh2);
        if (ddzArray == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)"getAvailableIngredientQuantities() Ingredients array is null.");
            return null;
        }
        cdb cdb2 = this.hce.ioi().isy().hag().fgb();
        if (cdb2 == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("getAvailableIngredientQuantities() Inventory is null for skillowner " + String.valueOf(this.hce.ioi().isy().getGUID())));
            return null;
        }
        int[] nArray = new int[ddzArray.length];
        int n = ddzArray.length;
        for (int i = 0; i < n; ++i) {
            nArray[i] = cdb2.fmk().aai(ddzArray[i].ResourceType, true);
        }
        return nArray;
    }

    public void reset() {
        super.reset();
        this.hcs = null;
        this.Ingredients = null;
        if (this.hct != null) {
            int n = this.hct.length;
            for (int i = 0; i < n; ++i) {
                if (this.hct[i].ftl() == null) continue;
                this.aaa(this.hct[i]);
            }
        }
        this.hct = null;
    }

    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        if (this.hce.ioi().bzl(SFSkillConstants.wdp)) {
            this.hcf = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INVALID_PLAYER;
            return false;
        }
        if (this.hcs == null) {
            assert (this.hct == null);
            int n = this.hce.imd().xep;
            int n2 = this.hce.imd().xeq + 1;
            if (n <= 0) {
                nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)"checkConstraint() CraftingResourceType is not set.");
                return false;
            }
            this.hcs = dhc.aeb(this.hce.aod(), n);
            if (this.hcs == null) {
                nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("checkConstraint() No craftingrecipe found for resource '" + SFGamelogicInfo.sby().dww(n) + "'"));
                this.hcf = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                return false;
            }
            this.Ingredients = this.hce.imd().corj != null ? this.hcs.adz(this.hce.imd().corj) : this.hcs.fdh(this.hce.imd().cory);
            if (this.Ingredients == null) {
                nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("checkConstraint() Recipe for '" + this.hcs.igd() + "' has no ingredients for variant " + this.hce.imd().cory));
                this.hcf = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                this.hcs = null;
                return false;
            }
            this.hct = this.anr(n2);
            if (this.hct == null) {
                this.hcf = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INGREDIENT_NOT_FOUND;
                this.hcs = null;
                this.Ingredients = null;
                return false;
            }
        }
        assert (this.Ingredients.length == this.hct.length);
        return true;
    }

    private cey[] anr(int n) {
        assert (this.hce.ioi().isy() != null);
        assert (this.hcs != null);
        assert (this.Ingredients != null);
        cdb cdb2 = this.hce.ioi().isy().hag().fgb();
        if (cdb2 == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("performIngredientQueries() Inventory is null for skillowner " + String.valueOf(this.hce.ioi().isy().getGUID())));
            return null;
        }
        cea cea2 = cdb2.fmk();
        if (cea2 == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)"performIngredientQueries() QueryManager is null.");
            return null;
        }
        boolean bl = this.hce.ioy();
        cey[] ceyArray = cea2.aaa(this.Ingredients, SFInventoryConstants.ItemStateTypes.ITEM_DETACHED, bl, n);
        if (ceyArray != null) {
            boolean bl2 = false;
            int n2 = ceyArray.length;
            for (int i = 0; i < n2; ++i) {
                if (ceyArray[i] != null) continue;
                bl2 = true;
            }
            if (!bl2) {
                return ceyArray;
            }
        }
        return null;
    }

    private void aaa(cey cey2) {
        assert (cey2 != null);
        assert (cey2.fqw() != null);
        assert (cey2.fqw().length > 0);
        assert (cey2.ftl().length > 0);
        assert (cey2.fqw().length == cey2.ftl().length);
        cdk cdk2 = this.hce.ioi().isy().hag().fgb().fmj();
        int n = cey2.fqw().length;
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = cey2.fqw()[i].GUID;
            if (cey2.ftl().length < i + 1) {
                nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("releaseItemLocks() LockIDs length is too short, attempting to release lock on item " + String.valueOf(sFGUID)));
                break;
            }
            ngg ngg2 = cey2.ftl()[i];
            if (cdk2.aaa(sFGUID, ngg2)) continue;
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)("releaseItemLocks() Failed to release lock " + String.valueOf(ngg2) + " on item " + String.valueOf(sFGUID)));
        }
    }
}

