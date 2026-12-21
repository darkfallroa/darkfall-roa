// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

class ctn
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ayc dZN;

    ctn(ayc ayc2) {
        this.dZN = ayc2;
    }

    @Override
    public final void w() {
        if (!s && !ayc.a(this.dZN)) {
            throw new AssertionError();
        }
        Object object = (jee)ayc.b(this.dZN).bTL();
        SFComponentQuestView$OutcomeEnum sFComponentQuestView$OutcomeEnum = ((jee)object).bOV();
        boolean bl2 = sFComponentQuestView$OutcomeEnum != null && sFComponentQuestView$OutcomeEnum == SFComponentQuestView$OutcomeEnum.Accepted;
        ayc.c(this.dZN);
        if (bl2) {
            object = (ffu)ayc.d(this.dZN).getSelectedItem();
            if (object == null) {
                dkh.c(5, this.getClass().getSimpleName(), "observeEvent() : HM!");
                return;
            }
            this.dZN.cN().aHM.fH(((ffu)object).getGUID());
        }
    }

    static {
        s = !ayc.class.desiredAssertionStatus();
    }
}

