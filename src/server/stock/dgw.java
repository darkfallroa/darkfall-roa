// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

class dgw
implements ActionListener {
    final /* synthetic */ egm eoF;

    dgw(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JButton jButton = (JButton)actionEvent.getSource();
        JPanel jPanel = (JPanel)egm.j(this.eoF).get(actionEvent.getSource());
        egm.k(this.eoF).remove((Component)jPanel);
        egm.k(this.eoF).revalidate();
        egm.l(this.eoF).remove(jButton.getName());
    }
}

