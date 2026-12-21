// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lsz
implements ActionListener {
    final /* synthetic */ bcf lqI;

    lsz(bcf bcf2) {
        this.lqI = bcf2;
    }

    @Override
    public final void actionPerformed(ActionEvent actionEvent) {
        bcf.a(this.lqI, Integer.parseInt((String)bcf.j(this.lqI).getSelectedItem()));
    }
}

