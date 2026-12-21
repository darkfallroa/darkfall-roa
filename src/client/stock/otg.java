// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class otg
implements ActionListener {
    final /* synthetic */ osn byqr;

    otg(osn osn2) {
        this.byqr = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqr.bypq.arf(Float.valueOf(this.byqr.byps.getText()).floatValue());
        this.byqr.tri();
    }
}

