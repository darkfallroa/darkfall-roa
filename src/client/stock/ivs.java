// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

public class ivs
implements ndk {
    static final /* synthetic */ boolean ashx;
    final /* synthetic */ SFComponentQuestView ashy;

    public ivs(SFComponentQuestView sFComponentQuestView) {
        this.ashy = sFComponentQuestView;
    }

    @Override
    public final void observeEvent() {
        if (!ashx && !this.ashy.Initialized) {
            throw new AssertionError();
        }
        this.ashy.aaa(SFComponentQuestView$OutcomeEnum.Declined);
    }

    static {
        ashx = !SFComponentQuestView.class.desiredAssertionStatus();
    }
}

