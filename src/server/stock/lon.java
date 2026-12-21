// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lon
implements ActionListener {
    final /* synthetic */ ebg lpu;

    lon(ebg ebg2) {
        this.lpu = ebg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dkh.c(0, this.getClass().getName(), "actionPerformed() : jaja");
        if (ebg.c(this.lpu) != null) {
            ebg.c(this.lpu).rV(lut.Q(((asa)ebg.d(this.lpu).getSelectedItem()).getName()));
        }
    }
}

