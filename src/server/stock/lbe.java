// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class lbe
extends kan {
    public lbe(dqj dqj2) {
        super(dqj2);
        System.out.println("*** Popup Listener :" + dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Copy Attachpoint");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

