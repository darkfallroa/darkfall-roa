// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

class mzl
extends AbstractAction {
    final /* synthetic */ mzd bofp;

    mzl(mzd mzd2, String string) {
        this.bofp = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bofp.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        if (mys2.aca() != 10) {
            return;
        }
        Object[] objectArray = this.bofp.rwu();
        String string = (String)JOptionPane.showInputDialog(this.bofp, "Select PaperdollItemMap", "Select Map", 3, null, objectArray, this.bofp.bnth);
        if (string == null) {
            return;
        }
        Integer n = (Integer)SFGamelogicInfo.scs().get(string);
        if (n == null) {
            nhv.aav(5, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() No resourcetype was mapped to filename '" + string + "'");
            return;
        }
        int n2 = n;
        if (this.bofp.ResourceTree.adz(n2, SFResourceConstants.ufd)) {
            return;
        }
        Map map2 = SFGamelogicInfo.dxa(n2);
        if (map2 == null) {
            nhv.aav(5, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() No PaperdollItemMap was mapped to resourcetype '" + this.bofp.ResourceTree.dww(n2) + "'");
            return;
        }
        cpo cpo2 = (cpo)mys2.anl();
        if (map2.containsKey(cpo2.gsk())) {
            nhv.aav(1, "SFPaperDollTreeView.CopyToOtherMap", "actionPerformed() PaperdollItemMap already contains resource '" + cpo2.gsl() + "'");
            return;
        }
        cpo2 = cpo2.gsh();
        map2.put(cpo2.gsk(), cpo2);
    }
}

