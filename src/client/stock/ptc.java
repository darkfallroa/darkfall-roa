// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class ptc
extends KeyAdapter {
    static final /* synthetic */ boolean cbmd;
    final /* synthetic */ psb cbme;

    ptc(psb psb2) {
        this.cbme = psb2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            if (!cbmd && this.cbme.cbkq.Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
                throw new AssertionError();
            }
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbme.cbkq;
            int n = this.cbme.cbhz.getSelectedIndex();
            if (n != -1) {
                this.cbme.cbku.remove(n);
                this.cbme.cbhz.setListData(this.cbme.cbku);
                this.cbme.cbhz.revalidate();
                sFComplexQuestDefinitionNew.FactionsRequired = this.cbme.cbku.toArray(new String[this.cbme.cbku.size()]);
            }
        }
    }

    static {
        cbmd = !psb.class.desiredAssertionStatus();
    }
}

