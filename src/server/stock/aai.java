// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class aai
extends AbstractAction {
    final /* synthetic */ iry acb;

    aai(iry iry2) {
        this.acb = iry2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = iry.c(this.acb).getText();
        if (string != null && string.trim() != "") {
            iry.e(this.acb).jP(string);
        }
    }
}

