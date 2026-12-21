// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkm
implements ActionListener {
    final /* synthetic */ pkj cakr;

    pkm(pkj pkj2) {
        this.cakr = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cakr.agm(actionEvent);
    }
}

