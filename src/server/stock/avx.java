// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;

class avx
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    avx(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JFileChooser jFileChooser = null;
        jFileChooser = jsg.l(this.bjX).isSelected() ? new JFileChooser(jsg.n(this.bjX)) : new JFileChooser(jsg.o(this.bjX));
        jFileChooser.setFileSelectionMode(0);
        int n2 = jFileChooser.showDialog(this.bjX, "Select");
        if (n2 == 0) {
            String string = jFileChooser.getSelectedFile().getName();
            string = string.substring(0, string.lastIndexOf(46));
            jsg.m(this.bjX).setText(string);
        }
    }
}

