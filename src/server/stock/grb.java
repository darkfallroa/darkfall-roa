// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class grb
implements TableModelListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clw cFm;

    public grb(clw clw2) {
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
        if (!s && !(object instanceof String)) {
            throw new AssertionError();
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
        if (sFSimpleQuestDefinitionNew.Markers != null) {
            SFQuestMarkerUtil sFQuestMarkerUtil = sFSimpleQuestDefinitionNew.Markers[n2];
            if (n3 == 1) {
                sFQuestMarkerUtil.Caption = object.toString();
            }
            if (n3 == 2) {
                sFQuestMarkerUtil.MarkerIconType = object.toString();
            }
            if (n3 == 5) {
                sFQuestMarkerUtil.setVisible(Boolean.parseBoolean(object.toString()));
            }
            clw.j(this.cFm);
        }
    }

    static {
        s = !clw.class.desiredAssertionStatus();
    }
}

