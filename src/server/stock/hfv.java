// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;

public class hfv {
    public SFSkillController$ControllerOperationTypes hWJ = null;
    public SFSkillController$ControllerOperationTypes hWK = null;

    public final hfv bpx() {
        hfv hfv2 = null;
        try {
            Class<?> clazz = this.getClass();
            hfv2 = (hfv)clazz.newInstance();
            this.a(hfv2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return hfv2;
    }

    protected void a(hfv hfv2) {
        assert (this.hWJ != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL);
        hfv2.hWJ = this.hWJ;
        hfv2.hWK = this.hWK;
    }
}

