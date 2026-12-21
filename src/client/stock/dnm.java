// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;

public class dnm
extends SFSkillTimer {
    private boolean xsg = false;
    private boolean xsh = false;

    public boolean inn() {
        return this.xsg;
    }

    public void aru(boolean bl) {
        this.xsg = bl;
    }

    public boolean jap() {
        return this.xsh;
    }

    public void arv(boolean bl) {
        this.xsh = bl;
    }

    @Override
    public void aab(SFSkillTimer sFSkillTimer) {
        super.aab(sFSkillTimer);
        dnm dnm2 = (dnm)sFSkillTimer;
        dnm2.aru(this.xsg);
    }
}

