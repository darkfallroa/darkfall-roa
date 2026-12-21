// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oqo
implements ActionListener {
    final /* synthetic */ oqm byig;

    oqo(oqm oqm2) {
        this.byig = oqm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byig.aas(actionEvent);
    }
}

