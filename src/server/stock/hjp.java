// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class hjp
extends lqx {
    public hjp(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 40.0;
    }

    @Override
    public boolean execute() {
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
        this.WU.lDe.b(this.lrU, 85.0f, 15.0f, 10.0f, 0.0f);
        this.kg(0.4f);
        return this.cpW();
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void end() {
        this.WU.B(16, 30.0f);
        this.WU.lDe.abH();
    }

    @Override
    public void initialize() {
        this.WU.cug();
        this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        this.cqt();
        this.WU.B(16, 10.0f);
        this.WU.lDe.abI();
        this.WU.stop();
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.SIMILAR);
    }

    @Override
    public String name() {
        return "FLY STOP";
    }

    @Override
    public boolean en() {
        return true;
    }
}

