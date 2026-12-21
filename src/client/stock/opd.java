// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opd
implements ActionListener {
    final /* synthetic */ opa bxxn;

    opd(opa opa2) {
        this.bxxn = opa2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxxn.adt(actionEvent);
    }
}

