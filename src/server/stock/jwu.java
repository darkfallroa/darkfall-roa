// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jwu
extends lnv {
    public int vS;
    public int lN;
    public ess jTC;

    public enm bVC() {
        ckd ckd2 = new ckd();
        ckd2.tj = 5;
        ckd2.dHj = new mq(this.vS, this.jTC.fAe, this.jTC.fAf, this.jTC.fAg, this.jTC.fAh, this.jTC.fAi, this.jTC.fAj, this.jTC.fAk, this.jTC.vT);
        return ckd2;
    }

    @Override
    public String toString() {
        return "SFSystemSubscriptionPositionUpdateMessage [ResourceType=" + this.lN + ", PhysicsStepNumber=" + this.vS + " Update=" + this.jTC + "]";
    }

    jwu() {
        super(11079);
    }
}

