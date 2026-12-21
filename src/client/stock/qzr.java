// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;

public class qzr {
    private qzr() {
    }

    public static boolean acs(cdi cdi2) {
        return cdi2 != null && dhc.eqn(cdi2.getResourceType()) != null;
    }

    public static boolean aaa(cux cux2, cdi cdi2) {
        boolean bl;
        if (cux2 == null || cdi2 == null) {
            nhv.aav(5, "SFCraftingRecipeLearner", "learn() Player or item is null.");
            return false;
        }
        aiq aiq2 = cux2.bes();
        if (aiq2 == null) {
            nhv.aav(5, "SFCraftingRecipeLearner", "learn() Player " + String.valueOf(cux2.getGUID()) + " has no PSO.");
            return false;
        }
        deh deh2 = dhc.eqn(cdi2.getResourceType());
        if (deh2 == null) {
            nhv.aav(5, "SFCraftingRecipeLearner", "learn() Item '" + SFGamelogicInfo.sby().dww(cdi2.getResourceType()) + "' is not an unlock item.");
            return false;
        }
        int n = deh2.getResourceType();
        int n2 = dhc.eqo(n);
        if (n2 <= 0) {
            nhv.aav(5, "SFCraftingRecipeLearner", "learn() Recipe '" + deh2.igd() + "' has no owning skill in the unlock indexes.");
            return false;
        }
        if (!cux2.had().bzh(n2)) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RECIPE_SKILL_MISSING, SFResourceConstants.brs(n), SFSkillConstants.bwp(n2));
            return false;
        }
        int n3 = dhc.eqt(n2);
        int n4 = aiq2.eqk(n3);
        if (!aiq2.agu(n)) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RECIPE_ALREADY_KNOWN, SFResourceConstants.brs(n));
            return false;
        }
        cec cec2 = (cec)cux2.hag().fgb();
        boolean bl2 = bl = cdi2.byd() > 1 ? cec2.abk(cdi2.getGUID(), 1) : cec2.atc(cdi2.getGUID());
        if (!bl) {
            aiq2.agv(n);
            nhv.aav(5, "SFCraftingRecipeLearner", "learn() Could not consume recipe item " + String.valueOf(cdi2.getGUID()) + " for player " + String.valueOf(cux2.getGUID()) + " - unlock rolled back.");
            return false;
        }
        aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RECIPE_LEARNED, SFResourceConstants.brs(n));
        int n5 = aiq2.eqk(n3);
        if (n5 > n4) {
            dhf dhf2;
            dhf dhf3 = cux2.had().bzj(n3);
            int n6 = dhc.bwg(n3);
            dhf dhf4 = dhf2 = n6 > 0 ? cux2.had().bzj(n6) : null;
            if (dhf2 != null && qzq.eqm(n5) > 0.0f) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RECIPE_CEILING_RAISED, SFSkillConstants.bwp(n6), new nls((int)dhf2.iop()));
            } else if (dhf3 != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RECIPE_CEILING_RAISED, SFSkillConstants.bwp(n3), new nls((int)dhf3.iop()));
            }
        }
        return true;
    }
}

