// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bfa
extends SFAITactic {
    public bfa(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 20.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (!this.ikg.aab(this.ikg.ifs.ddo(), 40.0f)) {
            return false;
        }
        this.ikg.ifs.agr(this.ikg.cte().aee(30.0f));
        return this.dfr();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
        this.ikg.ifs.aab(this.ikg.aec(40.0f), 30.0f, 20.0f, 8.0f, 0.0f);
        this.ikg.ifs.aaa(SFAIWaterMovementState$PairDirection.RANDOM);
    }

    @Override
    public String ddw() {
        return "SWIM RANDOM";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

