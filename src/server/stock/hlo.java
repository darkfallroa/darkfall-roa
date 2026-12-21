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

public class hlo
extends JPanel {
    FlowLayout dx = new FlowLayout();
    JLabel dv = new JLabel();
    JTextField dSm = new JTextField();

    public hlo() {
        try {
            this.bsr();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void bsr() {
        this.setLayout(this.dx);
        this.dv.setText("jLabel1");
        this.dSm.setPreferredSize(new Dimension(120, 21));
        this.dSm.setText("jTextField1");
        this.dx.setAlignment(0);
        this.setPreferredSize(new Dimension(170, 52));
        this.add((Component)this.dv, null);
        this.add((Component)this.dSm, null);
    }
}

