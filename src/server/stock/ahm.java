// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class ahm
extends AbstractAction {
    final /* synthetic */ cpx avn;

    ahm(cpx cpx2, String string) {
        this.avn = cpx2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = cpx.a(this.avn).getSelectionModel().getSelectionPath();
        if (treePath != null) {
            alq alq2 = (alq)treePath.getLastPathComponent();
            ArrayList arrayList = kvs.cgy();
            cpx.a(this.avn, treePath, alq2, 2, true, arrayList);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                stringBuilder.append((String)arrayList.get(i2));
                stringBuilder.append("\n");
            }
            cpx.a(this.avn, "Unique namenodes under selected node", stringBuilder.toString());
        }
    }
}

