// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nzo
implements ActionListener {
    final /* synthetic */ nzl bwiw;

    nzo(nzl nzl2) {
        this.bwiw = nzl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwiw.aas(actionEvent);
    }
}

