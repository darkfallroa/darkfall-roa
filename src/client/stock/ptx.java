// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class ptx
implements TableModelListener {
    static final /* synthetic */ boolean cbnc;
    final /* synthetic */ psb cbnd;

    public ptx(psb psb2) {
        this.cbnd = psb2;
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
        if (!cbnc && !(object instanceof String)) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbnd.cbkq;
        if (sFSimpleQuestDefinitionNew.Markers != null) {
            SFQuestMarkerUtil sFQuestMarkerUtil = sFSimpleQuestDefinitionNew.Markers[n];
            if (n2 == 1) {
                sFQuestMarkerUtil.Caption = object.toString();
            }
            if (n2 == 2) {
                sFQuestMarkerUtil.MarkerIconType = object.toString();
            }
            if (n2 == 5) {
                sFQuestMarkerUtil.setVisible(Boolean.parseBoolean(object.toString()));
            }
            this.cbnd.udc();
        }
    }

    static {
        cbnc = !psb.class.desiredAssertionStatus();
    }
}

