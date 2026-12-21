// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class gtj
extends AbstractAction {
    final /* synthetic */ ggg hFB;

    gtj(ggg ggg2) {
        this.hFB = ggg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = ggg.c(this.hFB).getText();
        if (string != null && string.trim() != "") {
            ggg.e(this.hFB).jN(string);
        }
    }
}

