// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class byi
extends htj {
    public float dpc = 0.0f;
    public boolean dpd = false;

    public byi() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_DISC);
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        byi byi2 = (byi)htj2;
        byi2.dpc = this.dpc;
        byi2.dpd = this.dpd;
    }
}

