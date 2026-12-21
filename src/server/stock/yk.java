// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class yk
implements ActionListener {
    final /* synthetic */ cku Yz;

    yk(cku cku2) {
        this.Yz = cku2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cku.b(this.Yz, actionEvent);
    }
}

