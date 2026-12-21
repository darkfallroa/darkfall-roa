// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.util.SFGUID;

public class czr
extends lfn {
    private aax aDd = null;
    private iup[] eiN = null;

    public czr() {
        this.kXG = SFConstraintConstants.ConstraintTypes.CRAFTING_INGREDIENT_CONSTRAINT;
    }

    public iup[] amG() {
        return this.eiN;
    }

    public int[] c(aax aax2) {
        if (aax2 == null) {
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)"getAvailableIngredientQuantities() Recipe is null.");
            return null;
        }
        hou[] houArray = euj.n((kor)this.ezX, (aax)aax2);
        if (houArray == null) {
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)"getAvailableIngredientQuantities() Ingredients array is null.");
            return null;
        }
        kna kna2 = this.ezX.aty().bWI().eR().rK();
        if (kna2 == null) {
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)("getAvailableIngredientQuantities() Inventory is null for skillowner " + this.ezX.aty().bWI().getGUID()));
            return null;
        }
        int[] nArray = new int[houArray.length];
        int n = houArray.length;
        for (int i = 0; i < n; ++i) {
            nArray[i] = kna2.ccY().u(houArray[i].ResourceType, true);
        }
        return nArray;
    }

    public void reset() {
        super.reset();
        this.aDd = null;
        if (this.eiN != null) {
            int n = this.eiN.length;
            for (int i = 0; i < n; ++i) {
                if (this.eiN[i].bKv() == null) continue;
                this.a(this.eiN[i]);
            }
        }
        this.eiN = null;
    }

    protected boolean o() {
        this.bG = null;
        this.bH = null;
        if (this.aDd == null) {
            assert (this.eiN == null);
            int n = this.ezX.cnW().dBD;
            if (n <= 0) {
                dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)"checkConstraint() CraftingResourceType is not set.");
                return false;
            }
            this.aDd = euj.aN((int)this.ezX.gQ(), (int)n);
            if (this.aDd == null) {
                dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)("checkConstraint() No craftingrecipe found for resource '" + hsj.bvJ().getName(n) + "'"));
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                return false;
            }
            this.eiN = this.amH();
            if (this.eiN == null) {
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INGREDIENT_NOT_FOUND;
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
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)("performIngredientQueries() Inventory is null for skillowner " + this.ezX.aty().bWI().getGUID()));
            return null;
        }
        fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
        if (fec2 == null) {
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)"performIngredientQueries() QueryManager is null.");
            return null;
        }
        boolean bl = this.ezX.cdE();
        iup[] iupArray = DfCraftingWallet.query(fec2, DfRoa64CraftingBatch.ingredients(this.aDd.Ingredients, this.ckV()), SFInventoryConstants.ItemStateTypes.ITEM_DETACHED, bl, this.ckV());
        if (iupArray != null) {
            boolean bl2 = false;
            int n = iupArray.length;
            for (int i = 0; i < n; ++i) {
                if (iupArray[i] != null) continue;
                bl2 = true;
            }
            if (!bl2) {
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
        int n = iup2.apb().length;
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = iup2.apb()[i].GUID;
            ajo ajo2 = iup2.bKv()[i];
            if (har2.a(sFGUID, ajo2)) continue;
            dkh.c((int)5, (String)"SFCraftingIngredientConstraint", (String)("releaseItemLocks() Failed to release lock " + ajo2 + " on item " + sFGUID));
        }
    }
}

