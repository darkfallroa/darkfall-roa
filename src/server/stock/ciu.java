// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class ciu
implements ActionListener {
    final /* synthetic */ JPanel dGo;
    final /* synthetic */ String aAS;
    final /* synthetic */ bnt aAT;

    ciu(bnt bnt2, JPanel jPanel, String string) {
        this.aAT = bnt2;
        this.dGo = jPanel;
        this.aAS = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bnt.e(this.aAT).remove((Component)this.dGo);
        bnt.d(this.aAT).remove(this.aAS);
        bnt.e(this.aAT).revalidate();
    }
}

