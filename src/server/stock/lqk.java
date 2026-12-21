// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class lqk
extends lqx {
    public lqk(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 2.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        if (this.WU.ctq().aRw()) {
            return false;
        }
        this.cqu();
        if (this.cqo()) {
            return true;
        }
        if (this.pl(false)) {
            return true;
        }
        if (this.cqk()) {
            return true;
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "FOLLOW";
    }

    @Override
    public boolean gP() {
        return true;
    }

    @Override
    public boolean en() {
        return false;
    }
}

