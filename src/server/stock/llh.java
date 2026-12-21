// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class llh
implements ActionListener {
    final /* synthetic */ iic lnk;

    llh(iic iic2) {
        this.lnk = iic2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iic.a(this.lnk);
    }
}

