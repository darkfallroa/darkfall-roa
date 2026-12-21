// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkp
implements ActionListener {
    final /* synthetic */ pkj caku;

    pkp(pkj pkj2) {
        this.caku = pkj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caku.agj(actionEvent);
    }
}

