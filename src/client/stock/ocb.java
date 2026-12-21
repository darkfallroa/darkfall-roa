// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class ocb
extends nxz {
    public ocb(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Remove Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Rename SFAS SFFile");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Remove Whole SFAS SFFile");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Refresh");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

