// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gcg
implements ActionListener {
    final /* synthetic */ fsd hdn;

    gcg(fsd fsd2) {
        this.hdn = fsd2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        fsd.b(this.hdn, actionEvent);
    }
}

