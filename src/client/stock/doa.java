// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class doa
extends dnx {
    public boolean xts = false;
    public float Length = 0.0f;

    public doa() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_LINE);
    }

    @Override
    public boolean jbl() {
        return this.xts;
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        doa doa2 = (doa)dnx2;
        doa2.xts = this.xts;
        doa2.Length = this.Length;
    }
}

