// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class fjj
extends htj {
    public float Radius = 0.0f;
    public boolean dzf = true;

    public fjj() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_SPHERE);
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        fjj fjj2 = (fjj)htj2;
        fjj2.Radius = this.Radius;
        fjj2.dzf = this.dzf;
    }
}

