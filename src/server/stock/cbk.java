// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class cbk
extends lqx {
    public cbk(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 3.0;
    }

    @Override
    public boolean execute() {
        if (this.WU.cti() == null) {
            return false;
        }
        this.WU.cud();
        this.WU.cuj();
        if (this.cqw()) {
            return true;
        }
        if (this.cqy()) {
            return true;
        }
        if (this.cqv()) {
            return true;
        }
        if (this.cqx()) {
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
        return "COMMAND";
    }

    @Override
    public boolean en() {
        return true;
    }
}

