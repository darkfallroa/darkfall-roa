// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;

class pjs
implements ActionListener {
    final /* synthetic */ pjl caiv;

    pjs(pjl pjl2) {
        this.caiv = pjl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray;
        if (!this.caiv.cahi.isSelectionEmpty() && (nArray = this.caiv.cahi.getSelectionRows()) != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.caiv.cahi.getLastSelectedPathComponent();
            System.out.println("Selected Node :" + String.valueOf(defaultMutableTreeNode.getUserObject()));
            SFVendorServiceSkillItem sFVendorServiceSkillItem = new SFVendorServiceSkillItem();
            sFVendorServiceSkillItem.SkillName = defaultMutableTreeNode.getUserObject().toString();
            this.caiv.Resources.add(sFVendorServiceSkillItem);
            this.caiv.tzd();
        }
    }
}

