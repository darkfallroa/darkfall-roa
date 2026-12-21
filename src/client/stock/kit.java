// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;

public class kit
implements ndk {
    final /* synthetic */ SFControllerJournalQuests ayqh;

    public kit(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayqh = sFControllerJournalQuests;
    }

    @Override
    public final void observeEvent() {
        if (this.ayqh.aypr != null && this.ayqh.aypq != null) {
            this.ayqh.aypr.cbw(this.ayqh.aypq.uwn());
        }
    }
}

