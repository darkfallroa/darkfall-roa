// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class pfu
extends nxz {
    public pfu(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Create SFFile for Resource");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Create SFFile for Resource from copy");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Open Resource");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

