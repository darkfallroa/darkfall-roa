// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class bwt
extends kan {
    public bwt(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Create SFFile for Resource");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Create SFFile for Resource from copy");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Open Resource");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

