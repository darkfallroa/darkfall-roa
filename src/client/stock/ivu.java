// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

public class ivu
implements ndn {
    static final /* synthetic */ boolean asib;
    final /* synthetic */ SFComponentQuestView asic;

    public ivu(SFComponentQuestView sFComponentQuestView) {
        this.asic = sFComponentQuestView;
    }

    @Override
    public final boolean lwu() {
        if (!asib && !this.asic.Initialized) {
            throw new AssertionError();
        }
        this.asic.aaa(SFComponentQuestView$OutcomeEnum.Declined);
        return true;
    }

    static {
        asib = !SFComponentQuestView.class.desiredAssertionStatus();
    }
}

