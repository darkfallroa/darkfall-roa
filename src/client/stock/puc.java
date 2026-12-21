// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class puc
implements TableModelListener {
    static final /* synthetic */ boolean cbnk;
    final /* synthetic */ psb cbnl;

    public puc(psb psb2) {
        this.cbnl = psb2;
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
        if (!(cbnk || object instanceof Float || object instanceof Integer)) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbnl.cbkq;
        SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFSimpleQuestDefinitionNew.Rewards[n];
        if (n2 == 1) {
            sFQuestDefinition$SFRewards.Amount = (Integer)object;
        } else if (n2 == 4) {
            sFQuestDefinition$SFRewards.Probability = ((Float)object).floatValue();
        }
        nhv.aav(0, this.getClass().getSimpleName(), "tableChanged() : Data is ->" + String.valueOf(object) + ", @row = " + n);
    }

    static {
        cbnk = !psb.class.desiredAssertionStatus();
    }
}

