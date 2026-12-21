// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class pvc
implements ActionListener {
    final /* synthetic */ String cbpn;
    final /* synthetic */ JPanel cbpo;
    final /* synthetic */ puw cbpp;

    pvc(puw puw2, String string, JPanel jPanel) {
        this.cbpp = puw2;
        this.cbpn = string;
        this.cbpo = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbpp.byi(this.cbpn);
        this.cbpp.cbpf.remove((Component)this.cbpo);
        this.cbpp.cbpf.revalidate();
    }
}

