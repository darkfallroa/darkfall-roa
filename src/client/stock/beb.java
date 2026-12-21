// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class beb
extends SFAITactic {
    public beb(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 25.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.ifq.dcg();
        this.ikg.cvf();
        this.ikg.cvl();
        if (!this.ikg.aab(this.ikg.ifq.dbz(), 160.0f)) {
            return false;
        }
        return this.dez();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
        this.ikg.ifq.aaa(this.ikg.aec(160.0f), 100.0f, 50.0f, 25.0f, 0.0f);
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.RANDOM);
        this.ikg.stop();
    }

    @Override
    public String ddw() {
        return "FLY RANDOM";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

