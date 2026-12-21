// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class edb
implements ActionListener {
    final /* synthetic */ iav bok;

    edb(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iav.c(this.bok).jO(Float.valueOf(iav.f(this.bok).getText()).floatValue());
        iav.b(this.bok);
    }
}

