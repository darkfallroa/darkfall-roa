// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;

public class dnn
extends dnm {
    private int xsi = 0;

    public int jaq() {
        return this.xsi;
    }

    public void cbp(int n) {
        this.xsi = n;
    }

    @Override
    public void aab(SFSkillTimer sFSkillTimer) {
        super.aab(sFSkillTimer);
        dnn dnn2 = (dnn)sFSkillTimer;
        dnn2.cbp(this.xsi);
    }
}

