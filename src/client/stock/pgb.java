// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pgb
implements ActionListener {
    final /* synthetic */ pfv caad;

    pgb(pfv pfv2) {
        this.caad = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caad.edm(1);
        this.caad.bzzx = true;
    }
}

