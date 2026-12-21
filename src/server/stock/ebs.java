// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ebs
extends lqx {
    public ebs(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 30.0;
    }

    @Override
    public boolean execute() {
        this.WU.lDe.abL();
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cqu();
        if (!this.WU.l(this.WU.lDe.abF(), 160.0f)) {
            return false;
        }
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        float f2 = 15.0f;
        float f3 = 130.0f;
        if (this.WU.ctC()) {
            f2 = 50.0f;
            f3 = 150.0f;
        }
        this.WU.lDe.b(this.lrU, f3, f2, 25.0f, 0.0f);
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.SIMILAR);
        this.kg(0.3f);
        return this.cpW();
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.cug();
        this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        this.cqt();
        this.WU.stop();
    }

    @Override
    public String name() {
        return "FLY ATTACK";
    }

    @Override
    public boolean en() {
        return true;
    }
}

