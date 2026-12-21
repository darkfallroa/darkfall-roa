// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class eks
extends JPanel {
    JLabel dv = new JLabel();
    JLabel Nx = new JLabel();
    FlowLayout dx = new FlowLayout();

    public eks(String string, String string2) {
        this.setBorder(BorderFactory.createEtchedBorder());
        this.setLayout(this.dx);
        this.dv.setFont(new Font("Dialog", 1, 12));
        this.dv.setText(string);
        this.Nx.setBorder(BorderFactory.createLoweredBevelBorder());
        this.Nx.setText(string2);
        this.add((Component)this.dv, null);
        this.add((Component)this.Nx, null);
    }

    public String aW() {
        return this.dv.getText();
    }
}

