// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class def
extends AbstractAction {
    final /* synthetic */ kzz eoQ;

    def(kzz kzz2, String string) {
        this.eoQ = kzz2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        kzz.a(this.eoQ, 1);
        kzz.e(this.eoQ).setEnabled(true);
    }
}

