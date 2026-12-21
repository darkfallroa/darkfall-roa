// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nbk
extends AbstractAction {
    final /* synthetic */ nbh boki;

    nbk(nbh nbh2, String string) {
        this.boki = nbh2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boki.bnxs.rvt();
    }
}

