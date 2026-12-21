// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lpk
implements ActionListener {
    final /* synthetic */ ebg lpu;

    lpk(ebg ebg2) {
        this.lpu = ebg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ebg.c(this.lpu, actionEvent);
    }
}

