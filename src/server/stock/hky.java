// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class hky
extends lqx {
    SFVector2 inT;

    public hky(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 16.0;
        this.inT = new SFVector2(0.0f, 0.0f);
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (this.WU.j(this.inT)) {
            return false;
        }
        if (this.b(this.inT, true)) {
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
        SFVector3 sFVector3 = this.WU.ctr();
        this.inT.x = sFVector3.x;
        this.inT.y = sFVector3.z;
    }

    @Override
    public String name() {
        return "WATER FLEE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

