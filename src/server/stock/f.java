// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class f
implements ActionListener {
    final /* synthetic */ bhs d;

    f(bhs bhs2) {
        this.d = bhs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bhs.d(this.d, actionEvent);
    }
}

