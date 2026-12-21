// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bfd
extends SFAITactic {
    SFVector2 itb;

    public bfd(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 16.0;
        this.itb = new SFVector2(0.0f, 0.0f);
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (this.ikg.aaa(this.itb)) {
            return false;
        }
        if (this.aab(this.itb, true)) {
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
        SFVector3 sFVector3 = this.ikg.ctp();
        this.itb.x = sFVector3.x;
        this.itb.y = sFVector3.z;
    }

    @Override
    public String ddw() {
        return "WATER FLEE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

