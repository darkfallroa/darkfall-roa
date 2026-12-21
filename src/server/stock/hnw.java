// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class hnw
extends htj {
    public float Radius = 0.0f;
    public boolean dzf = true;

    public hnw() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_WHIRLWIND);
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        hnw hnw2 = (hnw)htj2;
        hnw2.Radius = this.Radius;
        hnw2.dzf = this.dzf;
    }
}

