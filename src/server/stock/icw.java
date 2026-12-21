// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class icw
implements hcz {
    final /* synthetic */ eh iKQ;

    icw(eh eh2) {
        this.iKQ = eh2;
    }

    @Override
    public final void w() {
        if (eh.a(this.iKQ) == null) {
            dkh.c(5, this.getClass().getSimpleName(), "observeEvent() : MainMenuComponent is null!");
            return;
        }
        if (!this.iKQ.fvt.btn()) {
            return;
        }
        eh.a(this.iKQ).bTl();
        this.iKQ.e(eh.b(this.iKQ));
        if (eh.a(this.iKQ).isExpanded()) {
            int n2 = this.iKQ.aFX().X;
            int n3 = this.iKQ.aFX().Y;
            int n4 = this.iKQ.cM().bAF.getWidth() - (n2 + eh.a(this.iKQ).getWidth());
            if (n4 < 0) {
                this.iKQ.a(new SFPoint(n2 + n4, n3), (float)this.iKQ.cM().bta());
            }
        }
    }
}

