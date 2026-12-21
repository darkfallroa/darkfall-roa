// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class idw
extends htj {
    public boolean iMb = false;
    public float Length = 0.0f;

    public idw() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_LINE);
    }

    @Override
    public boolean Qk() {
        return this.iMb;
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        idw idw2 = (idw)htj2;
        idw2.iMb = this.iMb;
        idw2.Length = this.Length;
    }
}

