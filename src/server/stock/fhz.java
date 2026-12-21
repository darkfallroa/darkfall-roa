// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fhz
implements ActionListener {
    final /* synthetic */ ecg gcL;

    fhz(ecg ecg2) {
        this.gcL = ecg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ecg.b(this.gcL, actionEvent);
    }
}

