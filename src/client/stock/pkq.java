// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkq
implements ActionListener {
    final /* synthetic */ pkj cakv;

    pkq(pkj pkj2) {
        this.cakv = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cakv.agi(actionEvent);
    }
}

