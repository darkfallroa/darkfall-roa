// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class ofi
extends nxz {
    public ofi(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add AnimationSet");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Refresh Table");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Properties");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

