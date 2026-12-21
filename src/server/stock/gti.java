// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class gti
extends AbstractAction {
    final /* synthetic */ ggg hFB;

    gti(ggg ggg2) {
        this.hFB = ggg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = ggg.f(this.hFB).getText();
        if (string != null && string.trim() != "") {
            ggg.e(this.hFB).jM(string);
        }
    }
}

