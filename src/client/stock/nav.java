// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nav
implements ActionListener {
    final /* synthetic */ nas bojl;

    nav(nas nas2) {
        this.bojl = nas2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bojl.setVisible(false);
    }
}

