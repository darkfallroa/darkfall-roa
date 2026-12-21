// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lpe
implements ActionListener {
    final /* synthetic */ agu jJI;

    lpe(agu agu2) {
        this.jJI = agu2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        agu.h(this.jJI, actionEvent);
    }
}

