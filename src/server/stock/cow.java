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

public class cow
extends JPanel {
    private boolean awK = false;
    private JLabel dv = new JLabel();
    private JTextField dSm = new JTextField(6);
    private FlowLayout dx = new FlowLayout(2);
    private boolean dy = true;
    private JButton avr = new JButton("..");

    public cow(String string, String string2, boolean bl2) {
        this.dy = bl2;
        this.dv.setText(string);
        this.dSm.setBorder(BorderFactory.createLoweredBevelBorder());
        this.dSm.setText(string2);
        this.dSm.addKeyListener(new ikm(this, null));
        this.setLayout(this.dx);
        this.add((Component)this.dv, null);
        this.add((Component)this.dSm, null);
        this.add(this.avr);
        if (this.dy) {
            this.setBorder(new EtchedBorder());
        }
    }

    public void e(ActionListener actionListener) {
        this.avr.addActionListener(actionListener);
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

    static /* synthetic */ boolean a(cow cow2, boolean bl2) {
        cow2.awK = bl2;
        return cow2.awK;
    }
}

