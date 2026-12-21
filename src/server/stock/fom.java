// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fom
implements ActionListener {
    final /* synthetic */ cej gjY;

    fom(cej cej2) {
        this.gjY = cej2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cej.b(this.gjY, actionEvent);
    }
}

