// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;

public class qdn
implements qdp {
    final /* synthetic */ SFAILocalTargetManagerComplex cdxt;

    public qdn(SFAILocalTargetManagerComplex sFAILocalTargetManagerComplex) {
        this.cdxt = sFAILocalTargetManagerComplex;
    }

    @Override
    public boolean aaa(qdq qdq2) {
        SFAIMonsterTarget sFAIMonsterTarget = qdq2.cdxz;
        if (sFAIMonsterTarget == null) {
            return false;
        }
        if (sFAIMonsterTarget.doz()) {
            return false;
        }
        if (!this.cdxt.ikg.aab(sFAIMonsterTarget)) {
            return false;
        }
        if (!this.cdxt.aag(sFAIMonsterTarget)) {
            return false;
        }
        return sFAIMonsterTarget.dph() || this.cdxt.aar(sFAIMonsterTarget);
    }

    @Override
    public boolean aab(qdq qdq2) {
        SFAIMonsterTarget sFAIMonsterTarget = qdq2.cdxz;
        if (sFAIMonsterTarget == null) {
            return true;
        }
        if (sFAIMonsterTarget.doz()) {
            return true;
        }
        if (!this.cdxt.ikg.aab(sFAIMonsterTarget)) {
            return true;
        }
        return !sFAIMonsterTarget.dph() && !this.cdxt.aar(sFAIMonsterTarget);
    }
}

