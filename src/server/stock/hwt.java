// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class hwt
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwt(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (hhn.g(this.iDy) <= 0 || hhn.h(this.iDy) == null || hhn.c(this.iDy) == null) {
            return;
        }
        this.iDy.Wu.w(hhn.g(this.iDy), hhn.h(this.iDy));
    }
}

