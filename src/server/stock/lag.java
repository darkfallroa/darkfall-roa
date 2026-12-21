// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lag
implements ActionListener {
    final /* synthetic */ adj kSP;

    lag(adj adj2) {
        this.kSP = adj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        adj.a(this.kSP, actionEvent);
    }
}

