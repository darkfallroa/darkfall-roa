// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class dny
extends dnx {
    public float xll = 0.0f;
    public boolean xtp = false;

    public dny() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_DISC);
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        dny dny2 = (dny)dnx2;
        dny2.xll = this.xll;
        dny2.xtp = this.xtp;
    }
}

