// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class bso
extends kan {
    public bso(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Refresh");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
    }
}

