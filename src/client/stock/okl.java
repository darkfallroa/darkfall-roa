// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class okl
implements ActionListener {
    final /* synthetic */ oka bxlj;

    okl(oka oka2) {
        this.bxlj = oka2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxlj.acq(actionEvent);
    }
}

