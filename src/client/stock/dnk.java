// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.util.SFGamelogicInfo;

public class dnk {
    public final SFSkillConstants$RelationTypes xrv;
    public final int xrw;

    public dnk(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes, int n) {
        this.xrv = sFSkillConstants$RelationTypes;
        this.xrw = n;
        if (this.xrv == null) {
            // empty if block
        }
        if (this.xrw <= 0) {
            // empty if block
        }
    }

    public String toString() {
        return "Relation='" + this.xrv.name() + "' Skill='" + SFGamelogicInfo.sbz().dww(this.xrw) + "'";
    }
}

