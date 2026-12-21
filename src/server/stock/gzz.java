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

public class gzz
extends JPanel {
    boolean awK = false;
    JLabel dv = new JLabel();
    JTextField dSm = new JTextField(6);
    FlowLayout dx = new FlowLayout(2);
    boolean dy = true;

    public gzz() {
        try {
            this.bmI();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public gzz(String string, String string2) {
        this.dy = true;
        this.dv.setText(string);
        this.dSm.setText(string2);
        this.bmI();
    }

    public gzz(String string, String string2, boolean bl2) {
        this.dy = bl2;
        this.dv.setText(string);
        this.dSm.setText(string2);
        this.bmI();
    }

    private void bmI() {
        this.setLayout(this.dx);
        this.dSm.setBackground(Color.WHITE);
        this.dSm.setOpaque(true);
        this.dSm.addKeyListener(new een(this, null));
        this.add((Component)this.dv, null);
        this.add((Component)this.dSm, null);
    }

    public String aW() {
        return this.dv.getText();
    }

    public String ait() {
        return this.dSm.getText();
    }

    public void k(String string) {
        this.dSm.setText(string);
    }

    public void md(int n2) {
        this.dSm.setColumns(n2);
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    @Override
    public void addKeyListener(KeyListener keyListener) {
        this.dSm.addKeyListener(keyListener);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.dSm.setEnabled(bl2);
    }

    public void setEditable(boolean bl2) {
        this.dSm.setEditable(bl2);
    }
}

