// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public final class fji
extends lqx {
    private SFVector3 gfc;
    public boolean cET;

    public fji(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 1.0;
        this.lrX = true;
    }

    @Override
    public boolean execute() {
        this.cqm();
        return true;
    }

    private SFVector3 aQn() {
        if (this.WU.ctl().pB() == null) {
            return null;
        }
        this.gfc = this.WU.ctl().pB().createCopy();
        float f2 = (float)(Math.PI * 2 * hpf.btR());
        float f3 = 1.0f + hpf.btS();
        this.gfc.x = (float)((double)this.gfc.x + (double)f3 * Math.cos(f2));
        this.gfc.y += 1.0f;
        this.gfc.z = (float)((double)this.gfc.z + (double)f3 * Math.sin(f2));
        return this.gfc;
    }

    @Override
    public boolean a(SFVector3 sFVector3, boolean bl2) {
        if (!this.gfc.equals(sFVector3)) {
            return false;
        }
        if (bl2) {
            this.WU.a("Shade teleport on target", sFVector3, lut.lyK, false);
            this.WU.a(lut.lyL, sFVector3);
        } else {
            this.cET = true;
        }
        return true;
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.cET = !this.WU.dj(this.aQn());
    }

    @Override
    public String name() {
        return "SHADE TELEPORT";
    }

    @Override
    public boolean en() {
        return true;
    }
}

