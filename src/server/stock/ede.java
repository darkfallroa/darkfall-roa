// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ede
extends lqx {
    public ede(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 6.0;
    }

    @Override
    public boolean execute() {
        return this.cpV();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.cqt();
    }

    @Override
    public String name() {
        return "DANCE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

