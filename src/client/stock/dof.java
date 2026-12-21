// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class dof
extends dnx {
    public float Radius = 0.0f;
    public boolean nkn = true;

    public dof() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_WHIRLWIND);
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        dof dof2 = (dof)dnx2;
        dof2.Radius = this.Radius;
        dof2.nkn = this.nkn;
    }
}

