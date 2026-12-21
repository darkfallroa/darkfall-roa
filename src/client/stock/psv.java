// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class psv
implements ActionListener {
    static final /* synthetic */ boolean cblu;
    final /* synthetic */ psb cblv;

    psv(psb psb2) {
        this.cblv = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!cblu && this.cblv.cbkq.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && this.cblv.cbkq.Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
            throw new AssertionError();
        }
        if (this.cblv.cbfy.isSelected()) {
            if (this.cblv.cbig.getText() != null && !this.cblv.cbig.getText().trim().equals("") && JOptionPane.showConfirmDialog(this.cblv.bwdk, "Selecting this,will clean the target vendor Field\n,the target reward marker and any info related with it.\nAre you sure?") != 0) {
                this.cblv.cbfy.setSelected(false);
                return;
            }
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cblv.cbkq;
            sFSimpleQuestDefinitionNew.QuestEndNpcName = null;
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
            this.cblv.cbig.setText("");
            this.cblv.cbif.setEnabled(false);
            this.cblv.cbgn.setSelected(false);
            this.cblv.cbgn.setEnabled(false);
            this.cblv.cbib.setSelected(false);
            this.cblv.cbib.setEnabled(false);
            if (this.cblv.cbib.isSelected()) {
                this.cblv.cbio.setText("");
                this.cblv.cbio.setEnabled(false);
                this.cblv.cbio.setEditable(false);
            }
            this.cblv.udc();
        } else {
            this.cblv.cbif.setEnabled(true);
            this.cblv.cbib.setEnabled(true);
            this.cblv.cbgn.setEnabled(true);
            this.cblv.cbio.setText("");
            this.cblv.cbio.setEnabled(true);
        }
    }

    static {
        cblu = !psb.class.desiredAssertionStatus();
    }
}

