// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

public class ivt
implements ndn {
    static final /* synthetic */ boolean ashz;
    final /* synthetic */ SFComponentQuestView asia;

    public ivt(SFComponentQuestView sFComponentQuestView) {
        this.asia = sFComponentQuestView;
    }

    @Override
    public final boolean lwu() {
        if (!ashz && !this.asia.Initialized) {
            throw new AssertionError();
        }
        this.asia.aaa(SFComponentQuestView$OutcomeEnum.Accepted);
        return true;
    }

    static {
        ashz = !SFComponentQuestView.class.desiredAssertionStatus();
    }
}

