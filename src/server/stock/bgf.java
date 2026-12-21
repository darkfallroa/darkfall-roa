// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class bgf
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    bgf(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = bdl.a(this.cpN).aXi();
        if (string == null || string.trim().equals("")) {
            return;
        }
        bdl.v(this.cpN).setText(string);
    }
}

