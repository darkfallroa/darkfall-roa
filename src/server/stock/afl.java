// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class afl
extends kan {
    public afl(Object object) {
        super(object);
        assert (object instanceof ActionListener);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Select All");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Select None");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

