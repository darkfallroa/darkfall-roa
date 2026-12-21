// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bea
extends SFAITactic {
    private SFVector3 irl;
    private final int irm;
    private final int irn;
    private final float iro;
    private final float irp;
    private final double irq;
    private double irr;

    public bea(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 14.0;
        this.isu = true;
        this.irm = SFGamelogicInfo.sbv().arm("Cold Damage");
        this.irn = SFGamelogicInfo.sbv().arm("Impact Damage");
        this.iro = 35.0f;
        this.irp = 30.0f;
        this.irq = 1.0 + 0.3 * SFAIConstants.dkv();
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (!this.ikg.aab(this.ikg.ifq.dbz(), 160.0f)) {
            return false;
        }
        if (this.ikg.ctu().TotalTime > this.irr + this.irq) {
            this.irr = this.ikg.ctu().TotalTime;
            Collection collection = this.ikg.cte().aam(this.irl, this.irp);
            for (SFAIMonsterTarget sFAIMonsterTarget : collection) {
                if (sFAIMonsterTarget.dow()) {
                    this.ikg.aaa(sFAIMonsterTarget, this.irn, this.iro);
                    continue;
                }
                this.ikg.aaa(sFAIMonsterTarget, this.irm, this.iro);
            }
        }
        this.ikg.ifq.aaa(this.irl, 85.0f, -15.0f, 25.0f, 0.0f);
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.DIRECT);
        return this.ags(false);
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
        this.ikg.stop();
        this.irl = this.ikg.cte().cbw().createCopy();
        float f = this.ikg.cts().aan(this.irl, 85.0f);
        if (f != -3.4028235E38f) {
            this.irl.y = f;
        }
        this.ikg.aag(SFSpecialEffectConstants.yhm, this.irl);
        this.irr = this.ikg.ctu().TotalTime;
    }

    @Override
    public String ddw() {
        return "FLY DIVE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

