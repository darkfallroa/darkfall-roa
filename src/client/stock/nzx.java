// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class nzx
extends JPanel {
    private String bwjm = "Status bar shows info about worldbuilder status";
    private JLabel bwjn = null;

    public nzx() {
        this.setLayout(new FlowLayout(0));
        this.setBorder(BorderFactory.createLoweredBevelBorder());
        this.setToolTipText(this.bwjm);
        this.bwjn = new JLabel("Status : Worldbuilder ready.", 2);
        this.add(this.bwjn);
    }

    public void bvo(String string) {
        this.bwjn.setText(string);
    }
}

