// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class bmx
extends kan {
    public bmx(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add DistanceTimer");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Remove DistanceTimer");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Refresh");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

