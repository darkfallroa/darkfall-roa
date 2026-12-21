// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nak
extends AbstractAction {
    final /* synthetic */ nai bois;

    nak(nai nai2) {
        this.bois = nai2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bois.boig.getText();
        if (string != null && string.trim() != "") {
            this.bois.bnxs.boq(string);
        }
    }
}

