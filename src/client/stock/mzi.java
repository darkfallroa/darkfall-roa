// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

class mzi
extends AbstractAction {
    final /* synthetic */ mzd bofm;

    mzi(mzd mzd2, String string) {
        this.bofm = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (Map.Entry entry : SFGamelogicInfo.scs().entrySet()) {
            if (!(entry.getKey() instanceof Integer)) continue;
            int n = (Integer)entry.getKey();
            if (n <= 0) {
                nhv.aav(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() ResourceType is invalid.");
                continue;
            }
            String string = (String)entry.getValue();
            if (string == null) {
                nhv.aav(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() FileName is null.");
                continue;
            }
            Map map2 = SFGamelogicInfo.dxa(n);
            if (map2 == null) {
                nhv.aav(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() PaperdollItemMap is null.");
                continue;
            }
            boolean bl = this.bofm.ResourceTree.adz(n, SFResourceConstants.ufd);
            this.bofm.aab(string, map2, bl);
        }
    }
}

