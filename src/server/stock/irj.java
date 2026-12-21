// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class irj
extends lqx {
    public irj(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 10.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cpO();
        if (this.cqo()) {
            return true;
        }
        if (this.cpT()) {
            return true;
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return this.WU.pk();
    }

    @Override
    public void initialize() {
        this.WU.cuh();
        this.WU.a(true, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "FLEE SPAWN";
    }

    @Override
    public boolean gP() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

