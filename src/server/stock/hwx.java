// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class hwx
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwx(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.iDy.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        if (og2.getNodeType() != 10) {
            return;
        }
        Object[] objectArray = hhn.i(this.iDy);
        String string = (String)JOptionPane.showInputDialog(this.iDy, "Select PaperdollItemMap", "Select Map", 3, null, objectArray, hhn.h(this.iDy));
        if (string == null) {
            return;
        }
        Integer n2 = (Integer)hsj.bwe().get(string);
        if (n2 == null) {
            dkh.c(5, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() No resourcetype was mapped to filename '" + string + "'");
            return;
        }
        int n3 = n2;
        if (hhn.a(this.iDy).isDescendant(n3, lft.kYX)) {
            return;
        }
        Map map2 = hsj.AL(n3);
        if (map2 == null) {
            dkh.c(5, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() No PaperdollItemMap was mapped to resourcetype '" + hhn.a(this.iDy).getName(n3) + "'");
            return;
        }
        kzt kzt2 = (kzt)og2.getValue();
        if (map2.containsKey(kzt2.cjj())) {
            dkh.c(1, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() PaperdollItemMap already contains resource '" + kzt2.getResourceName() + "'");
            return;
        }
        kzt2 = kzt2.cji();
        map2.put(kzt2.cjj(), kzt2);
    }
}

