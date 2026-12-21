// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class owg
implements ActionListener {
    final /* synthetic */ ovg cysn;

    owg(ovg ovg2) {
        this.cysn = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cysn.brk(false);
    }
}

