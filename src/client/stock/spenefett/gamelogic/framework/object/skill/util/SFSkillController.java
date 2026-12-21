// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;

public class SFSkillController {
    public SFSkillController$ControllerOperationTypes xqg = null;
    public SFSkillController$ControllerOperationTypes xqh = null;

    public final SFSkillController izw() {
        SFSkillController sFSkillController = null;
        try {
            Class<?> clazz = this.getClass();
            sFSkillController = (SFSkillController)clazz.newInstance();
            this.aab(sFSkillController);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return sFSkillController;
    }

    public void aab(SFSkillController sFSkillController) {
        assert (this.xqg != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL);
        sFSkillController.xqg = this.xqg;
        sFSkillController.xqh = this.xqh;
    }
}

