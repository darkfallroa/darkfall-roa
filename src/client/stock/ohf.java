// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class ohf
extends nxz {
    public ohf(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add Transition");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove Transition");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Refresh Table");
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(jMenuItem);
    }
}

