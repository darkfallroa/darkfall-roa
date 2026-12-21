// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pmz
implements ActionListener {
    final /* synthetic */ pmw casw;

    pmz(pmw pmw2) {
        this.casw = pmw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.casw.agv(actionEvent);
    }
}

