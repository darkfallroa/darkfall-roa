// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class gvt
extends lfn {
    private aax aDd = null;

    public gvt() {
        this.kXG = SFConstraintConstants$ConstraintTypes.CRAFTING_REQUIREMENT_CONSTRAINT;
    }

    public boolean h(aax aax2) {
        if (aax2 == null) {
            dkh.c(5, "SFCraftingRequirementConstraint", "checkRecipeRequirements() CraftingRecipe is null.");
            return false;
        }
        return this.i(aax2) && this.j(aax2);
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        if (this.aDd == null) {
            int n2 = this.ezX.cnW().dBD;
            if (n2 <= 0) {
                dkh.c(5, "SFCraftingRequirementConstraint", "checkConstraint() CraftingResourceType is not set.");
                return false;
            }
            this.aDd = euj.aN(this.ezX.gQ(), n2);
            if (this.aDd == null) {
                dkh.c(5, "SFCraftingRequirementConstraint", "checkConstraint() No craftingrecipe found for resource '" + hsj.bvJ().getName(n2) + "'");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                return false;
            }
        }
        if (!this.i(this.aDd)) {
            return false;
        }
        return this.j(this.aDd);
    }

    @Override
    public void reset() {
        super.reset();
        this.aDd = null;
    }

    private boolean i(aax aax2) {
        assert (aax2 != null);
        int n2 = this.ezX.aty().bWI().br();
        if (!hsj.bvJ().isDescendant(n2, aax2.ro())) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
            this.bH = new hbe[]{lft.Jo(aax2.ro())};
            return false;
        }
        return true;
    }

    private boolean j(aax aax2) {
        assert (aax2 != null);
        jhw[] jhwArray = aax2.rp();
        if (jhwArray == null) {
            return true;
        }
        float f2 = 0.0f;
        int n2 = jhwArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            f2 = this.ezX.aty().Gx(jhwArray[i2].SkillType);
            if (!(f2 < jhwArray[i2].SkillLevel)) continue;
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INVALID_SKILL_LEVEL;
            this.bH = new hbe[2];
            this.bH[0] = new lns(jhwArray[i2].getSkillName());
            this.bH[1] = new r(jhwArray[i2].SkillLevel);
            return false;
        }
        return true;
    }
}

