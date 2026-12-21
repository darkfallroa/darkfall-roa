// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;

public class dli {
    public final SFSkillConstants$RelationTypes euJ;
    public final int euK;

    public dli(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes, int n2) {
        this.euJ = sFSkillConstants$RelationTypes;
        this.euK = n2;
        if (this.euJ == null) {
            // empty if block
        }
        if (this.euK <= 0) {
            // empty if block
        }
    }

    public String toString() {
        return "Relation='" + this.euJ.name() + "' Skill='" + hsj.bvK().getName(this.euK) + "'";
    }
}

