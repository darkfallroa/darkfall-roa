// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oir
extends AbstractAction {
    final /* synthetic */ oip bxho;

    oir(oip oip2, String string, Icon icon) {
        this.bxho = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxho.bxgv.ahq(this.bxho.bxgv.getSelectionCells());
    }
}

