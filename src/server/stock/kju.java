// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class kju
extends AbstractAction {
    final /* synthetic */ aia dTr;

    kju(aia aia2, String string, Icon icon) {
        this.dTr = aia2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!aia.a(this.dTr).isSelectionEmpty()) {
            aia.a(this.dTr).toBack(aia.a(this.dTr).getSelectionCells());
        }
    }
}

