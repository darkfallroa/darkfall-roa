// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public class bed
extends SFAITactic {
    private boolean irs;
    private boolean irt;
    protected float iru = 1.0f;
    protected float irv = 10.0f;
    private float irw;

    public bed(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 20.0;
        if (bl) {
            this.ikg.ifq.dcc();
        }
    }

    protected boolean aem(float f) {
        if (this.irw == -3.4028235E38f) {
            return false;
        }
        return this.ikg.getPosition().y + f < this.irw;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (!this.ikg.aab(this.ikg.ifq.dbz(), 160.0f)) {
            return false;
        }
        if (this.ikg.cuc()) {
            if (this.aem(this.iru) != this.irs) {
                this.ikg.aag(SFSpecialEffectConstants.yhl, this.ikg.getPosition());
                boolean bl = this.irs = !this.irs;
            }
            if (this.aem(this.irv) != this.irt) {
                boolean bl = this.irt = !this.irt;
                if (this.irt) {
                    this.ikg.ifq.dce();
                } else {
                    this.ikg.ifq.dcf();
                }
            }
        }
        return this.ags(false);
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.irw = this.ikg.cts().aan(this.ikg.getPosition(), 130.0f);
        this.ikg.aaa(false, null);
        this.dfv();
        this.ikg.stop();
        this.ikg.ifq.aaa(this.ikg.getPosition(), 85.0f, 50.0f, 35.0f, 10.0f);
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.OPPOSITE);
        this.irs = this.aem(this.iru);
        this.irt = this.aem(this.irv);
    }

    @Override
    public String ddw() {
        return "FLY SPIRAL UP";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

