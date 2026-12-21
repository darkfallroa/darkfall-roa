// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fnz
implements ActionListener {
    final /* synthetic */ cej gjY;

    fnz(cej cej2) {
        this.gjY = cej2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cej.g(this.gjY, actionEvent);
    }
}

