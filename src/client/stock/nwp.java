// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class nwp
extends JPanel {
    boolean bwbu = false;
    private JLabel icj = new JLabel();
    private JTextField bwcu = new JTextField(6);
    private FlowLayout bwbw = new FlowLayout(2);
    private boolean bwbx = true;
    private JButton bwcv = new JButton("..");

    public nwp(String string, String string2, boolean bl) {
        this.bwbx = bl;
        this.icj.setText(string);
        this.bwcu.setBorder(BorderFactory.createLoweredBevelBorder());
        this.bwcu.setText(string2);
        this.bwcu.addKeyListener(new nwq(this));
        this.setLayout(this.bwbw);
        this.add((Component)this.icj, null);
        this.add((Component)this.bwcu, null);
        this.add(this.bwcv);
        if (this.bwbx) {
            this.setBorder(new EtchedBorder());
        }
    }

    public void aab(ActionListener actionListener) {
        this.bwcv.addActionListener(actionListener);
    }

    public String tem() {
        return this.icj.getText();
    }

    public String ter() {
        return this.bwcu.getText();
    }

    public void bvb(String string) {
        this.bwcu.setText(string);
    }

    public void ebu(int n) {
        this.bwcu.setColumns(n);
    }

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    @Override
    public void addKeyListener(KeyListener keyListener) {
        this.bwcu.addKeyListener(keyListener);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.bwcu.setEnabled(bl);
    }
}

