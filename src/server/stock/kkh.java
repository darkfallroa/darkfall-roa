// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class kkh
implements TableModelListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    public kkh(clw clw2) {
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
        if (!s && !(object instanceof Integer)) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[n2];
        if (n3 == 1) {
            sFQuestDefinition$SFResourceAndQuantity.Amount = (Integer)object;
        } else if (n3 == 2) {
            sFQuestDefinition$SFResourceAndQuantity.LeastTargets = (Integer)object;
        }
        dkh.c(0, this.getClass().getSimpleName(), "tableChanged() : Data is ->" + object + ", @row = " + n2);
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

