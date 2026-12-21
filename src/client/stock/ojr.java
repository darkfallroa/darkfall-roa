// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.JMenuItem;

public class ojr
extends nxz {
    public ojr(JComponent jComponent) {
        super(jComponent);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Remove Object");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

