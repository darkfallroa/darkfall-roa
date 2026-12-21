// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFVector3;

public class axh
extends gyl {
    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (!this.iGL);
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loO == null);
        SFVector3 sFVector3 = this.HM.bWI().bu().getPosition();
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.loN.TargetObjectGUID);
        bts2.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        bts2.Position = sFVector3;
        this.MessageDelegator.w(bts2);
    }
}

