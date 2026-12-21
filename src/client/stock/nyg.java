// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class nyg
extends JPanel {
    boolean bwbu = false;
    private JLabel icj = new JLabel();
    private JTextField bwcu = new JTextField(2);
    private FlowLayout bwbw = new FlowLayout();
    private Dimension bwfv = new Dimension(30, 20);

    public nyg(String string, String string2) {
        this.icj.setText(string);
        this.bwcu.setBorder(BorderFactory.createLoweredBevelBorder());
        this.bwcu.setText(string2);
        this.bwcu.addKeyListener(new nyh(this));
        this.setLayout(this.bwbw);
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

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }
}

