// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jdl
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jdl(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = bdl.a(this.cpN).aXg();
        if (string == null || string.trim().equals("")) {
            return;
        }
        bdl.t(this.cpN).setText(string);
    }
}

