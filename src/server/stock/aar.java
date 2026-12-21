// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class aar
extends AbstractAction {
    final /* synthetic */ iry acb;

    aar(iry iry2) {
        this.acb = iry2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = iry.g(this.acb).getText();
        String string2 = iry.h(this.acb).getText();
    }
}

