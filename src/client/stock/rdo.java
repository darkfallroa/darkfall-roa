// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class rdo
extends SFAITactic {
    public static final double clpd = 6.0;
    static final double clpe = 2.7;
    static final double clpf = 0.3;
    static final double clpg = 1.65;
    static final float clph = 8.0f;
    static final float clpi = 85.0f;
    static final float clpj = 25.0f;
    private boolean clpk;
    private boolean clpl;
    private SFVector3 clpm;

    public rdo(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.7;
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
        if (d < 1.65 && !this.clpl) {
            this.clpl = true;
            this.ikg.arj(65908);
        }
        if (d < 0.3 && !this.clpk) {
            this.clpk = true;
            if (this.clpm == null) {
                return;
            }
            this.ikg.aag(SFSpecialEffectConstants.clpw, this.clpm);
            this.ikg.aaa(this.clpm, SFGamelogicInfo.sbv().arm("Fire Damage"), 85.0f + 25.0f * SFAIConstants.dkw(), 2.0f, 8.0f);
        }
    }

    @Override
    public void initialize() {
        this.clpk = false;
        this.clpl = false;
        this.clpm = null;
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.cte().cxu();
        if (sFAIMonsterTarget != null && sFAIMonsterTarget.getPosition() != null) {
            this.clpm = sFAIMonsterTarget.getPosition().createCopy();
        }
        this.ikg.arj(65907);
        if (this.clpm == null) {
            return;
        }
        this.ikg.aag(SFSpecialEffectConstants.clpr, this.clpm);
        this.ikg.aag(SFSpecialEffectConstants.clpt, this.clpm);
    }

    @Override
    public String ddw() {
        return "DEMON SLAM";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

