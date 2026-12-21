// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;

class hwo
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwo(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (Map.Entry entry : hsj.bwe().entrySet()) {
            if (!(entry.getKey() instanceof Integer)) continue;
            int n2 = (Integer)entry.getKey();
            if (n2 <= 0) {
                dkh.c(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() ResourceType is invalid.");
                continue;
            }
            String string = (String)entry.getValue();
            if (string == null) {
                dkh.c(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() FileName is null.");
                continue;
            }
            Map map2 = hsj.AL(n2);
            if (map2 == null) {
                dkh.c(5, "SFXMLPaperDollTreeView.SaveAllPaperdollTrees", "actionPerformed() PaperdollItemMap is null.");
                continue;
            }
            boolean bl2 = hhn.a(this.iDy).isDescendant(n2, lft.kYX);
            hhn.a(this.iDy, string, map2, bl2);
        }
    }
}

