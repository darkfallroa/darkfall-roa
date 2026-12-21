// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;

public class dnl {
    public final int xrx;
    public final dnk[] xry;

    public dnl(int n, dnk[] dnkArray) {
        assert (n > 0);
        assert (dnkArray != null);
        this.xrx = n;
        this.xry = dnkArray;
    }

    public int aaa(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes) {
        if (sFSkillConstants$RelationTypes == null) {
            return -1;
        }
        int n = this.xry.length;
        for (int i = 0; i < n; ++i) {
            if (this.xry[i].xrv != sFSkillConstants$RelationTypes) continue;
            return this.xry[i].xrw;
        }
        return -1;
    }
}

