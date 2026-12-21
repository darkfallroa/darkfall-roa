// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class avd
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    avd(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = jsg.m(this.bjX).getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        jsg.f(this.bjX).lr(string);
    }
}

