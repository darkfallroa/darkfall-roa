// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

class oui
implements ActionListener {
    final /* synthetic */ ouh bytl;

    oui(ouh ouh2) {
        this.bytl = ouh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JButton jButton = (JButton)actionEvent.getSource();
        for (int i = 0; i < this.bytl.bysy.size(); ++i) {
            if (this.bytl.bysy.get(i) != jButton) continue;
            this.bytl.edc(i);
            return;
        }
    }
}

