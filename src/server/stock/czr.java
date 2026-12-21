// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.util.SFGUID;

public class czr
extends lfn {
    private aax aDd = null;
    private iup[] eiN = null;

    public czr() {
        this.kXG = SFConstraintConstants$ConstraintTypes.CRAFTING_INGREDIENT_CONSTRAINT;
    }

    public iup[] amG() {
        return this.eiN;
    }

    public int[] c(aax aax2) {
        if (aax2 == null) {
            dkh.c(5, "SFCraftingIngredientConstraint", "getAvailableIngredientQuantities() Recipe is null.");
            return null;
        }
        hou[] houArray = euj.n(this.ezX, aax2);
        if (houArray == null) {
            dkh.c(5, "SFCraftingIngredientConstraint", "getAvailableIngredientQuantities() Ingredients array is null.");
            return null;
        }
        kna kna2 = this.ezX.aty().bWI().eR().rK();
        if (kna2 == null) {
            dkh.c(5, "SFCraftingIngredientConstraint", "getAvailableIngredientQuantities() Inventory is null for skillowner " + this.ezX.aty().bWI().getGUID());
            return null;
        }
        int[] nArray = new int[houArray.length];
        int n2 = houArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[i2] = kna2.ccY().u(houArray[i2].ResourceType, true);
        }
        return nArray;
    }

    @Override
    public void reset() {
        super.reset();
        this.aDd = null;
        if (this.eiN != null) {
            int n2 = this.eiN.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.eiN[i2].bKv() == null) continue;
                this.a(this.eiN[i2]);
            }
        }
        this.eiN = null;
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        if (this.aDd == null) {
            assert (this.eiN == null);
            int n2 = this.ezX.cnW().dBD;
            if (n2 <= 0) {
                dkh.c(5, "SFCraftingIngredientConstraint", "checkConstraint() CraftingResourceType is not set.");
                return false;
            }
            this.aDd = euj.aN(this.ezX.gQ(), n2);
            if (this.aDd == null) {
                dkh.c(5, "SFCraftingIngredientConstraint", "checkConstraint() No craftingrecipe found for resource '" + hsj.bvJ().getName(n2) + "'");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                return false;
            }
            this.eiN = this.amH();
            if (this.eiN == null) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INGREDIENT_NOT_FOUND;
                this.aDd = null;
                return false;
            }
        }
        assert (this.aDd.Ingredients.length == this.eiN.length);
        return true;
    }

    private iup[] amH() {
        assert (this.ezX.aty().bWI() != null);
        assert (this.aDd != null);
        assert (this.aDd.Ingredients != null);
        kna kna2 = this.ezX.aty().bWI().eR().rK();
        if (kna2 == null) {
            dkh.c(5, "SFCraftingIngredientConstraint", "performIngredientQueries() Inventory is null for skillowner " + this.ezX.aty().bWI().getGUID());
            return null;
        }
        fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
        if (fec2 == null) {
            dkh.c(5, "SFCraftingIngredientConstraint", "performIngredientQueries() QueryManager is null.");
            return null;
        }
        boolean bl2 = this.ezX.cdE();
        iup[] iupArray = fec2.a(this.aDd.Ingredients, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, bl2);
        if (iupArray != null) {
            boolean bl3 = false;
            int n2 = iupArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (iupArray[i2] != null) continue;
                bl3 = true;
            }
            if (!bl3) {
                return iupArray;
            }
        }
        return null;
    }

    private void a(iup iup2) {
        assert (iup2 != null);
        assert (iup2.apb() != null);
        assert (iup2.apb().length > 0);
        assert (iup2.bKv().length > 0);
        assert (iup2.apb().length == iup2.bKv().length);
        har har2 = this.ezX.aty().bWI().eR().rK().ccX();
        int n2 = iup2.apb().length;
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID = iup2.apb()[i2].GUID;
            ajo ajo2 = iup2.bKv()[i2];
            if (har2.a(sFGUID, ajo2)) continue;
            dkh.c(5, "SFCraftingIngredientConstraint", "releaseItemLocks() Failed to release lock " + ajo2 + " on item " + sFGUID);
        }
    }
}

