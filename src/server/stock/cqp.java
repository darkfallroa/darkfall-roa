// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class cqp
implements ActionListener {
    final /* synthetic */ drj Ly;

    cqp(drj drj2) {
        this.Ly = drj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        drj.f(this.Ly, actionEvent);
    }
}

