// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ilr
extends lqx {
    public ilr(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 10.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.cqi();
        this.cqu();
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
        return "SEARCH & DESTROY";
    }

    @Override
    public boolean en() {
        return false;
    }
}

