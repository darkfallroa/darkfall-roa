// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;

public class jla {
    public final int SkillType;
    public final dli[] jJF;

    public jla(int n2, dli[] dliArray) {
        assert (n2 > 0);
        assert (dliArray != null);
        this.SkillType = n2;
        this.jJF = dliArray;
    }

    public int a(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes) {
        if (sFSkillConstants$RelationTypes == null) {
            return -1;
        }
        int n2 = this.jJF.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.jJF[i2].euJ != sFSkillConstants$RelationTypes) continue;
            return this.jJF[i2].euK;
        }
        return -1;
    }
}

