// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.dnd.DropTarget;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.ListSelectionListener;

public class lpf
extends JPanel
implements lkk {
    private dwp lqh = null;
    private int lqi = 25;
    private List lqj;
    private String Title;
    private boolean lqk;
    private JLabel lql;
    private boolean lqm = false;
    private boolean lqn;

    public lpf(Object[] objectArray, String string) {
        this.lqh = new dwp(objectArray);
        this.Title = string;
        this.lqm = true;
        this.coV();
    }

    public lpf(Object[] objectArray, String string, boolean bl2) {
        this.lqh = new dwp(objectArray);
        this.Title = string;
        this.lqk = bl2;
        this.lqm = true;
        this.coV();
    }

    public lpf(List list, String string, boolean bl2) {
        this.lqk = bl2;
        this.lqh = new dwp();
        this.lqh.setModel(new DefaultListModel());
        for (int i2 = 0; i2 < list.size(); ++i2) {
            ((DefaultListModel)this.lqh.getModel()).addElement(list.get(i2));
        }
        this.Title = string;
        this.lqj = list;
        this.coV();
    }

    public lpf(Object[] objectArray) {
        this(objectArray, "List");
        this.lqm = true;
    }

    public void coV() {
        JComponent jComponent;
        assert (this.lqh != null) : "Cannot initialize component if ObjectList is null!";
        this.lqh.a(this);
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEtchedBorder());
        if (this.lqk) {
            jComponent = new JPanel(new FlowLayout());
            this.lql = new JLabel(this.Title);
            jComponent.add(this.lql);
            this.add((Component)jComponent, "North");
        }
        jComponent = new JScrollPane(this.lqh);
        this.lqh.setVisibleRowCount(this.lqi);
        this.add((Component)jComponent, "Center");
    }

    @Override
    public void setDropTarget(DropTarget dropTarget) {
        this.lqh.setDropTarget(dropTarget);
    }

    public void addListSelectionListener(ListSelectionListener listSelectionListener) {
        this.lqh.addListSelectionListener(listSelectionListener);
    }

    public void b(MouseListener mouseListener) {
        this.lqh.addMouseListener(mouseListener);
    }

    public int coW() {
        return this.lqh.getSelectedIndex();
    }

    public Object coX() {
        return this.lqh.getSelectedValue();
    }

    public JList getList() {
        return this.lqh;
    }

    public void setListData(Object[] objectArray) {
        this.lqh.setListData(objectArray);
    }

    public void setTitle(String string) {
        this.Title = string;
        this.lql.setText(this.Title);
    }

    public void addItem(Object object) {
        if (!this.lqm) {
            ((DefaultListModel)this.lqh.getModel()).addElement(object);
            this.lqh.ensureIndexIsVisible(this.lqh.getModel().getSize() - 1);
        } else {
            dkh.c(5, "spenefett.worldbuilder.gui.component.SFJListPanel", "addItem() : Cannot add item. Static Array is used!");
        }
    }

    public void removeItem(int n2) {
        if (!this.lqm) {
            ((DefaultListModel)this.lqh.getModel()).removeElementAt(n2);
        } else {
            dkh.c(5, "spenefett.worldbuilder.gui.component.SFJListPanel", "removeItem() : Cannot remove item. Static Array is used!");
        }
    }

    public void clear() {
        if (!this.lqm) {
            ((DefaultListModel)this.lqh.getModel()).clear();
        }
    }

    @Override
    public void addMouseListener(MouseListener mouseListener) {
        this.lqh.addMouseListener(mouseListener);
    }

    public void setVisibleRowCount(int n2) {
        this.lqi = n2;
        if (this.lqh != null) {
            this.lqh.setVisibleRowCount(n2);
        }
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        jtz jtz2 = new jtz(string);
        if (this.lqn) {
            this.addItem(jtz2.getName());
        } else {
            dkh.c(4, this.getClass().getName(), "dropString() : Not Drop Enabled!");
        }
    }

    public final void setDropEnabled(boolean bl2) {
        this.lqn = bl2;
    }

    public final String getTitle() {
        return this.Title;
    }

    public final void rX(String string) {
        this.lqh.hD(string);
    }

    public final void b(kec kec2) {
        this.lqh.a(kec2);
    }
}

