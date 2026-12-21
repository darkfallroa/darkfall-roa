// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class nyu
extends JPanel {
    FlowLayout bwbw = new FlowLayout();
    JLabel icj = new JLabel();
    JTextField bwcu = new JTextField();

    public nyu() {
        try {
            this.tfw();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void tfw() {
        this.setLayout(this.bwbw);
        this.icj.setText("jLabel1");
        this.bwcu.setPreferredSize(new Dimension(120, 21));
        this.bwcu.setText("jTextField1");
        this.bwbw.setAlignment(0);
        this.setPreferredSize(new Dimension(170, 52));
        this.add((Component)this.icj, null);
        this.add((Component)this.bwcu, null);
    }
}

