// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;

public class pub
implements TableModelListener {
    static final /* synthetic */ boolean cbni;
    final /* synthetic */ psb cbnj;

    public pub(psb psb2) {
        this.cbnj = psb2;
    }

    @Override
    public void tableChanged(TableModelEvent tableModelEvent) {
        int n = tableModelEvent.getFirstRow();
        int n2 = tableModelEvent.getColumn();
        if (n < 0 || n2 < 0) {
            return;
        }
        TableModel tableModel = (TableModel)tableModelEvent.getSource();
        Object object = tableModel.getValueAt(n, n2);
        if (!cbni && !(object instanceof Float)) {
            throw new AssertionError();
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbnj.cbkq;
        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew.SkillRequirement[n];
        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = ((Float)object).floatValue();
        nhv.aav(0, this.getClass().getSimpleName(), "tableChanged() : Data is ->" + String.valueOf(object) + ", @row = " + n);
    }

    static {
        cbni = !psb.class.desiredAssertionStatus();
    }
}

