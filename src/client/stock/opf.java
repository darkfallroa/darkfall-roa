// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opf
implements ActionListener {
    final /* synthetic */ opa bxxp;

    opf(opa opa2) {
        this.bxxp = opa2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxxp.adu(actionEvent);
    }
}

