// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class plz
extends AbstractAction {
    final /* synthetic */ plv capk;

    plz(plv plv2, String string) {
        this.capk = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capk.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            acy acy2 = (acy)treePath.getLastPathComponent();
            ArrayList arrayList = ner.rzj();
            this.capk.aaa(treePath, acy2, 2, true, arrayList);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < arrayList.size(); ++i) {
                stringBuilder.append((String)arrayList.get(i));
                stringBuilder.append("\n");
            }
            this.capk.adn("Unique namenodes under selected node", stringBuilder.toString());
        }
    }
}

