// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class jub
implements ActionListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    jub(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!s && clw.a((clw)this.cFm).Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && clw.a((clw)this.cFm).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
            throw new AssertionError();
        }
        if (clw.c(this.cFm).isSelected()) {
            if (clw.d(this.cFm).getText() != null && !clw.d(this.cFm).getText().trim().equals("") && JOptionPane.showConfirmDialog(clw.e(this.cFm), "Selecting this,will clean the target vendor Field\n,the target reward marker and any info related with it.\nAre you sure?") != 0) {
                clw.c(this.cFm).setSelected(false);
                return;
            }
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
            sFSimpleQuestDefinitionNew.QuestEndNpcName = null;
            sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = null;
            sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = false;
            clw.d(this.cFm).setText("");
            clw.f(this.cFm).setEnabled(false);
            clw.g(this.cFm).setSelected(false);
            clw.g(this.cFm).setEnabled(false);
            clw.h(this.cFm).setSelected(false);
            clw.h(this.cFm).setEnabled(false);
            if (clw.h(this.cFm).isSelected()) {
                clw.i(this.cFm).setText("");
                clw.i(this.cFm).setEnabled(false);
                clw.i(this.cFm).setEditable(false);
            }
            clw.j(this.cFm);
        } else {
            clw.f(this.cFm).setEnabled(true);
            clw.h(this.cFm).setEnabled(true);
            clw.g(this.cFm).setEnabled(true);
            clw.i(this.cFm).setText("");
            clw.i(this.cFm).setEnabled(true);
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

