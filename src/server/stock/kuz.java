// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;

class kuz
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    kuz(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = jsg.a(this.bjX);
        JFileChooser jFileChooser = new JFileChooser(string);
        jFileChooser.setFileSelectionMode(1);
        int n2 = jFileChooser.showDialog(this.bjX, "Select");
        if (n2 == 0) {
            jsg.b(this.bjX).setText(jFileChooser.getSelectedFile().getPath());
        }
    }
}

