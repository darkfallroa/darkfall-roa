// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class hwp
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwp(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (hhn.g(this.iDy) <= 0 || hhn.h(this.iDy) == null || hhn.c(this.iDy) == null) {
            return;
        }
        hhn.a(this.iDy, hhn.h(this.iDy), hhn.c(this.iDy), hhn.b(this.iDy));
    }
}

