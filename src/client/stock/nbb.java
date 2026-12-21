// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nbb
extends AbstractAction {
    final /* synthetic */ nay bojz;

    nbb(nay nay2) {
        this.bojz = nay2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bojz.bojp.getText();
        if (string != null && string.trim() != "") {
            this.bojz.bnxs.bot(string);
        }
    }
}

