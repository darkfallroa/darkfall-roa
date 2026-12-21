// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class hjn
extends kan {
    public hjn(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Object Properties");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Align object(s) to ground");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Go to Object");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Set Global Shader");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Set Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Set Selected Height Object");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Delete");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Turn ON Shadowcasting");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Turn OFF Shadowcasting");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Toggle Editing of Collection");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Dissolve Collecion");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Inline Collecion");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Set as Selected Attachable");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Update Table");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Edit Mesh");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Set Object Category");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

