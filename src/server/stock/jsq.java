// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class jsq
extends kan {
    public jsq(Component component) {
        super(component);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add effect");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove effect");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Refresh effect list");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Copy Effect to All Playable Chars");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
    }
}

