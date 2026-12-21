// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ocz
implements ActionListener {
    final /* synthetic */ ocs bwuu;

    ocz(ocs ocs2) {
        this.bwuu = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ohy ohy2 = new ohy(this.bwuu.bwdk, this.bwuu.bwsw);
        this.bwuu.bwdk.tdt().add(ohy2);
        ohy2.setVisible(true);
    }
}

