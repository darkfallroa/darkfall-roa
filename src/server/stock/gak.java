// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class gak
extends lqx {
    public gak(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 15.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (this.WU.ctq().aRv()) {
            return false;
        }
        if (this.WU.ctq().aRw()) {
            return false;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.cqk()) {
            return true;
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "PATROL";
    }

    @Override
    public boolean aDH() {
        return true;
    }

    @Override
    public boolean en() {
        return false;
    }
}

