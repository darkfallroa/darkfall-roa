// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzk
extends AbstractAction {
    final /* synthetic */ mzd bofo;

    mzk(mzd mzd2, String string) {
        this.bofo = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bofo.nqc <= 0 || this.bofo.bnth == null || this.bofo.bofe == null) {
            return;
        }
        this.bofo.bnxs.aby(this.bofo.nqc, this.bofo.bnth);
    }
}

