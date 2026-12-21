// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class aqh
extends kan {
    public aqh(Component component) {
        super(component);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Add audio effect");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove audio effect");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Refresh audio effect list");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
        jMenuItem = new JMenuItem("Copy to All Playable Chars");
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(jMenuItem);
    }
}

