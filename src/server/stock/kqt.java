// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;

public class kqt
implements TableModelListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    public kqt(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void tableChanged(TableModelEvent tableModelEvent) {
        int n2 = tableModelEvent.getFirstRow();
        int n3 = tableModelEvent.getColumn();
        if (n2 < 0 || n3 < 0) {
            return;
        }
        TableModel tableModel = (TableModel)tableModelEvent.getSource();
        Object object = tableModel.getValueAt(n2, n3);
        if (!s && !(object instanceof Float)) {
            throw new AssertionError();
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)clw.a(this.cFm);
        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew.SkillRequirement[n2];
        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = ((Float)object).floatValue();
        dkh.c(0, this.getClass().getSimpleName(), "tableChanged() : Data is ->" + object + ", @row = " + n2);
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

