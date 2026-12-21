// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class nyf
extends JPanel {
    private JLabel icj = new JLabel();
    private JTextField bwfu = new JTextField();
    private FlowLayout bwbw = new FlowLayout(0);
    private boolean bwbx = true;

    public nyf(String string, String string2) {
        this(string, string2, true);
    }

    public nyf(String string, String string2, boolean bl) {
        this.bwbx = bl;
        if (this.bwbx) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
        this.setLayout(this.bwbw);
        this.icj.setText(string);
        this.bwfu.setText(" " + string2 + " ");
        this.bwfu.setBackground(Color.LIGHT_GRAY);
        this.bwfu.setOpaque(true);
        this.bwfu.setEditable(false);
        this.add((Component)this.icj, null);
        this.add((Component)this.bwfu, null);
    }

    public String tem() {
        return this.icj.getText();
    }

    public void bvb(String string) {
        this.bwfu.setText(" " + string + " ");
    }
}

