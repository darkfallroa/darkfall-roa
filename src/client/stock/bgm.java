// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFVector3;

public class bgm {
    final SFVector3 jiq = new SFVector3();
    final SFVector3[] jir;
    int jis = 0;
    double azy;
    static final /* synthetic */ boolean jit;

    public bgm(SFAIMonsterTarget sFAIMonsterTarget, int n) {
        this.jir = new SFVector3[n];
        for (int i = 0; i < this.jir.length; ++i) {
            this.jir[i] = new SFVector3();
        }
    }

    public void aab(SFVector3 sFVector3, double d) {
        if (!jit && sFVector3 == null) {
            throw new AssertionError();
        }
        this.azy = d;
        this.jir[this.jis].copyFrom(sFVector3);
        this.jis = ++this.jis >= this.jir.length ? 0 : this.jis;
    }

    public SFVector3 acq(double d) {
        this.jiq.setZero();
        if (d - this.azy > 0.5) {
            return this.jiq;
        }
        for (SFVector3 sFVector3 : this.jir) {
            this.jiq.add(sFVector3);
        }
        if (!this.jiq.isZero()) {
            this.jiq.multiply(1.0f / (float)this.jir.length);
        }
        return this.jiq;
    }

    static {
        jit = !SFAIMonsterTarget.class.desiredAssertionStatus();
    }
}

