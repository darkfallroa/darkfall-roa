// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bdv
extends SFAITactic {
    private final SFAIGenericPhysicalObjectAnimator irg;
    private double auw;
    SFVector3 irh;
    private boolean iri;

    public bdv(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.0;
        this.isu = true;
        int n = (int)(this.ikg.getGUID().getGUID() + (long)(31 * SFResourceConstants.udh));
        this.ikg.ark(n);
        bfu.dlj().aaa(n, SFResourceConstants.udh, this.ikg.getPosition().createCopy(), this.ikg.getRotation().shs());
        this.irg = new SFAIGenericPhysicalObjectAnimator(n, 2.0, 0.5, -15.0f, 6.0f + 2.0f * SFAIConstants.dkw());
    }

    @Override
    public boolean ddu() {
        this.dfk();
        if (this.irg.acj(this.irh)) {
            this.auw = this.ikg.ctu().TotalTime;
            this.iri = true;
            this.ikg.aag(SFSpecialEffectConstants.yhn, this.irh);
        }
        if (this.iri && this.ikg.ctu().TotalTime > this.auw + 0.9) {
            this.ikg.aaa(this.ikg.cte().cxu(), SFGamelogicInfo.sbv().arm("Cold Damage"), 30.0f + 10.0f * SFAIConstants.dkw());
            this.iri = false;
        }
        this.dep();
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void abs(double d) {
    }

    @Override
    public void initialize() {
        this.dfv();
        this.iri = false;
        this.irh = this.ikg.cte().cbw().createCopy();
        SFVector3 sFVector3 = new SFVector3(this.ikg.cte().cyb());
        sFVector3.y = 0.0f;
        if (sFVector3.length() > 1.0f) {
            sFVector3.normalize();
            sFVector3.multiply(2.0f);
        } else {
            double d = SFAIConstants.dkv() * Math.PI * 2.0;
            sFVector3.x = (float)Math.cos(d);
            sFVector3.z = (float)Math.sin(d);
        }
        this.irh.add(sFVector3);
    }

    @Override
    public String ddw() {
        return "DUEL MAGIC";
    }

    @Override
    public void czk() {
        if (this.irg.dle()) {
            this.ikg.aag(SFSpecialEffectConstants.yhn, this.irh);
        }
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

