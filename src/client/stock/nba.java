// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nba
extends AbstractAction {
    final /* synthetic */ nay bojy;

    nba(nay nay2) {
        this.bojy = nay2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bojy.bojo.getText();
        if (string != null && string.trim() != "") {
            this.bojy.bnxs.bos(string);
        }
    }
}

