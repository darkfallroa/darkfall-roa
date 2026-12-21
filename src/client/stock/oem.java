// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class oem
extends nxz {
    public oem(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add Attachpoint");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Remove Attachpoint");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Attachpoint Properties");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

