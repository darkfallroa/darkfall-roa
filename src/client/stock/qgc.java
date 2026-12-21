// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class qgc
implements ndk {
    final /* synthetic */ SFControllerJournalQuests cemy;

    public qgc(SFControllerJournalQuests sFControllerJournalQuests) {
        this.cemy = sFControllerJournalQuests;
    }

    @Override
    public void observeEvent() {
        if (this.cemy.aypu != SFControllerJournalQuests$QuestFactionMode.SOLVED_QUESTS) {
            return;
        }
        if (this.cemy.aypx == null) {
            return;
        }
        int n = this.cemy.aypx.pgt();
        jri jri2 = this.cemy.aypt.ddp(n);
        if (jri2 == null || jri2.oqn() == null || jri2.oqn().length == 0) {
            this.cemy.pgj();
        } else {
            this.cemy.aaa(jri2);
        }
    }
}

