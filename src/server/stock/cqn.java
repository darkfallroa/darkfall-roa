// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class cqn
implements ActionListener {
    final /* synthetic */ drj Ly;

    cqn(drj drj2) {
        this.Ly = drj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        drj.h(this.Ly, actionEvent);
    }
}

