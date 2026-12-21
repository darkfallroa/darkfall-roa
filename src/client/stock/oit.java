// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oit
extends AbstractAction {
    final /* synthetic */ oip bxhq;

    oit(oip oip2, String string, Icon icon) {
        this.bxhq = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!this.bxhq.bxgv.isSelectionEmpty()) {
            this.bxhq.bxgv.ahs(this.bxhq.bxgv.getSelectionCells());
        }
    }
}

