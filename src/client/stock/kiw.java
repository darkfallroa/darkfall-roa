// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kiw
implements ndq {
    final /* synthetic */ SFControllerJournalQuests ayqk;

    public kiw(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayqk = sFControllerJournalQuests;
    }

    public void aay(Integer n) {
        this.ayqk.aypx.dfn(n);
        if (this.ayqk.aypu == SFControllerJournalQuests$QuestFactionMode.ACTIVE_QUESTS) {
            this.ayqk.aypt.ddh(n);
        } else if (this.ayqk.aypu == SFControllerJournalQuests$QuestFactionMode.SOLVED_QUESTS) {
            this.ayqk.aypt.ddi(n);
        }
    }
}

