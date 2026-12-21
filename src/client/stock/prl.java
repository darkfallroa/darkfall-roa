// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class prl
extends nxz {
    public prl(nzd nzd2) {
        super(nzd2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Hide Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Show Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Copy Pos & Rot");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Paste Pos & Rot");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Object Properties");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Align object(s) to ground");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Go to Object");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Set Global Shader");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Set Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Group Selected Rows(`)");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Ungroup Selected Rows");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Set Selected Height Object");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Delete");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Turn ON Shadowcasting");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Turn OFF Shadowcasting");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Toggle Editing of Collection");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Dissolve Collecion");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Inline Collecion");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Set as Selected Attachable");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Update Table");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Edit Mesh");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
        jMenuItem = new JMenuItem("Set Object Category");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.bwfr);
    }
}

