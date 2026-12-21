// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class ogn
extends nxz {
    public ogn(Component component) {
        super(component);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add State");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove State");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Refresh State list");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
    }
}

