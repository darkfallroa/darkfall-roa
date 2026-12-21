// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class ouw
implements ActionListener {
    final /* synthetic */ JDialog byub;

    ouw(ouh ouh2, JDialog jDialog) {
        this.byub = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byub.dispose();
    }
}

