// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public abstract class dmo {
    protected final SFSkillConstants$PerformingObjectTypes xow;
    protected SFActiveSkill hce = null;

    public dmo(SFSkillConstants$PerformingObjectTypes performingObjectTypes) {
        this.xow = performingObjectTypes;
    }

    public final SFSkillConstants$PerformingObjectTypes izg() {
        return this.xow;
    }

    public final SFActiveSkill izh() {
        return this.hce;
    }

    public final void aao(SFActiveSkill sFActiveSkill) {
        this.hce = sFActiveSkill;
    }

    public final dmo izi() {
        dmo dmo2 = null;
        try {
            Class<?> clazz = this.getClass();
            dmo2 = (dmo)clazz.newInstance();
            this.aaa(dmo2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return dmo2;
    }

    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
    }

    public void bgf() {
    }

    public final String izj() {
        return this.xow.name();
    }

    public void izk() {
    }

    public void inh() {
    }

    public String toString() {
        return this.izj();
    }

    protected void aaa(dmo dmo2) {
    }
}

