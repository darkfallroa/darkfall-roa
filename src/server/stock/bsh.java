// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bsh
implements ActionListener {
    final /* synthetic */ aoq ii;

    bsh(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        aoq.h(this.ii, actionEvent);
    }
}

