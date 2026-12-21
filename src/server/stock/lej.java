// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class lej
extends kan {
    public lej(Object object) {
        super(object);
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

