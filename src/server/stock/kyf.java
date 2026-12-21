// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class kyf
extends kan {
    public kyf(dqj dqj2) {
        super(dqj2);
        JMenuItem jMenuItem = null;
        jMenuItem = new JMenuItem("Create ObjectSpace");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Create Interaction ObjectSpace");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("View Contents");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Rename");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Save ObjectSpace");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Remove");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Remove All");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Add Sensors");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Remove Sensors");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Enable");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Disable");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Reposition ObjectSpace");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem.setToolTipText("Moves all Objects in this objectspace");
        this.add(new JPopupMenu.Separator());
        jMenuItem = new JMenuItem("Update Table");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Set Selected");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
        jMenuItem = new JMenuItem("Move Selected Objects to this OS");
        this.add(jMenuItem);
        jMenuItem.addActionListener((ActionListener)this.jXV);
    }
}

