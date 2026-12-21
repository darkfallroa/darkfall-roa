// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mxt
extends AbstractAction {
    final /* synthetic */ mxq boat;

    mxt(mxq mxq2, String string) {
        this.boat = mxq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boat.bnxs.rvm();
    }
}

