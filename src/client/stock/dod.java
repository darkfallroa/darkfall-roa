// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class dod
extends dnx {
    public float Radius = 0.0f;
    public boolean nkn = true;

    public dod() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_SPHERE);
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        dod dod2 = (dod)dnx2;
        dod2.Radius = this.Radius;
        dod2.nkn = this.nkn;
    }
}

