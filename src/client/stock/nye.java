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

public class nye
extends JPanel {
    JLabel icj = new JLabel();
    JLabel ick = new JLabel();
    FlowLayout bwbw = new FlowLayout();

    public nye(String string, String string2) {
        this.setBorder(BorderFactory.createEtchedBorder());
        this.setLayout(this.bwbw);
        this.icj.setFont(new Font("Dialog", 1, 12));
        this.icj.setText(string);
        this.ick.setBorder(BorderFactory.createLoweredBevelBorder());
        this.ick.setText(string2);
        this.add((Component)this.icj, null);
        this.add((Component)this.ick, null);
    }

    public String tem() {
        return this.icj.getText();
    }
}

