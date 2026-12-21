// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oxo
implements ActionListener {
    final /* synthetic */ oxh bzah;

    oxo(oxh oxh2) {
        this.bzah = oxh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzah.aes(actionEvent);
    }
}

