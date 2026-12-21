// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pmv
implements ActionListener {
    final /* synthetic */ pmu caso;

    pmv(pmu pmu2) {
        this.caso = pmu2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caso.agu(actionEvent);
    }
}

