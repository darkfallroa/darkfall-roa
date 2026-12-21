// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class owh
implements ActionListener {
    final /* synthetic */ ovg byxc;

    owh(ovg ovg2) {
        this.byxc = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byxc.brk(true);
    }
}

