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

public class nwf
extends JPanel
implements ActionListener {
    private boolean bwbu = false;
    private int arxk = 0;
    JComboBox bwbv = null;
    JLabel icj = new JLabel();
    FlowLayout bwbw = new FlowLayout(2);
    private boolean bwbx = true;

    public nwf(String string, Object[] objectArray, boolean bl) {
        this(string, objectArray, 0, bl);
    }

    public nwf(String string, Object[] objectArray) {
        this(string, objectArray, 0, true);
    }

    public nwf(String string, Object[] objectArray, int n) {
        this(string, objectArray, n, true);
    }

    public nwf(String string, Object[] objectArray, int n, boolean bl) {
        this.bwbx = bl;
        if (n < objectArray.length) {
            this.arxk = n;
        }
        this.setLayout(this.bwbw);
        this.icj.setText(string);
        this.bwbv = new JComboBox<Object>(objectArray);
        this.bwbv.setSelectedIndex(this.arxk);
        this.bwbv.addActionListener(this);
        this.add((Component)this.icj, null);
        this.add((Component)this.bwbv, null);
        if (this.bwbx) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
    }

    public nwf(String string, Object[] objectArray, Object object) {
        this.bwbx = true;
        this.setLayout(this.bwbw);
        this.icj.setText(string);
        this.bwbv = new JComboBox<Object>(objectArray);
        this.bwbv.setSelectedItem(object);
        this.bwbv.addActionListener(this);
        this.add((Component)this.icj, null);
        this.add((Component)this.bwbv, null);
        if (this.bwbx) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
    }

    public String tem() {
        return this.icj.getText();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = actionEvent.getSource();
        if (object == this.bwbv) {
            this.bwbu = true;
            this.arxk = this.bwbv.getSelectedIndex();
        }
    }

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    public int nlf() {
        return this.bwbv.getSelectedIndex();
    }

    public void czq(int n) {
        this.bwbv.setSelectedIndex(n);
    }

    public Object prk() {
        return this.bwbv.getSelectedItem();
    }

    public void aaa(ActionListener actionListener) {
        this.bwbv.addActionListener(actionListener);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.bwbv.setEnabled(bl);
    }
}

