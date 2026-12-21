// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.lang.reflect.Field;
import java.util.EventObject;
import java.util.List;
import java.util.Map;
import javax.swing.JTree;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.tree.DefaultTreeCellEditor;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

class pmf
extends DefaultTreeCellEditor
implements CellEditorListener {
    private acy capq;
    final /* synthetic */ plv capr;

    public pmf(plv plv2, JTree jTree, DefaultTreeCellRenderer defaultTreeCellRenderer) {
        this.capr = plv2;
        super(jTree, defaultTreeCellRenderer);
        this.capq = null;
        this.addCellEditorListener(this);
    }

    @Override
    public boolean isCellEditable(EventObject eventObject) {
        MouseEvent mouseEvent;
        TreePath treePath;
        if (eventObject instanceof MouseEvent && (treePath = this.capr.bolh.getPathForLocation((mouseEvent = (MouseEvent)eventObject).getX(), mouseEvent.getY())) != null) {
            this.capq = (acy)treePath.getLastPathComponent();
            return this.capq.aca() == 4;
        }
        return false;
    }

    @Override
    public void editingCanceled(ChangeEvent changeEvent) {
    }

    @Override
    public void editingStopped(ChangeEvent changeEvent) {
        if (this.capq.aca() == 4) {
            String string = (String)this.capq.getUserObject();
            this.aaa(this.capq, string);
        }
    }

    private void aaa(acy acy2, String string) {
        if (acy2.ace()) {
            acy acy3 = (acy)acy2.getParent();
            Object[] objectArray = (Object[])acy3.acc();
            Object object = objectArray[0];
            Field field = (Field)objectArray[1];
            this.capr.aab(object, field, string);
            this.capr.aaa((acy)acy3.getParent(), object);
        } else if (acy2.acf()) {
            acy acy4 = (acy)acy2.getParent();
            Object[] objectArray = (Object[])acy4.acc();
            List list = (List)objectArray[0];
            Integer n = (Integer)objectArray[1];
            String string2 = (String)objectArray[2];
            this.capr.aaa(list, n, string2, string);
            this.capr.aaa((acy)acy4.getParent(), list);
        } else if (acy2.acg()) {
            acy acy5 = (acy)acy2.getParent();
            Object[] objectArray = (Object[])acy5.acc();
            Map map2 = (Map)objectArray[0];
            String string3 = (String)objectArray[1];
            Object object = objectArray[4];
            this.capr.aaa(map2, string3, string, object);
            this.capr.aaa((acy)acy5.getParent(), map2);
        } else if (acy2.ach()) {
            acy acy6 = (acy)acy2.getParent();
            Object[] objectArray = (Object[])acy6.acc();
            Map map3 = (Map)objectArray[0];
            Object object = objectArray[2];
            String string4 = (String)objectArray[3];
            this.capr.aaa(map3, object, string4, string);
            this.capr.aaa((acy)acy6.getParent(), map3);
        }
    }
}

