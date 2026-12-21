// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class ois
extends AbstractAction {
    final /* synthetic */ oip bxhp;

    ois(oip oip2, String string, Icon icon) {
        this.bxhp = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhp.bxgv.ahr(this.bxhp.bxgv.getSelectionCells());
    }
}

