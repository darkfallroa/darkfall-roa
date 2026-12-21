// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class agv
extends AbstractAction {
    final /* synthetic */ cpx avn;

    agv(cpx cpx2, String string) {
        this.avn = cpx2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.avn.a(cpx.b(this.avn), true);
    }
}

