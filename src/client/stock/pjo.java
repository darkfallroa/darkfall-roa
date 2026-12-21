// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pjo
implements ActionListener {
    final /* synthetic */ pjl cais;

    pjo(pjl pjl2) {
        this.cais = pjl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cais.aam(actionEvent);
    }
}

