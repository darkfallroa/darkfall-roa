// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pks
implements ActionListener {
    final /* synthetic */ pkj cakx;

    pks(pkj pkj2) {
        this.cakx = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cakx.agg(actionEvent);
    }
}

