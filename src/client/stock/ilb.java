// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

class ilb
implements ndk {
    static final /* synthetic */ boolean aqts;
    final /* synthetic */ ila aqtt;

    ilb(ila ila2) {
        this.aqtt = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqts && !this.aqtt.Initialized) {
            throw new AssertionError();
        }
        Object object = (SFComponentQuestView)this.aqtt.aqtq.pcu();
        SFComponentQuestView$OutcomeEnum sFComponentQuestView$OutcomeEnum = ((SFComponentQuestView)object).nnu();
        boolean bl = sFComponentQuestView$OutcomeEnum != null && sFComponentQuestView$OutcomeEnum == SFComponentQuestView$OutcomeEnum.Accepted;
        this.aqtt.ncm();
        if (bl) {
            object = (cbi)this.aqtt.aqtb.prk();
            if (object == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "observeEvent() : HM!");
                return;
            }
            this.aqtt.nci().aofx.bkm(((cbi)object).getGUID());
        }
    }

    static {
        aqts = !ila.class.desiredAssertionStatus();
    }
}

