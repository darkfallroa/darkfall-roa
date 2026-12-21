// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.util.SFGameTime;

public class arg
extends bib {
    private float aYA = 0.0f;
    private oe aYB = null;
    private double aYC = 0.0;

    public void bB(float f) {
        this.aYA = f;
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aYC > 0.0 && this.aYC <= this.MessageDelegator.yx().TotalTime) {
            this.b(this.aYB);
            this.aYB = null;
            this.aYC = 0.0;
        }
    }

    protected void a(kor kor2) {
        super.a(kor2);
        arg arg2 = (arg)kor2;
        arg2.bB(this.aYA);
    }

    protected void Cl() {
        this.aYB = this.loO;
        this.aYC = this.MessageDelegator.yx().TotalTime + (double)this.aYA;
    }

    protected boolean Cm() {
        return true;
    }

    protected void b(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        super.b(skillStates, skillStates2);
    }
}

