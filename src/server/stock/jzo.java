// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class jzo
implements ActionListener {
    final /* synthetic */ JPanel hsp;
    final /* synthetic */ String jXf;
    final /* synthetic */ egm eoF;

    jzo(egm egm2, JPanel jPanel, String string) {
        this.eoF = egm2;
        this.hsp = jPanel;
        this.jXf = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        egm.n(this.eoF).remove((Component)this.hsp);
        egm.n(this.eoF).revalidate();
        egm.o(this.eoF).remove(this.jXf);
        egm.p(this.eoF);
    }
}

