// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class nci
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonh;

    public nci(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonh = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JFileChooser jFileChooser = null;
        jFileChooser = this.bonh.bomu.isSelected() ? new JFileChooser(this.bonh.bomx) : new JFileChooser(this.bonh.bonc);
        jFileChooser.setFileSelectionMode(0);
        int n = jFileChooser.showDialog(this.bonh, "Select");
        if (n == 0) {
            String string = jFileChooser.getSelectedFile().getName();
            string = string.substring(0, string.lastIndexOf(46));
            this.bonh.bomv.setText(string);
        }
    }
}

