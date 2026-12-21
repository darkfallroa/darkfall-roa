// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;
import spenefett.util.SFVector3;

public class dob
extends dnx {
    public SFVector3 StartDirection = null;

    public dob() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_MISSILE);
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        dob dob2 = (dob)dnx2;
        dob2.StartDirection = new SFVector3(this.StartDirection);
    }
}

