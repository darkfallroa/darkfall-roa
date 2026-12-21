// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JList;

class pas
implements ActionListener {
    final /* synthetic */ JList bzhz;
    final /* synthetic */ ozk bzia;

    pas(ozk ozk2, JList jList) {
        this.bzia = ozk2;
        this.bzhz = jList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bzhz.getSelectedIndex();
        if (n < 0 || n >= this.bzia.bzfw.size()) {
            return;
        }
        this.bzia.bzfw.remove(n);
        this.bzhz.updateUI();
        this.bzia.tvt();
    }
}

