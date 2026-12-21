// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class axr
extends axn {
    private deh hcs = null;

    public axr() {
        this.hcb = SFConstraintConstants$ConstraintTypes.CRAFTING_REQUIREMENT_CONSTRAINT;
    }

    public boolean aab(deh deh2) {
        if (deh2 == null) {
            nhv.aav(5, "SFCraftingRequirementConstraint", "checkRecipeRequirements() CraftingRecipe is null.");
            return false;
        }
        return this.aac(deh2) && this.aad(deh2);
    }

    @Override
    protected boolean cdn() {
        aiq aiq2;
        this.hcf = null;
        this.hcg = null;
        if (this.hcs == null) {
            int n = this.hce.imd().xep;
            if (n <= 0) {
                nhv.aav(5, "SFCraftingRequirementConstraint", "checkConstraint() CraftingResourceType is not set.");
                return false;
            }
            this.hcs = dhc.aeb(this.hce.aod(), n);
            if (this.hcs == null) {
                nhv.aav(5, "SFCraftingRequirementConstraint", "checkConstraint() No craftingrecipe found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
                return false;
            }
        }
        if (this.hcs.igc() && this.hce.ioi().isy() instanceof cux && ((aiq2 = ((cux)this.hce.ioi().isy()).bes()) == null || !aiq2.agt(this.hcs.getResourceType()))) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_LOCKED;
            this.hcg = new nlg[]{SFResourceConstants.brs(this.hcs.getResourceType())};
            return false;
        }
        if (!this.aac(this.hcs)) {
            return false;
        }
        return this.aad(this.hcs);
    }

    @Override
    public void reset() {
        super.reset();
        this.hcs = null;
    }

    private boolean aac(deh deh2) {
        assert (deh2 != null);
        int n = this.hce.ioi().isy().getResourceType();
        if (!SFGamelogicInfo.sby().adz(n, deh2.iga())) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_NOT_FOUND;
            this.hcg = new nlg[]{SFResourceConstants.bru(deh2.iga())};
            return false;
        }
        return true;
    }

    private boolean aad(deh deh2) {
        assert (deh2 != null);
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return true;
        }
        float f = 0.0f;
        int n = dekArray.length;
        for (int i = 0; i < n; ++i) {
            f = this.hce.ioi().bzw(dekArray[i].SkillType);
            if (!(f < dekArray[i].SkillLevel)) continue;
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INVALID_SKILL_LEVEL;
            this.hcg = new nlg[2];
            this.hcg[0] = new nly(dekArray[i].igg());
            this.hcg[1] = new nlp(dekArray[i].SkillLevel);
            return false;
        }
        return true;
    }
}

