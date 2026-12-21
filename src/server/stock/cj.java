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

public class cj
extends JPanel {
    private JLabel dv = new JLabel();
    private JTextField dw = new JTextField();
    private FlowLayout dx = new FlowLayout(0);
    private boolean dy = true;

    public cj(String string, String string2) {
        this(string, string2, true);
    }

    public cj(String string, String string2, boolean bl2) {
        this.dy = bl2;
        if (this.dy) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
        this.setLayout(this.dx);
        this.dv.setText(string);
        this.dw.setText(" " + string2 + " ");
        this.dw.setBackground(Color.LIGHT_GRAY);
        this.dw.setOpaque(true);
        this.dw.setEditable(false);
        this.add((Component)this.dv, null);
        this.add((Component)this.dw, null);
    }

    public String aW() {
        return this.dv.getText();
    }

    public void k(String string) {
        this.dw.setText(" " + string + " ");
    }
}

