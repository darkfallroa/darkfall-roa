// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class ptn
implements njc {
    static final /* synthetic */ boolean cbms;
    final /* synthetic */ psb cbmt;

    ptn(psb psb2) {
        this.cbmt = psb2;
    }

    @Override
    public void bst(String string) {
        if (string == null) {
            return;
        }
        if (!cbms && this.cbmt.cbkq.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbmt.cbkq;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        ArrayList<SFQuestDefinition$SFResourceAndQuantity> arrayList = new ArrayList<SFQuestDefinition$SFResourceAndQuantity>(Arrays.asList(sFQuestDefinition$SFResourceAndQuantityArray));
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew;
        Objects.requireNonNull(sFSimpleQuestDefinitionNew2);
        arrayList.add(new SFQuestDefinition$SFResourceAndQuantity(sFSimpleQuestDefinitionNew2, string, 1, -1));
        sFSimpleQuestDefinitionNew.TargetedResources = arrayList.toArray(new SFQuestDefinition$SFResourceAndQuantity[arrayList.size()]);
        this.cbmt.uds();
        if (!arrayList.isEmpty()) {
            this.cbmt.cbij.setRowSelectionInterval(arrayList.size() - 1, arrayList.size() - 1);
        }
    }

    static {
        cbms = !psb.class.desiredAssertionStatus();
    }
}

