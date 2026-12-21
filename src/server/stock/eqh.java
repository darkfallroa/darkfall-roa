// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class eqh
implements ActionListener {
    final /* synthetic */ itw fvs;

    eqh(itw itw2) {
        this.fvs = itw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        itw.c(this.fvs, actionEvent);
    }
}

