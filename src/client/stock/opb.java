// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opb
implements ActionListener {
    final /* synthetic */ opa bxxl;

    opb(opa opa2) {
        this.bxxl = opa2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxxl.ads(actionEvent);
    }
}

