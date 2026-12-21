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

public class nxx
extends JPanel
implements pwd {
    private nxw bwfj = null;
    private int bwfk = 25;
    private List bwfl;
    private String Title;
    private boolean bwfm;
    private JLabel bwfn;
    private boolean bwfo = false;
    private boolean bwfp;

    public nxx(Object[] objectArray, String string) {
        this.bwfj = new nxw(objectArray);
        this.Title = string;
        this.bwfo = true;
        this.tfk();
    }

    public nxx(Object[] objectArray, String string, boolean bl) {
        this.bwfj = new nxw(objectArray);
        this.Title = string;
        this.bwfm = bl;
        this.bwfo = true;
        this.tfk();
    }

    public nxx(List list, String string, boolean bl) {
        this.bwfm = bl;
        this.bwfj = new nxw();
        this.bwfj.setModel(new DefaultListModel());
        for (int i = 0; i < list.size(); ++i) {
            ((DefaultListModel)this.bwfj.getModel()).addElement(list.get(i));
        }
        this.Title = string;
        this.bwfl = list;
        this.tfk();
    }

    public nxx(Object[] objectArray) {
        this(objectArray, "List");
        this.bwfo = true;
    }

    public void tfk() {
        JComponent jComponent;
        assert (this.bwfj != null) : "Cannot initialize component if ObjectList is null!";
        this.bwfj.aaa(this);
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEtchedBorder());
        if (this.bwfm) {
            jComponent = new JPanel(new FlowLayout());
            this.bwfn = new JLabel(this.Title);
            jComponent.add(this.bwfn);
            this.add((Component)jComponent, "North");
        }
        jComponent = new JScrollPane(this.bwfj);
        this.bwfj.setVisibleRowCount(this.bwfk);
        this.add((Component)jComponent, "Center");
    }

    @Override
    public void setDropTarget(DropTarget dropTarget) {
        this.bwfj.setDropTarget(dropTarget);
    }

    public void aaa(ListSelectionListener listSelectionListener) {
        this.bwfj.addListSelectionListener(listSelectionListener);
    }

    public void aaa(MouseListener mouseListener) {
        this.bwfj.addMouseListener(mouseListener);
    }

    public int tfl() {
        return this.bwfj.getSelectedIndex();
    }

    public Object tfm() {
        return this.bwfj.getSelectedValue();
    }

    public JList tfn() {
        return this.bwfj;
    }

    public void ahp(Object[] objectArray) {
        this.bwfj.setListData(objectArray);
    }

    public void setTitle(String string) {
        this.Title = string;
        this.bwfn.setText(this.Title);
    }

    public void ael(Object object) {
        if (!this.bwfo) {
            ((DefaultListModel)this.bwfj.getModel()).addElement(object);
            this.bwfj.ensureIndexIsVisible(this.bwfj.getModel().getSize() - 1);
        } else {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.SFJListPanel", "addItem() : Cannot add item. Static Array is used!");
        }
    }

    public void dhj(int n) {
        if (!this.bwfo) {
            ((DefaultListModel)this.bwfj.getModel()).removeElementAt(n);
        } else {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.SFJListPanel", "removeItem() : Cannot remove item. Static Array is used!");
        }
    }

    public void clear() {
        if (!this.bwfo) {
            ((DefaultListModel)this.bwfj.getModel()).clear();
        }
    }

    @Override
    public void addMouseListener(MouseListener mouseListener) {
        this.bwfj.addMouseListener(mouseListener);
    }

    public void ebw(int n) {
        this.bwfk = n;
        if (this.bwfj != null) {
            this.bwfj.setVisibleRowCount(n);
        }
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        lqo lqo2 = new lqo(string);
        if (this.bwfp) {
            this.ael(lqo2.getName());
        } else {
            nhv.aav(4, this.getClass().getName(), "dropString() : Not Drop Enabled!");
        }
    }

    public final void bqr(boolean bl) {
        this.bwfp = bl;
    }

    public final String tfo() {
        return this.Title;
    }

    public final void bvi(String string) {
        this.bwfj.bvh(string);
    }

    public final void aab(nwo nwo2) {
        this.bwfj.aaa(nwo2);
    }
}

