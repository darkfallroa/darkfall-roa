// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class osw
implements ActionListener {
    final /* synthetic */ osn byqf;

    osw(osn osn2) {
        this.byqf = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqf.trf();
    }
}

