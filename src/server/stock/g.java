// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class g
implements ActionListener {
    final /* synthetic */ bhs d;

    g(bhs bhs2) {
        this.d = bhs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bhs.c(this.d, actionEvent);
    }
}

