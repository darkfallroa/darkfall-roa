// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class hey
implements ActionListener {
    final /* synthetic */ hdf gbB;

    hey(hdf hdf2) {
        this.gbB = hdf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hdf.d(this.gbB, actionEvent);
    }
}

