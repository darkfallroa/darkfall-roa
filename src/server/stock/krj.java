// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class krj
implements ActionListener {
    final /* synthetic */ cbt hBs;

    krj(cbt cbt2) {
        this.hBs = cbt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.hBs.kO(cbt.a(this.hBs).getSelectedIndex());
    }
}

