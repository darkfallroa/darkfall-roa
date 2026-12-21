// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class pua
implements TableModelListener {
    static final /* synthetic */ boolean cbng;
    final /* synthetic */ psb cbnh;

    public pua(psb psb2) {
        this.cbnh = psb2;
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
        if (!cbng && !(object instanceof Integer)) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbnh.cbkq;
        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[n];
        if (n2 == 1) {
            sFQuestDefinition$SFResourceAndQuantity.Amount = (Integer)object;
        } else if (n2 == 2) {
            sFQuestDefinition$SFResourceAndQuantity.LeastTargets = (Integer)object;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "tableChanged() : Data is ->" + String.valueOf(object) + ", @row = " + n);
    }

    static {
        cbng = !psb.class.desiredAssertionStatus();
    }
}

