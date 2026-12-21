// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class gob
extends lqx {
    public gob(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 4.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_ANTITANK_RANGE) {
            this.WU.pI(true);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_RANGE) {
            this.WU.csH();
        }
        this.WU.cuk();
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.cqi();
        this.cqu();
        if (this.cqj()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.ke(7.5f)) {
            return true;
        }
        this.cpU();
        if (this.cpN()) {
            return true;
        }
        if (this.cpQ()) {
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
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.cui();
        this.WU.a(true, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "RANGE";
    }

    @Override
    public boolean aAh() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

