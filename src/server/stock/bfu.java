// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class bfu
implements ActionListener {
    final /* synthetic */ eef cpe;

    bfu(eef eef2) {
        this.cpe = eef2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.cpe.fgp) {
            this.cpe.bz(actionEvent);
        }
    }
}

