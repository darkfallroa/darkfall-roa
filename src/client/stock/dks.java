// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFVector3;

public class dks
extends SFDurationSkillServer {
    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (!this.vwm);
        assert (this.vul.TargetObjectGUID != null);
        assert (this.vum == null);
        SFVector3 sFVector3 = this.rcs.isy().gdz().gav();
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.vul.TargetObjectGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = sFVector3;
        this.MessageDelegator.abd(gxm2);
    }
}

