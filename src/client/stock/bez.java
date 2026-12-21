// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class bez
extends SFAITactic {
    public bez(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 25.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.dfw();
        if (!this.ikg.aab(this.ikg.ifs.ddo(), 40.0f)) {
            return false;
        }
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.ikg.ifs.agr(this.ikg.cte().aee(30.0f));
        boolean bl = this.iso > 40.0f ? this.ikg.ifs.aab(this.isr, 20.0f, 1.0f, 10.0f, 0.0f) : this.ikg.ifs.aab(this.isr, 10.0f, 1.5f * SFAIConstants.dkw() * 1.0f, 6.0f, 0.0f);
        if (!bl) {
            return false;
        }
        this.ikg.ifs.aaa(SFAIWaterMovementState$PairDirection.SIMILAR);
        this.aer(5.0f);
        return this.dfr();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ikg.cvj();
        this.ikg.aaa(true, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "SWIM ATTACK";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

