// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oiu
extends AbstractAction {
    final /* synthetic */ oip bxhr;

    oiu(oip oip2, String string, Icon icon) {
        this.bxhr = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!this.bxhr.bxgv.isSelectionEmpty()) {
            this.bxhr.bxgv.aht(this.bxhr.bxgv.getSelectionCells());
        }
    }
}

