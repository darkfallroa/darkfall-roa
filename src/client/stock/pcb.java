// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcb
implements ActionListener {
    final /* synthetic */ pbs bzkz;

    pcb(pbs pbs2) {
        this.bzkz = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzkz.abt(actionEvent);
    }
}

