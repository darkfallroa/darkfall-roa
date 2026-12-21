// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kjb
implements ndk {
    final /* synthetic */ SFControllerJournalQuests ayqo;

    public kjb(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayqo = sFControllerJournalQuests;
    }

    @Override
    public void observeEvent() {
        if (this.ayqo.aypu != SFControllerJournalQuests$QuestFactionMode.ACTIVE_QUESTS) {
            return;
        }
        if (this.ayqo.aypx == null) {
            return;
        }
        int n = this.ayqo.aypx.pgt();
        jrh jrh2 = this.ayqo.aypt.ddo(n);
        if (jrh2 == null || jrh2.oqm() == null || jrh2.oqm().length == 0) {
            this.ayqo.pgj();
        } else {
            this.ayqo.aaa(jrh2);
        }
    }
}

