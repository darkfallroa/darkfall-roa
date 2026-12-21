// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class izy
extends AbstractAction {
    final /* synthetic */ lyq jrX;

    izy(lyq lyq2) {
        this.jrX = lyq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = lyq.a(this.jrX).getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (lut.V(lyq.b(this.jrX).getSpecialEffectType(), string)) {
            lyq.c(this.jrX).aXo();
        }
    }
}

