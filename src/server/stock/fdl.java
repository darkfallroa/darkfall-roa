// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class fdl
extends htj {
    public btc fXD = null;
    public htj fXE = null;

    public fdl() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_DYNAMIC);
    }

    @Override
    protected void a(htj htj2) {
        super.a(htj2);
        fdl fdl2 = (fdl)htj2;
        fdl2.fXD = (btc)this.fXD.bxd();
        fdl2.fXE = this.fXE.bxd();
    }
}

