// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class evg
extends kan {
    public evg(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = new JMenuItem("Edit Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Add Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Add Attribute");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Delete Node");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Repaint Tree");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

