// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class jxl
implements ActionListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    jxl(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string;
        if (!s && clw.a((clw)this.cFm).Type != SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            throw new AssertionError();
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)clw.a(this.cFm);
        if (clw.n(this.cFm).getSelectedItem() != null && (string = clw.n(this.cFm).getSelectedItem().toString()) != null && !clw.o(this.cFm).contains(string)) {
            clw.o(this.cFm).add(string);
            clw.p(this.cFm).setListData(clw.o(this.cFm));
            clw.p(this.cFm).revalidate();
            sFComplexQuestDefinitionNew.FactionsRequired = clw.o(this.cFm).toArray(new String[clw.o(this.cFm).size()]);
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

