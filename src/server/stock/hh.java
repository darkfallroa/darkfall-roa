// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class hh
extends AbstractAction {
    final /* synthetic */ hua lC;

    hh(hua hua2) {
        this.lC = hua2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = hua.g(this.lC).getText();
        if (string != null && string.trim() != "") {
            hua.f(this.lC).jK(string);
        }
    }
}

