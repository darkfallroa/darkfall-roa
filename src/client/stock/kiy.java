// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class kiy
implements ndk {
    final /* synthetic */ SFControllerJournalQuests cemz;

    public kiy(SFControllerJournalQuests sFControllerJournalQuests) {
        this.cemz = sFControllerJournalQuests;
    }

    @Override
    public void observeEvent() {
        if (this.cemz.aypu != SFControllerJournalQuests$QuestFactionMode.SOLVED_QUESTS) {
            return;
        }
        int[] nArray = this.cemz.aypt.lke();
        if (nArray == null) {
            nArray = new int[]{};
        }
        if (this.cemz.aypx == null) {
            return;
        }
        if (Arrays.equals(nArray, this.cemz.ciur)) {
            return;
        }
        this.cemz.aypx.aco(nArray);
        this.cemz.ciur = (int[])nArray.clone();
        this.cemz.pgl();
    }
}

