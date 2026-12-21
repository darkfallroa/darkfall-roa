// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class blo
implements ActionListener {
    final /* synthetic */ ivn cCZ;

    blo(ivn ivn2) {
        this.cCZ = ivn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ivn.b(this.cCZ, actionEvent);
    }
}

