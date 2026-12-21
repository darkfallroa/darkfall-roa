// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;

class yo
implements ActionListener {
    final /* synthetic */ cku Yz;

    yo(cku cku2) {
        this.Yz = cku2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray;
        if (!cku.a(this.Yz).isSelectionEmpty() && (nArray = cku.a(this.Yz).getSelectionRows()) != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)cku.a(this.Yz).getLastSelectedPathComponent();
            System.out.println("Selected Node :" + defaultMutableTreeNode.getUserObject());
            SFVendorServiceSkillItem sFVendorServiceSkillItem = new SFVendorServiceSkillItem();
            sFVendorServiceSkillItem.SkillName = defaultMutableTreeNode.getUserObject().toString();
            cku.b(this.Yz).add(sFVendorServiceSkillItem);
            cku.c(this.Yz);
        }
    }
}

