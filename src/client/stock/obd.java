// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class obd
implements ActionListener {
    final /* synthetic */ obc bwog;

    obd(obc obc2) {
        this.bwog = obc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwog.aat(actionEvent);
    }
}

