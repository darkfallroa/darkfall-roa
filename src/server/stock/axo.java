// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class axo
implements ActionListener {
    final /* synthetic */ iav bok;

    axo(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iav.i(this.bok);
    }
}

