// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ixn
extends JPanel {
    private String jlu = "Status bar shows info about worldbuilder status";
    private JLabel jlv = null;

    public ixn() {
        this.setLayout(new FlowLayout(0));
        this.setBorder(BorderFactory.createLoweredBevelBorder());
        this.setToolTipText(this.jlu);
        this.jlv = new JLabel("Status : Worldbuilder ready.", 2);
        this.add(this.jlv);
    }

    public void oP(String string) {
        this.jlv.setText(string);
    }
}

