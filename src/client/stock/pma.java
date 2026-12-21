// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class pma
extends AbstractAction {
    final /* synthetic */ plv capl;

    pma(plv plv2, String string) {
        this.capl = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capl.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            acy acy2 = (acy)treePath.getLastPathComponent();
            ArrayList arrayList = ner.rzj();
            this.capl.aaa(treePath, acy2, 3, true, arrayList);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < arrayList.size(); ++i) {
                stringBuilder.append((String)arrayList.get(i));
                stringBuilder.append("\n");
            }
            this.capl.adn("Unique types under selected node", stringBuilder.toString());
        }
    }
}

