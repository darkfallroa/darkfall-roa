// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class kus
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    kus(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = jsg.j(this.bjX).getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (jsg.h(this.bjX).isSelected()) {
            String string2 = jsg.i(this.bjX).getText();
            if (string2 == null || string2.trim().equals("")) {
                return;
            }
            jsg.f(this.bjX).P(string2, string);
        } else {
            jsg.f(this.bjX).lq(string);
        }
    }
}

