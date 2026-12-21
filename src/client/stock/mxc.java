// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mxc
extends AbstractAction {
    final /* synthetic */ mwz bnxf;

    mxc(mwz mwz2, String string) {
        this.bnxf = mwz2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bnxf.bnxs.rvl();
    }
}

