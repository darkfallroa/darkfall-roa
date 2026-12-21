// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class pvs
extends nxz {
    public pvs(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = new JMenuItem("Edit Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Add Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Add Attribute");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Delete Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Repaint Tree");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

