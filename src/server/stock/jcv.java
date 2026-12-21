// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jcv
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jcv(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = bdl.a(this.cpN).aXh();
        if (string == null || string.trim().equals("")) {
            return;
        }
        bdl.b(this.cpN).setText(string);
    }
}

