// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class sq
extends kan {
    public sq(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add Transition");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove Transition");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Refresh Table");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
    }
}

