// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bex
extends lqx {
    private boolean cof;
    private boolean cog;
    protected float coh = 1.0f;
    protected float coi = 10.0f;
    private float MO;

    public bex(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl2) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 20.0;
        if (bl2) {
            this.WU.lDe.abH();
        }
    }

    protected boolean cd(float f2) {
        if (this.MO == -3.4028235E38f) {
            return false;
        }
        return this.WU.getPosition().y + f2 < this.MO;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (!this.WU.l(this.WU.lDe.abF(), 160.0f)) {
            return false;
        }
        if (this.WU.ctC()) {
            if (this.cd(this.coh) != this.cof) {
                this.WU.a(lut.lyR, this.WU.getPosition());
                boolean bl2 = this.cof = !this.cof;
            }
            if (this.cd(this.coi) != this.cog) {
                boolean bl3 = this.cog = !this.cog;
                if (this.cog) {
                    this.WU.lDe.abJ();
                } else {
                    this.WU.lDe.abK();
                }
            }
        }
        return this.pk(false);
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.MO = this.WU.ctu().g(this.WU.getPosition(), 130.0f);
        this.WU.a(false, null);
        this.cqt();
        this.WU.stop();
        this.WU.lDe.b(this.WU.getPosition(), 85.0f, 50.0f, 35.0f, 10.0f);
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.OPPOSITE);
        this.cof = this.cd(this.coh);
        this.cog = this.cd(this.coi);
    }

    @Override
    public String name() {
        return "FLY SPIRAL UP";
    }

    @Override
    public boolean en() {
        return true;
    }
}

