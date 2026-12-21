// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.StringTokenizer;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class nco
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonn;

    public nco(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonn = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bonn.bomr.isSelected()) {
            nwx nwx2 = new nwx(this.bonn.bomw);
            nwx2.setFileSelectionMode(0);
            int n = nwx2.showDialog(this.bonn, "Select");
            if (n == 0) {
                lqo lqo2 = nwx2.tfa();
                String string = lqo2.getName();
                String string2 = lqo2.getAbsolutePath();
                String string3 = string2.substring(SFXMLVerifierPropertyView.boml.length());
                StringTokenizer stringTokenizer = new StringTokenizer(string3, "/", false);
                if (stringTokenizer.countTokens() != 2) {
                    nhv.aav(5, "SFXMLVerifierPropertyView", "SelectResourceButton.actionPerformed() Invalid number of tokens found: '" + string3 + "'");
                    return;
                }
                this.bonn.boms.setText("xml-files/server/persistence/" + stringTokenizer.nextToken());
                this.bonn.bomt.setText(string.substring(0, string.lastIndexOf(46)));
            }
        } else {
            JFileChooser jFileChooser = new JFileChooser(this.bonn.bonb);
            jFileChooser.setFileSelectionMode(0);
            int n = jFileChooser.showDialog(this.bonn, "Select");
            if (n == 0) {
                String string = jFileChooser.getSelectedFile().getName();
                string = string.substring(0, string.lastIndexOf(46));
                this.bonn.bomt.setText(string);
            }
        }
    }
}

