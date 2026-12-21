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

class ozh
implements ActionListener,
ItemListener,
MouseListener,
PropertyChangeListener,
ListSelectionListener {
    final /* synthetic */ ozc bzfe;

    ozh(ozc ozc2) {
        this.bzfe = ozc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.bzfe.bzet) {
            this.bzfe.afi(actionEvent);
        } else if (object == this.bzfe.bzes) {
            this.bzfe.afh(actionEvent);
        } else if (object == this.bzfe.bzer) {
            this.bzfe.afg(actionEvent);
        } else if (object == this.bzfe.bzez) {
            this.bzfe.afk(actionEvent);
        } else if (object == this.bzfe.iaf) {
            this.bzfe.aaa(actionEvent);
        } else if (object == this.bzfe.bzep) {
            this.bzfe.aff(actionEvent);
        } else if (object == this.bzfe.bzen) {
            this.bzfe.afe(actionEvent);
        } else if (object == this.bzfe.bzev) {
            this.bzfe.afj(actionEvent);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        Object object = itemEvent.getSource();
        if (object == this.bzfe.bzeu) {
            this.bzfe.aab(itemEvent);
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
        if (object == this.bzfe.bzew || object == this.bzfe.bzey) {
            this.bzfe.bzem = null;
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        Object object = mouseEvent.getSource();
        if ((object == this.bzfe.bzew || object == this.bzfe.bzey) && mouseEvent.isPopupTrigger() && !this.bzfe.bzex.isShowing()) {
            this.bzfe.bzem = (JTable)mouseEvent.getComponent();
            if (this.bzfe.bzem.isEnabled()) {
                this.bzfe.bzex.show(this.bzfe.bzem, mouseEvent.getX(), mouseEvent.getY());
                this.bzfe.bzev.setEnabled(this.bzfe.bzem.getSelectedRow() >= 0);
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
                    if (object != this.bzfe.bzew) break block13;
                    if (this.bzfe.bzey.isEditing()) {
                        this.bzfe.bzey.getCellEditor().cancelCellEditing();
                    }
                    if (this.bzfe.bzew.isEditing()) break block14;
                    int n = this.bzfe.bzew.getSelectedRow();
                    int n2 = this.bzfe.bzew.getSelectedColumn();
                    if (n >= 0 && n2 >= 0) {
                        String string = (String)this.bzfe.bzew.getValueAt(n, n2);
                        biy.aab(this.bzfe.bzeu.getSelectedItem(), string);
                        ((DefaultTableModel)this.bzfe.bzew.getModel()).fireTableDataChanged();
                    }
                    break block15;
                }
                int n = this.bzfe.bzew.getSelectedColumn();
                int n3 = this.bzfe.bzew.getSelectedRow();
                if (n < 0 || n3 < 0) break block15;
                Object object2 = this.bzfe.bzew.getValueAt(n3, n);
                if (object2 == null) {
                    return;
                }
                biy.aac(this.bzfe.bzeu.getSelectedItem(), object2.toString());
                break block15;
            }
            if (object == this.bzfe.bzey) {
                if (this.bzfe.bzew.isEditing()) {
                    this.bzfe.bzew.getCellEditor().cancelCellEditing();
                }
                if (!this.bzfe.bzey.isEditing()) {
                    Object object3;
                    int n = this.bzfe.bzey.getSelectedRow();
                    int n4 = this.bzfe.bzey.getSelectedColumn();
                    Vector vector = ((DefaultTableModel)this.bzfe.bzey.getModel()).getDataVector();
                    if (n >= 0 && n4 >= 0) {
                        object3 = (String)this.bzfe.bzey.getValueAt(n, n4);
                        for (Object object4 : this.bzfe.bzeq.getSelectedValues()) {
                            if (biy.aaa(this.bzfe.bzeu.getSelectedItem(), object4, (String)object3)) continue;
                            vector.remove(n);
                        }
                    }
                    if (vector.size() == 0) {
                        object3 = new Vector<Object>();
                        ((Vector)object3).add(null);
                        vector.add(object3);
                    }
                    ((DefaultTableModel)this.bzfe.bzey.getModel()).fireTableDataChanged();
                } else {
                    int n = this.bzfe.bzey.getSelectedColumn();
                    int n5 = this.bzfe.bzey.getSelectedRow();
                    if (n >= 0 && n5 >= 0) {
                        Object object5 = this.bzfe.bzey.getValueAt(n5, n);
                        if (object5 == null) {
                            return;
                        }
                        for (Object object6 : this.bzfe.bzeq.getSelectedValues()) {
                            biy.aab(this.bzfe.bzeu.getSelectedItem(), object6, object5.toString());
                        }
                    }
                }
            }
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        if (listSelectionEvent.getSource() == this.bzfe.bzeq) {
            if (listSelectionEvent.getValueIsAdjusting()) {
                Vector vector = ((DefaultTableModel)this.bzfe.bzey.getModel()).getDataVector();
                vector.clear();
                ((DefaultTableModel)this.bzfe.bzey.getModel()).fireTableDataChanged();
                return;
            }
            this.bzfe.tuw();
        }
    }
}

