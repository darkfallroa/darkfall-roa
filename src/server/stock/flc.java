// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class flc
implements ActionListener {
    final /* synthetic */ bbl ggz;

    flc(bbl bbl2) {
        this.ggz = bbl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bbl.c(this.ggz).setCursor(bbl.HU());
        bbl.b(this.ggz).aBO();
        bbl.a(this.ggz);
        bbl.c(this.ggz).setCursor(bbl.HV());
    }
}

