// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lpd
implements ActionListener {
    final /* synthetic */ ebg lpu;

    lpd(ebg ebg2) {
        this.lpu = ebg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ebg.a(this.lpu, actionEvent);
    }
}

