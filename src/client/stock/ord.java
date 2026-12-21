// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ord
implements ActionListener {
    final /* synthetic */ ora bymu;

    ord(ora ora2) {
        this.bymu = ora2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bymu.adx(actionEvent);
    }
}

