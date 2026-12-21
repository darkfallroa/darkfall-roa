// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

public class ivr
implements ndk {
    static final /* synthetic */ boolean ashv;
    final /* synthetic */ SFComponentQuestView ashw;

    public ivr(SFComponentQuestView sFComponentQuestView) {
        this.ashw = sFComponentQuestView;
    }

    @Override
    public final void observeEvent() {
        if (!ashv && !this.ashw.Initialized) {
            throw new AssertionError();
        }
        this.ashw.aaa(SFComponentQuestView$OutcomeEnum.Accepted);
    }

    static {
        ashv = !SFComponentQuestView.class.desiredAssertionStatus();
    }
}

