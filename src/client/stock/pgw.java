// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class pgw
implements ActionListener {
    final /* synthetic */ JPanel caca;
    final /* synthetic */ String cacb;
    final /* synthetic */ pgr cacc;

    pgw(pgr pgr2, JPanel jPanel, String string) {
        this.cacc = pgr2;
        this.caca = jPanel;
        this.cacb = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cacc.caau.remove((Component)this.caca);
        this.cacc.btct.remove(this.cacb);
        this.cacc.caau.revalidate();
    }
}

