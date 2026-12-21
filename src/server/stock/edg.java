// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class edg
implements ActionListener {
    final /* synthetic */ iav bok;

    edg(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iav.c(this.bok).ov(iav.d(this.bok).isSelected());
        iav.b(this.bok);
    }
}

