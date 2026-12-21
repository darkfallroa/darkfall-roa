// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class osv
implements ActionListener {
    final /* synthetic */ osn byqe;

    osv(osn osn2) {
        this.byqe = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqe.aaa(true, null);
    }
}

