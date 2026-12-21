// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fcq
implements ActionListener {
    final /* synthetic */ cxu fWq;

    fcq(cxu cxu2) {
        this.fWq = cxu2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cxu.b(this.fWq, actionEvent);
    }
}

