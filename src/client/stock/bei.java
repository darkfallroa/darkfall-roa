// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bei
extends SFAITactic {
    public bei(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (this.ikg.cur()) {
            return false;
        }
        if (this.ikg.ctl().cys()) {
            return false;
        }
        if (this.ikg.ctl().cyt()) {
            return false;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.dfm()) {
            return true;
        }
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.ctd();
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "GO HOME";
    }

    @Override
    public boolean ddx() {
        return true;
    }

    @Override
    public boolean ddy() {
        return false;
    }
}

