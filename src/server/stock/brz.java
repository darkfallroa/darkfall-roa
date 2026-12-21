// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class brz
implements ActionListener {
    final /* synthetic */ aoq ii;

    brz(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        aoq.d(this.ii, actionEvent);
    }
}

