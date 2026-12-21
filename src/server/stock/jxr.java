// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class jxr
implements ActionListener {
    final /* synthetic */ clw cFm;

    jxr(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        clw.d(this.cFm).setText("");
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
        sFSimpleQuestDefinitionNew.QuestEndNpcName = null;
        sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
        sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
        sFSimpleQuestDefinitionNew.NonAliveTarget = clw.g(this.cFm).isSelected();
        clw.h(this.cFm).setSelected(false);
        clw.h(this.cFm).setEnabled(false);
        clw.i(this.cFm).setEditable(false);
        clw.i(this.cFm).setText("");
        clw.i(this.cFm).setEnabled(false);
        clw.j(this.cFm);
    }
}

