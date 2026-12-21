// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class j
implements ActionListener {
    final /* synthetic */ bhs d;

    j(bhs bhs2) {
        this.d = bhs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bhs.a(this.d, actionEvent);
    }
}

