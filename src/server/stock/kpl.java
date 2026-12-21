// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class kpl
extends lqx {
    public kpl(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 6.0;
    }

    @Override
    public boolean execute() {
        if (this.cqq()) {
            return false;
        }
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
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cuh();
        this.WU.a(true, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "PANIC";
    }

    @Override
    public boolean aDH() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

