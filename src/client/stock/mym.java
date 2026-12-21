// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mym
extends AbstractAction {
    final /* synthetic */ myj bocg;

    mym(myj myj2, String string) {
        this.bocg = myj2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bocg.bnxs.rvn();
    }
}

