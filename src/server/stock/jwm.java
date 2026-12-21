// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class jwm
implements cba {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    jwm(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void aT(String string) {
        if (string == null) {
            return;
        }
        if (!s && clw.a((clw)this.cFm).Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        ArrayList<SFQuestDefinition$SFRewards> arrayList = new ArrayList<SFQuestDefinition$SFRewards>(Arrays.asList(sFQuestDefinition$SFRewardsArray));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew;
        sFSimpleQuestDefinitionNew2.getClass();
        arrayList.add(new SFQuestDefinition$SFRewards(sFSimpleQuestDefinitionNew2, string, 1, 1.0f));
        sFSimpleQuestDefinitionNew.Rewards = arrayList.toArray(new SFQuestDefinition$SFRewards[arrayList.size()]);
        clw.z(this.cFm);
        if (!arrayList.isEmpty()) {
            clw.A(this.cFm).setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

