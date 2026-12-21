// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcl
implements ActionListener {
    final /* synthetic */ pck bzln;

    pcl(pck pck2) {
        this.bzln = pck2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzln.aan(actionEvent);
    }
}

