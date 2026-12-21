// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.KeyListener;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class nym
extends JPanel {
    boolean bwbu = false;
    JLabel icj = new JLabel();
    JTextField bwcu = new JTextField(6);
    FlowLayout bwbw = new FlowLayout(2);
    boolean bwbx = true;

    public nym() {
        try {
            this.tft();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public nym(String string, String string2) {
        this.bwbx = true;
        this.icj.setText(string);
        this.bwcu.setText(string2);
        this.tft();
    }

    public nym(String string, String string2, boolean bl) {
        this.bwbx = bl;
        this.icj.setText(string);
        this.bwcu.setText(string2);
        this.tft();
    }

    private void tft() {
        this.setLayout(this.bwbw);
        this.bwcu.setBackground(Color.WHITE);
        this.bwcu.setOpaque(true);
        this.bwcu.addKeyListener(new nyn(this));
        this.add((Component)this.icj, null);
        this.add((Component)this.bwcu, null);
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

    public void bqt(boolean bl) {
        this.bwcu.setEditable(bl);
    }
}

