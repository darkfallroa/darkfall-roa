// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ejc
extends lqx {
    public ejc(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 9.0;
    }

    @Override
    public boolean execute() {
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cqi();
        this.cqu();
        this.cpO();
        if (this.cql()) {
            return true;
        }
        if (this.cqq()) {
            return false;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.cpT()) {
            return true;
        }
        if (this.pl(false)) {
            return true;
        }
        this.cpM();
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
        return "FIND COVER";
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

