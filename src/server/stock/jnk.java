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

class jnk
extends DefaultTreeCellEditor
implements CellEditorListener {
    private alq jLj;
    final /* synthetic */ cpx avn;

    public jnk(cpx cpx2, JTree jTree, DefaultTreeCellRenderer defaultTreeCellRenderer) {
        this.avn = cpx2;
        super(jTree, defaultTreeCellRenderer);
        this.jLj = null;
        this.addCellEditorListener(this);
    }

    @Override
    public boolean isCellEditable(EventObject eventObject) {
        if (eventObject instanceof MouseEvent) {
            MouseEvent mouseEvent = (MouseEvent)eventObject;
            TreePath treePath = cpx.a(this.avn).getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
            if (treePath != null) {
                this.jLj = (alq)treePath.getLastPathComponent();
                return this.jLj.getNodeType() == 4;
            }
        }
        return false;
    }

    @Override
    public void editingCanceled(ChangeEvent changeEvent) {
    }

    @Override
    public void editingStopped(ChangeEvent changeEvent) {
        if (this.jLj.getNodeType() == 4) {
            String string = (String)this.jLj.getUserObject();
            this.a(this.jLj, string);
        }
    }

    private void a(alq alq2, String string) {
        if (alq2.isField()) {
            alq alq3 = (alq)alq2.getParent();
            Object[] objectArray = (Object[])alq3.ze();
            Object object = objectArray[0];
            Field field = (Field)objectArray[1];
            cpx.a(this.avn, object, field, string);
            this.avn.a((alq)alq3.getParent(), object);
        } else if (alq2.zg()) {
            alq alq4 = (alq)alq2.getParent();
            Object[] objectArray = (Object[])alq4.ze();
            List list = (List)objectArray[0];
            Integer n2 = (Integer)objectArray[1];
            String string2 = (String)objectArray[2];
            cpx.a(this.avn, list, n2, string2, string);
            this.avn.a((alq)alq4.getParent(), list);
        } else if (alq2.zh()) {
            alq alq5 = (alq)alq2.getParent();
            Object[] objectArray = (Object[])alq5.ze();
            Map map2 = (Map)objectArray[0];
            String string3 = (String)objectArray[1];
            Object object = objectArray[4];
            cpx.a(this.avn, map2, string3, string, object);
            this.avn.a((alq)alq5.getParent(), map2);
        } else if (alq2.zi()) {
            alq alq6 = (alq)alq2.getParent();
            Object[] objectArray = (Object[])alq6.ze();
            Map map3 = (Map)objectArray[0];
            Object object = objectArray[2];
            String string4 = (String)objectArray[3];
            cpx.a(this.avn, map3, object, string4, string);
            this.avn.a((alq)alq6.getParent(), map3);
        }
    }
}

