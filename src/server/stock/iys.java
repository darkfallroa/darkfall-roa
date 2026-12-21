// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iys
extends lbg {
    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.kTM != null) {
            this.MessageDelegator.bv(this.kTM.getGUID());
        }
    }

    @Override
    protected final void aMX() {
        assert (this.Initialized);
        assert (!this.kmC);
        assert (this.kmz != null);
        this.kmC = true;
        if (lft.Kz(this.ajt())) {
            this.kmA = hsj.AL(this.ajt());
            if (this.kmA == null) {
                return;
            }
            this.kTM = new kul();
            this.kTM.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.kTM);
            this.cjY();
        }
    }

    @Override
    protected final void Ew(int n2) {
    }
}

