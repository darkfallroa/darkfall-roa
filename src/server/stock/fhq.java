// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fhq
implements ActionListener {
    final /* synthetic */ ecg gcL;

    fhq(ecg ecg2) {
        this.gcL = ecg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ecg.d(this.gcL, actionEvent);
    }
}

