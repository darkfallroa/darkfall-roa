// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jcu
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jcu(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = bdl.a(this.cpN).aXh();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n2 = bdl.c(this.cpN).getType(string);
        if (!bdl.c(this.cpN).isDescendant(n2, lft.kYb)) {
            return;
        }
        bdl.g(this.cpN).setText(string);
    }
}

