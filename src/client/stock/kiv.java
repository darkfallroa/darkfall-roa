// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kiv
implements ndk {
    final /* synthetic */ SFControllerJournalQuests ayqj;

    public kiv(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayqj = sFControllerJournalQuests;
    }

    @Override
    public final void observeEvent() {
        this.ayqj.aypu = SFControllerJournalQuests$QuestFactionMode.SOLVED_QUESTS;
        this.ayqj.aypw.pgz();
        this.ayqj.aypx.pgv();
        this.ayqj.ciur = null;
        this.ayqj.aypt.oqq();
    }
}

