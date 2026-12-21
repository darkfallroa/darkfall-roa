// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.StringTokenizer;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;

class kut
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    kut(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (jsg.h(this.bjX).isSelected()) {
            krn krn2 = new krn(jsg.k(this.bjX));
            krn2.setFileSelectionMode(0);
            int n2 = krn2.showDialog(this.bjX, "Select");
            if (n2 == 0) {
                jtz jtz2 = krn2.lR();
                String string = jtz2.getName();
                String string2 = jtz2.getAbsolutePath();
                String string3 = string2.substring(jsg.aCA().length());
                StringTokenizer stringTokenizer = new StringTokenizer(string3, "/", false);
                if (stringTokenizer.countTokens() != 2) {
                    dkh.c(5, "SFXMLVerifierPropertyView", "SelectResourceButton.actionPerformed() Invalid number of tokens found: '" + string3 + "'");
                    return;
                }
                jsg.i(this.bjX).setText("xml-files/server/persistence/" + stringTokenizer.nextToken());
                jsg.j(this.bjX).setText(string.substring(0, string.lastIndexOf(46)));
            }
        } else {
            JFileChooser jFileChooser = new JFileChooser(jsg.g(this.bjX));
            jFileChooser.setFileSelectionMode(0);
            int n3 = jFileChooser.showDialog(this.bjX, "Select");
            if (n3 == 0) {
                String string = jFileChooser.getSelectedFile().getName();
                string = string.substring(0, string.lastIndexOf(46));
                jsg.j(this.bjX).setText(string);
            }
        }
    }
}

