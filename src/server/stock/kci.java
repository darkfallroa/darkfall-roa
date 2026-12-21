// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class kci
extends lqx {
    public kci(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 2.0;
    }

    @Override
    public boolean execute() {
        this.cqm();
        return true;
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cuc();
        this.WU.cte();
    }

    @Override
    public String name() {
        return "LEVEL UP";
    }

    @Override
    public boolean en() {
        return true;
    }
}

