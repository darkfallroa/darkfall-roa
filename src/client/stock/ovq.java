// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ovq
implements ActionListener {
    final /* synthetic */ ovg bywk;

    ovq(ovg ovg2) {
        this.bywk = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        owq owq2 = (owq)this.bywk.byvb;
        owq2.edd(this.bywk.byva.getSelectedIndex());
        this.bywk.tse();
    }
}

