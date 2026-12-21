// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class pta
implements ActionListener {
    final /* synthetic */ psb cbma;

    pta(psb psb2) {
        this.cbma = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbma.cbig.setText("");
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbma.cbkq;
        sFSimpleQuestDefinitionNew.QuestEndNpcName = null;
        sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
        sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
        sFSimpleQuestDefinitionNew.NonAliveTarget = this.cbma.cbgn.isSelected();
        this.cbma.cbib.setSelected(false);
        this.cbma.cbib.setEnabled(false);
        this.cbma.cbio.setEditable(false);
        this.cbma.cbio.setText("");
        this.cbma.cbio.setEnabled(false);
        this.cbma.udc();
    }
}

