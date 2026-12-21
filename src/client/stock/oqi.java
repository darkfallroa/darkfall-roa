// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oqi
implements ActionListener {
    final /* synthetic */ oqh byhm;

    oqi(oqh oqh2) {
        this.byhm = oqh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byhm.ads(actionEvent);
    }
}

