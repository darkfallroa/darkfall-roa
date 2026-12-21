// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster$SFAIAOEDamageSourcePosition;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bdt
extends SFAITactic {
    boolean iqt;
    boolean iqu;
    final float iqv = 20.0f;

    public bdt(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.5;
        this.isu = true;
    }

    @Override
    public boolean ddu() {
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void abs(double d) {
        if (d < 1.5 && !this.iqu) {
            this.iqu = true;
            this.ikg.arj(65908);
        }
        if (d < 1.0 && !this.iqt) {
            int n;
            this.iqt = true;
            int n2 = this.ikg.csp();
            if (n2 < 3) {
                n = bfu.dlj().aac(SFResourceConstants.udx, this.ikg.ctp().createCopy(), new nir(0.0f, SFAIConstants.dkw() * (float)Math.PI, 0.0f));
                if (n > 0) {
                    this.ikg.ark(n);
                }
                ++n2;
            }
            for (n = 0; n < n2; ++n) {
                this.ikg.aaa(this.ikg.ctq(), SFGamelogicInfo.sbv().arm("Fire Damage"), 55.0f + 15.0f * SFAIConstants.dkw(), 2.0f, 20.0f, SFAIMonster$SFAIAOEDamageSourcePosition.ONPLACE);
            }
        }
    }

    @Override
    public void initialize() {
        this.ikg.arj(65907);
        this.ikg.aag(SFSpecialEffectConstants.clpq, this.ikg.getPosition());
        this.ikg.aag(SFSpecialEffectConstants.clps, this.ikg.getPosition());
        this.ikg.aag(SFSpecialEffectConstants.clpv, this.ikg.getPosition());
        this.iqt = false;
        this.iqu = false;
    }

    @Override
    public String ddw() {
        return "DEMON SPECIAL";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

