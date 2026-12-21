// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ahb
extends JPanel
implements ActionListener {
    private boolean awK = false;
    private int awL = 0;
    JComboBox awM = null;
    JLabel dv = new JLabel();
    FlowLayout dx = new FlowLayout(2);
    private boolean dy = true;

    public ahb(String string, Object[] objectArray, boolean bl2) {
        this(string, objectArray, 0, bl2);
    }

    public ahb(String string, Object[] objectArray) {
        this(string, objectArray, 0, true);
    }

    public ahb(String string, Object[] objectArray, int n2) {
        this(string, objectArray, n2, true);
    }

    public ahb(String string, Object[] objectArray, int n2, boolean bl2) {
        this.dy = bl2;
        if (n2 < objectArray.length) {
            this.awL = n2;
        }
        this.setLayout(this.dx);
        this.dv.setText(string);
        this.awM = new JComboBox<Object>(objectArray);
        this.awM.setSelectedIndex(this.awL);
        this.awM.addActionListener(this);
        this.add((Component)this.dv, null);
        this.add((Component)this.awM, null);
        if (this.dy) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
    }

    public ahb(String string, Object[] objectArray, Object object) {
        this.dy = true;
        this.setLayout(this.dx);
        this.dv.setText(string);
        this.awM = new JComboBox<Object>(objectArray);
        this.awM.setSelectedItem(object);
        this.awM.addActionListener(this);
        this.add((Component)this.dv, null);
        this.add((Component)this.awM, null);
        if (this.dy) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
    }

    public String aW() {
        return this.dv.getText();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.awM) {
            this.awK = true;
            this.awL = this.awM.getSelectedIndex();
        }
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    public int getSelectedIndex() {
        return this.awM.getSelectedIndex();
    }

    public void setSelectedIndex(int n2) {
        this.awM.setSelectedIndex(n2);
    }

    public Object getSelectedItem() {
        return this.awM.getSelectedItem();
    }

    public void a(ActionListener actionListener) {
        this.awM.addActionListener(actionListener);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.awM.setEnabled(bl2);
    }
}

