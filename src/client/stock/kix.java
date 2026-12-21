// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kix
implements ndk {
    final /* synthetic */ SFControllerJournalQuests ayql;

    public kix(SFControllerJournalQuests sFControllerJournalQuests) {
        this.ayql = sFControllerJournalQuests;
    }

    @Override
    public void observeEvent() {
        if (this.ayql.aypu != SFControllerJournalQuests$QuestFactionMode.ACTIVE_QUESTS) {
            return;
        }
        int[] nArray = this.ayql.aypt.lkd();
        if (nArray == null) {
            nArray = new int[]{};
        }
        if (this.ayql.aypx == null) {
            return;
        }
        if (Arrays.equals(nArray, this.ayql.ciuq)) {
            return;
        }
        this.ayql.aypx.aco(nArray);
        this.ayql.ciuq = (int[])nArray.clone();
        this.ayql.pgl();
    }
}

