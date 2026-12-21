// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class otf
implements ActionListener {
    final /* synthetic */ osn byqq;

    otf(osn osn2) {
        this.byqq = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqq.bypq.are(Float.valueOf(this.byqq.bypr.getText()).floatValue());
        this.byqq.tri();
    }
}

