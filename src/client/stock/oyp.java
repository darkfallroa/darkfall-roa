// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oyp
implements ActionListener {
    final /* synthetic */ oyh bzda;

    oyp(oyh oyh2) {
        this.bzda = oyh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzda.afb(actionEvent);
    }
}

