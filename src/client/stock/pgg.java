// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pgg
implements ActionListener {
    final /* synthetic */ pfv caai;

    pgg(pfv pfv2) {
        this.caai = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caai.bzma.remove(this.caai.bzyu);
        this.caai.bzma.remove(this.caai.bzyf);
        this.caai.bzyb.setVisible(true);
        this.caai.bzma.revalidate();
        this.caai.bzma.updateUI();
    }
}

