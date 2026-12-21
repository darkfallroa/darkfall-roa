// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ier
implements ActionListener {
    final /* synthetic */ dqj iNn;

    ier(dqj dqj2) {
        this.iNn = dqj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.iNn.f(actionEvent);
    }
}

