// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Vector;
import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

class fcy
implements ActionListener,
ItemListener,
MouseListener,
PropertyChangeListener,
ListSelectionListener {
    final /* synthetic */ gmt fzf;

    fcy(gmt gmt2) {
        this.fzf = gmt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.fzf.htt) {
            this.fzf.ch(actionEvent);
        } else if (object == this.fzf.hts) {
            this.fzf.cg(actionEvent);
        } else if (object == this.fzf.htr) {
            this.fzf.cf(actionEvent);
        } else if (object == this.fzf.htz) {
            this.fzf.cj(actionEvent);
        } else if (object == this.fzf.cuy) {
            this.fzf.bA(actionEvent);
        } else if (object == this.fzf.htp) {
            this.fzf.ce(actionEvent);
        } else if (object == this.fzf.htn) {
            this.fzf.cd(actionEvent);
        } else if (object == this.fzf.htv) {
            this.fzf.ci(actionEvent);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        Object object = itemEvent.getSource();
        if (object == this.fzf.htu) {
            this.fzf.b(itemEvent);
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Object object = mouseEvent.getSource();
        if (object == this.fzf.htw || object == this.fzf.hty) {
            this.fzf.htm = null;
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        Object object = mouseEvent.getSource();
        if ((object == this.fzf.htw || object == this.fzf.hty) && mouseEvent.isPopupTrigger() && !this.fzf.htx.isShowing()) {
            this.fzf.htm = (JTable)mouseEvent.getComponent();
            if (this.fzf.htm.isEnabled()) {
                this.fzf.htx.show(this.fzf.htm, mouseEvent.getX(), mouseEvent.getY());
                this.fzf.htv.setEnabled(this.fzf.htm.getSelectedRow() >= 0);
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        block15: {
            Object object;
            block13: {
                block14: {
                    object = propertyChangeEvent.getSource();
                    if (object != this.fzf.htw) break block13;
                    if (this.fzf.hty.isEditing()) {
                        this.fzf.hty.getCellEditor().cancelCellEditing();
                    }
                    if (this.fzf.htw.isEditing()) break block14;
                    int n2 = this.fzf.htw.getSelectedRow();
                    int n3 = this.fzf.htw.getSelectedColumn();
                    if (n2 >= 0 && n3 >= 0) {
                        String string = (String)this.fzf.htw.getValueAt(n2, n3);
                        lqv.d(this.fzf.htu.getSelectedItem(), string);
                        ((DefaultTableModel)this.fzf.htw.getModel()).fireTableDataChanged();
                    }
                    break block15;
                }
                int n4 = this.fzf.htw.getSelectedColumn();
                int n5 = this.fzf.htw.getSelectedRow();
                if (n4 < 0 || n5 < 0) break block15;
                Object object2 = this.fzf.htw.getValueAt(n5, n4);
                if (object2 == null) {
                    return;
                }
                lqv.e(this.fzf.htu.getSelectedItem(), object2.toString());
                break block15;
            }
            if (object == this.fzf.hty) {
                if (this.fzf.htw.isEditing()) {
                    this.fzf.htw.getCellEditor().cancelCellEditing();
                }
                if (!this.fzf.hty.isEditing()) {
                    Object object3;
                    int n6 = this.fzf.hty.getSelectedRow();
                    int n7 = this.fzf.hty.getSelectedColumn();
                    Vector vector = ((DefaultTableModel)this.fzf.hty.getModel()).getDataVector();
                    if (n6 >= 0 && n7 >= 0) {
                        object3 = (String)this.fzf.hty.getValueAt(n6, n7);
                        for (Object object4 : this.fzf.htq.getSelectedValues()) {
                            if (lqv.a(this.fzf.htu.getSelectedItem(), object4, (String)object3)) continue;
                            vector.remove(n6);
                        }
                    }
                    if (vector.size() == 0) {
                        object3 = new Vector<Object>();
                        ((Vector)object3).add(null);
                        vector.add(object3);
                    }
                    ((DefaultTableModel)this.fzf.hty.getModel()).fireTableDataChanged();
                } else {
                    int n8 = this.fzf.hty.getSelectedColumn();
                    int n9 = this.fzf.hty.getSelectedRow();
                    if (n8 >= 0 && n9 >= 0) {
                        Object object5 = this.fzf.hty.getValueAt(n9, n8);
                        if (object5 == null) {
                            return;
                        }
                        for (Object object6 : this.fzf.htq.getSelectedValues()) {
                            lqv.b(this.fzf.htu.getSelectedItem(), object6, object5.toString());
                        }
                    }
                }
            }
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        if (listSelectionEvent.getSource() == this.fzf.htq) {
            if (listSelectionEvent.getValueIsAdjusting()) {
                Vector vector = ((DefaultTableModel)this.fzf.hty.getModel()).getDataVector();
                vector.clear();
                ((DefaultTableModel)this.fzf.hty.getModel()).fireTableDataChanged();
                return;
            }
            this.fzf.bfT();
        }
    }
}

