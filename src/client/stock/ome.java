// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

public class ome
extends nxz {
    public ome(nzd nzd2) {
        super(nzd2);
        System.out.println("*** Popup Listener :" + String.valueOf(nzd2));
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Copy Attachpoint");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

