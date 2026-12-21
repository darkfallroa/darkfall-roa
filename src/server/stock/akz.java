// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;
import spenefett.util.SFVector3;

public class akz
extends htj {
    public SFVector3 StartDirection = null;

    public akz() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_MISSILE);
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        akz akz2 = (akz)htj2;
        akz2.StartDirection = new SFVector3(this.StartDirection);
    }
}

