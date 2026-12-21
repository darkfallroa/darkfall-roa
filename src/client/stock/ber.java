// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public class ber
extends SFAITactic {
    SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState irz;
    float isa;
    private int isb;

    public ber(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 20.0;
        this.isa = -1.0f;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.ikg.crv();
        if (this.irz == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING && this.ikg.cut()) {
            if (this.ikg.cte().aaj(this.ikg.getPosition(), 4.0f) > 0) {
                return false;
            }
            this.isb = bfu.dlj().aac(SFResourceConstants.udf, this.ikg.getPosition().createCopy(), this.ikg.getRotation().shs());
            this.ikg.ark(this.isb);
            this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE;
            this.ikg.aag(SFSpecialEffectConstants.yhi, this.ikg.getPosition());
            this.ikg.aac(352, Float.valueOf(this.isa * this.ikg.ctq().ctn()));
            this.ikg.aga(false);
        }
        return this.dfo();
    }

    @Override
    public void abs(double d) {
        if (this.isa < 0.0f) {
            this.isa = this.ikg.ctq().doi() + (float)(d / (8.0 * this.ist));
            if (this.isa > 1.0f) {
                this.isa = 1.0f;
            }
        }
        if (this.irz == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE && d < 3.0) {
            this.czk();
        }
    }

    @Override
    public void czk() {
        if (this.irz == SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE) {
            bfu.dlj().asp(this.isb);
            this.ikg.arm(this.isb);
            this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD;
            this.ikg.aga(true);
            this.ikg.aag(SFSpecialEffectConstants.yhi, this.ikg.getPosition());
        }
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_SELF);
        this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
        this.dfv();
    }

    @Override
    public String ddw() {
        return "PROTECTED IDLE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

