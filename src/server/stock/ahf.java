// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class ahf
extends AbstractAction {
    final /* synthetic */ cpx avn;

    ahf(cpx cpx2, String string) {
        this.avn = cpx2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cpx.e(this.avn);
    }
}

