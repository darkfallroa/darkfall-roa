// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public class bdw
extends SFAITactic {
    private final SFAIGenericPhysicalObjectAnimator irj;
    private double irk;

    public bdw(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 7.0;
        int n = (int)(this.ikg.getGUID().getGUID() + (long)(31 * SFResourceConstants.udg));
        this.ikg.ark(n);
        bfu.dlj().aaa(n, SFResourceConstants.udg, this.ikg.getPosition().createCopy(), this.ikg.getRotation().shs());
        this.irj = new SFAIGenericPhysicalObjectAnimator(n, 1.5, 0.5, -15.0f, 0.0f);
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.dfk();
        this.dfw();
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        if (this.isp < 4.0f) {
            this.irk = this.ikg.ctu().TotalTime;
        } else if (this.ikg.ctu().TotalTime > this.irk + this.irj.dlg() + this.irj.getDuration()) {
            return false;
        }
        if (!this.ikg.ifr.dca() && this.irj.acj(this.ikg.getPosition())) {
            this.ikg.aag(SFSpecialEffectConstants.yho, this.irj.dlf());
        }
        this.aau(this.ikg.cte().cxu());
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void abs(double d) {
        if (d < this.irj.getDuration() - this.irj.dlg()) {
            this.czk();
        }
    }

    @Override
    public void initialize() {
        this.ikg.cvj();
        this.ikg.aaa(true, null);
        this.dfv();
        this.irk = this.ikg.ctu().TotalTime;
    }

    @Override
    public String ddw() {
        return "DUEL MELEE";
    }

    @Override
    public void czk() {
        if (this.irj.dle()) {
            this.ikg.aag(SFSpecialEffectConstants.yhp, this.irj.dlf());
        }
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

