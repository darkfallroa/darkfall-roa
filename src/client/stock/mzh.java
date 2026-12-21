// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzh
extends AbstractAction {
    final /* synthetic */ mzd bofl;

    mzh(mzd mzd2, String string) {
        this.bofl = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bofl.nqc <= 0 || this.bofl.bnth == null || this.bofl.bofe == null) {
            return;
        }
        this.bofl.aab(this.bofl.bnth, this.bofl.bofe, this.bofl.boff);
    }
}

