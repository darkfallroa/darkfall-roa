// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myn
extends AbstractAction {
    final /* synthetic */ myj boch;

    myn(myj myj2, String string) {
        this.boch = myj2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boch.bnxs.rvk();
    }
}

