// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public abstract class dnx {
    public final SFSkillConstants$TargetInfoTypes xto;
    public int hfj = 0;

    public dnx(SFSkillConstants$TargetInfoTypes sFSkillConstants$TargetInfoTypes) {
        this.xto = sFSkillConstants$TargetInfoTypes;
    }

    public final dnx jbk() {
        dnx dnx2 = null;
        try {
            Class<?> clazz = this.getClass();
            dnx2 = (dnx)clazz.newInstance();
            this.aac(dnx2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return dnx2;
    }

    public boolean jbl() {
        return true;
    }

    public final boolean jbm() {
        return this instanceof dob;
    }

    protected void aac(dnx dnx2) {
        dnx2.hfj = this.hfj;
    }
}

