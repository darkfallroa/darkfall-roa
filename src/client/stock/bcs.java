// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.util.SFVector3;

public class bcs {
    private double fqg = 0.0;
    private double iiu = 0.0;
    private boolean iiv = false;
    final /* synthetic */ SFAIMonster iiw;

    public bcs(SFAIMonster sFAIMonster) {
        this.iiw = sFAIMonster;
    }

    public void cwf() {
        if (this.iiw.ifr == null) {
            return;
        }
        SFVector3 sFVector3 = this.iiw.getPosition();
        SFVector3 sFVector32 = this.iiw.ctj();
        if (sFVector3 == null) {
            return;
        }
        if (sFVector32 == null) {
            return;
        }
        double d = this.iiw.ihy.TotalTime;
        if (d < this.fqg + 1.0) {
            return;
        }
        this.fqg = d;
        float f = sFVector32.distanceLength(sFVector3);
        if (this.iiw.ifr.dca()) {
            if (f > 0.01f) {
                this.iiv = false;
            } else if (f < 0.001f) {
                if (!this.iiv) {
                    this.iiu = this.iiw.ihy.TotalTime;
                    this.iiv = true;
                }
                if (d > this.iiu + 10.0 && d > this.iiw.iik + 5.0) {
                    this.iiw.ihs.czh();
                }
            }
        }
    }
}

