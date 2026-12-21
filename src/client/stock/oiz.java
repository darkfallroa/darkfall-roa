// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oiz
extends AbstractAction {
    final /* synthetic */ oip bxhw;

    oiz(oip oip2, String string, Icon icon) {
        this.bxhw = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!this.bxhw.bxgv.isSelectionEmpty()) {
            this.bxhw.tlj();
        }
    }
}

