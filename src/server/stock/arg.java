// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class arg
extends bib {
    private float aYA = 0.0f;
    private oe aYB = null;
    private double aYC = 0.0;

    public void bB(float f2) {
        this.aYA = f2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aYC > 0.0 && this.aYC <= this.MessageDelegator.yx().TotalTime) {
            this.b(this.aYB);
            this.aYB = null;
            this.aYC = 0.0;
        }
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        arg arg2 = (arg)kor2;
        arg2.bB(this.aYA);
    }

    @Override
    protected void Cl() {
        this.aYB = this.loO;
        this.aYC = this.MessageDelegator.yx().TotalTime + (double)this.aYA;
    }

    @Override
    protected boolean Cm() {
        return true;
    }
}

