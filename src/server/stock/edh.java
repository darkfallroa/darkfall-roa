// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class edh
implements ActionListener {
    final /* synthetic */ iav bok;

    edh(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iav.c(this.bok).jN(Float.valueOf(iav.e(this.bok).getText()).floatValue());
        iav.b(this.bok);
    }
}

