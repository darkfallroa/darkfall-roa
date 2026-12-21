// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class jwo
implements cba {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    jwo(clw clw2) {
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
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        ArrayList<SFQuestDefinition$SFResourceAndQuantity> arrayList = new ArrayList<SFQuestDefinition$SFResourceAndQuantity>(Arrays.asList(sFQuestDefinition$SFResourceAndQuantityArray));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew;
        sFSimpleQuestDefinitionNew2.getClass();
        arrayList.add(new SFQuestDefinition$SFResourceAndQuantity(sFSimpleQuestDefinitionNew2, string, 1, -1));
        sFSimpleQuestDefinitionNew.TargetedResources = arrayList.toArray(new SFQuestDefinition$SFResourceAndQuantity[arrayList.size()]);
        clw.B(this.cFm);
        if (!arrayList.isEmpty()) {
            clw.C(this.cFm).setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

