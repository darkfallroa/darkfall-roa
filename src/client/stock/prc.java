// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class prc
extends nxz {
    public prc(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Delete");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Update Table");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

