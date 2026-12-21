// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class jxn
extends KeyAdapter {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    jxn(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            if (!s && clw.a((clw)this.cFm).Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
                throw new AssertionError();
            }
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)clw.a(this.cFm);
            int n2 = clw.p(this.cFm).getSelectedIndex();
            if (n2 != -1) {
                clw.o(this.cFm).remove(n2);
                clw.p(this.cFm).setListData(clw.o(this.cFm));
                clw.p(this.cFm).revalidate();
                sFComplexQuestDefinitionNew.FactionsRequired = clw.o(this.cFm).toArray(new String[clw.o(this.cFm).size()]);
            }
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

