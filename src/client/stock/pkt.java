// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkt
implements ActionListener {
    final /* synthetic */ pkj caky;

    pkt(pkj pkj2) {
        this.caky = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caky.agf(actionEvent);
    }
}

