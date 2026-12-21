// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class blm
implements ActionListener {
    final /* synthetic */ ivn cCZ;

    blm(ivn ivn2) {
        this.cCZ = ivn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ivn.c(this.cCZ, actionEvent);
    }
}

