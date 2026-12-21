// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class ptb
implements ActionListener {
    static final /* synthetic */ boolean cbmb;
    final /* synthetic */ psb cbmc;

    ptb(psb psb2) {
        this.cbmc = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string;
        if (!cbmb && this.cbmc.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            throw new AssertionError();
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbmc.cbkq;
        if (this.cbmc.cbhx.getSelectedItem() != null && (string = this.cbmc.cbhx.getSelectedItem().toString()) != null && !this.cbmc.cbku.contains(string)) {
            this.cbmc.cbku.add(string);
            this.cbmc.cbhz.setListData(this.cbmc.cbku);
            this.cbmc.cbhz.revalidate();
            sFComplexQuestDefinitionNew.FactionsRequired = this.cbmc.cbku.toArray(new String[this.cbmc.cbku.size()]);
        }
    }

    static {
        cbmb = !psb.class.desiredAssertionStatus();
    }
}

