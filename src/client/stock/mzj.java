// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

class mzj
extends AbstractAction {
    final /* synthetic */ mzd bofn;

    mzj(mzd mzd2, String string) {
        this.bofn = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object[] objectArray = this.bofn.rwu();
        String string = (String)JOptionPane.showInputDialog(this.bofn, "Select PaperdollItemMap", "Select Map", 3, null, objectArray, this.bofn.bnth);
        if (string == null) {
            return;
        }
        Integer n = (Integer)SFGamelogicInfo.scs().get(string);
        if (n == null) {
            nhv.aav(5, "SFPaperDollTreeView.SelectPaperdollItemMap", "actionPerformed() No resourcetype was mapped to filename '" + string + "'");
            return;
        }
        int n2 = n;
        Map map2 = SFGamelogicInfo.dxa(n2);
        if (map2 == null) {
            nhv.aav(5, "SFPaperDollTreeView.SelectPaperdollItemMap", "actionPerformed() No PaperdollItemMap was mapped to resourcetype '" + this.bofn.ResourceTree.dww(n2) + "'");
            return;
        }
        boolean bl = this.bofn.ResourceTree.aak(n2, SFResourceConstants.ufd, false);
        this.bofn.aaa(n2, string, map2, bl);
    }
}

