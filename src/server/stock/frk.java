// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState;
import spenefett.util.SFVector3;

public class frk
extends lqx {
    SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState gfj;
    float gPY;
    private int gfn;

    public frk(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 20.0;
        this.gPY = -1.0f;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.WU.csI();
        if (this.gfj == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING && this.WU.ctS()) {
            if (this.WU.ctl().c(this.WU.getPosition(), 4.0f) > 0) {
                return false;
            }
            this.gfn = ie.fF().a(lft.kYq, this.WU.getPosition().createCopy(), this.WU.getRotation().bPd());
            this.WU.Mh(this.gfn);
            this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE;
            this.WU.a(lut.lyO, this.WU.getPosition());
            this.WU.g(352, Float.valueOf(this.gPY * this.WU.cts().bZE()));
            this.WU.pK(false);
        }
        return this.cqm();
    }

    @Override
    public void i(double d2) {
        if (this.gPY < 0.0f) {
            this.gPY = this.WU.cts().bZF() + (float)(d2 / (8.0 * this.lrW));
            if (this.gPY > 1.0f) {
                this.gPY = 1.0f;
            }
        }
        if (this.gfj == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE && d2 < 3.0) {
            this.end();
        }
    }

    @Override
    public void end() {
        if (this.gfj == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE) {
            ie.fF().aj(this.gfn);
            this.WU.Mi(this.gfn);
            this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD;
            this.WU.pK(true);
            this.WU.a(lut.lyO, this.WU.getPosition());
        }
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cug();
        this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_SELF);
        this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
        this.cqt();
    }

    @Override
    public String name() {
        return "PROTECTED IDLE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

