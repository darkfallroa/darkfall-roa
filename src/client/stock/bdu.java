// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFVector3;

public class bdu
extends SFAITactic {
    private final SFAIGenericPhysicalObjectAnimator irb;
    private final double irc;
    private boolean ird;
    private boolean ire;
    private boolean irf;

    public bdu(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.3;
        this.irc = this.ikg.ctu().TotalTime;
        this.ikg.arj(65907);
        if (this.ikg.cug()) {
            int n = (int)(this.ikg.getGUID().getGUID() + (long)(31 * SFResourceConstants.udi));
            this.ikg.ark(n);
            bfu.dlj().aaa(n, SFResourceConstants.udi, this.ikg.getPosition().createCopy(), this.ikg.getRotation().shs());
            this.irb = new SFAIGenericPhysicalObjectAnimator(n, 0.5, 0.0, -2.5f, -0.3f);
        } else {
            this.irb = null;
        }
        this.ird = false;
    }

    @Override
    public void abs(double d) {
        if (d < 1.5) {
            this.irf = true;
        }
    }

    @Override
    public boolean ddu() {
        if (this.irb != null) {
            this.irb.aad(this.ikg.getPosition(), true);
        }
        if (this.ikg.ctu().TotalTime < this.irc + 1.8) {
            return this.dep();
        }
        if (!this.ire) {
            if (this.ikg.cte().cxv() > 4.0f) {
                this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.ALTSPECIAL);
            } else if (this.dgb()) {
                this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.DISARM);
            } else {
                this.ikg.aaa(true, null);
            }
            this.ire = true;
        }
        if (!this.ird) {
            this.ikg.arl(1);
            this.ird = true;
        }
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfw();
        if (this.irf) {
            this.dep();
        } else {
            this.aau(this.ikg.cte().cxu());
        }
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.cvj();
        this.ire = false;
        this.irf = false;
        this.dfv();
    }

    @Override
    public String ddw() {
        return "DIGGER MELEE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

