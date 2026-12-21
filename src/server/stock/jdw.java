// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster$SFAIAOEDamageSourcePosition;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class jdw
extends lqx {
    boolean jwM;
    boolean jwN;
    final float jwO = 35.0f;

    public jdw(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 4.5;
        this.lrX = true;
    }

    @Override
    public boolean execute() {
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void i(double d2) {
        if (d2 < 3.0 && !this.jwN) {
            this.jwN = true;
            this.WU.hl(65908);
        }
        if (d2 < 2.0 && !this.jwM) {
            this.jwM = true;
            int n2 = this.WU.ctc();
            if (n2 < 3) {
                ie.fF().a(lft.kYC, this.WU.ctr().createCopy(), new jei(0.0f, hpf.btS() * (float)Math.PI, 0.0f));
                ++n2;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                this.WU.a(this.WU.cts(), hsj.bvG().getType("Fire Damage"), 55.0f + 15.0f * hpf.btS(), 2.0f, 35.0f, SFAIMonster$SFAIAOEDamageSourcePosition.ONPLACE);
            }
        }
    }

    @Override
    public void initialize() {
        this.WU.hl(65907);
        this.jwM = false;
        this.jwN = false;
    }

    @Override
    public String name() {
        return "DEMON SPECIAL";
    }

    @Override
    public boolean en() {
        return true;
    }
}

