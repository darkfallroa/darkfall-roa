// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kiu
implements ndk {
    final /* synthetic */ SFControllerJournalQuests ayqi;

    public kiu(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayqi = sFControllerJournalQuests;
    }

    @Override
    public final void observeEvent() {
        this.ayqi.aypu = SFControllerJournalQuests$QuestFactionMode.ACTIVE_QUESTS;
        this.ayqi.aypw.pgy();
        this.ayqi.aypx.pgv();
        this.ayqi.ciuq = null;
        this.ayqi.aypt.oqp();
    }
}

