// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bdp
extends SFAITactic {
    public bdp(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 3.0;
    }

    @Override
    public boolean ddu() {
        if (this.ikg.csz() == null) {
            return false;
        }
        this.ikg.cvf();
        this.ikg.cvl();
        if (this.dfy()) {
            return true;
        }
        if (this.dga()) {
            return true;
        }
        if (this.dfx()) {
            return true;
        }
        if (this.dfz()) {
            return true;
        }
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "COMMAND";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

