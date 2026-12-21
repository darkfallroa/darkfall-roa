// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class laf
implements ActionListener {
    final /* synthetic */ adj kSP;

    laf(adj adj2) {
        this.kSP = adj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        adj.b(this.kSP, actionEvent);
    }
}

