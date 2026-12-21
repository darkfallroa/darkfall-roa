// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class ptm
implements njc {
    static final /* synthetic */ boolean cbmq;
    final /* synthetic */ psb cbmr;

    ptm(psb psb2) {
        this.cbmr = psb2;
    }

    @Override
    public void bst(String string) {
        if (string == null) {
            return;
        }
        if (!cbmq && this.cbmr.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbmr.cbkq;
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        ArrayList<SFQuestDefinition$SFRewards> arrayList = new ArrayList<SFQuestDefinition$SFRewards>(Arrays.asList(sFQuestDefinition$SFRewardsArray));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew;
        Objects.requireNonNull(sFSimpleQuestDefinitionNew2);
        arrayList.add(new SFQuestDefinition$SFRewards(sFSimpleQuestDefinitionNew2, string, 1, 1.0f));
        sFSimpleQuestDefinitionNew.Rewards = arrayList.toArray(new SFQuestDefinition$SFRewards[arrayList.size()]);
        this.cbmr.udq();
        if (!arrayList.isEmpty()) {
            this.cbmr.cbhu.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    static {
        cbmq = !psb.class.desiredAssertionStatus();
    }
}

