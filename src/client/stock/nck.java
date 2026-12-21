// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class nck
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonj;

    public nck(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonj = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bonj.bdx();
        JFileChooser jFileChooser = new JFileChooser(string);
        jFileChooser.setFileSelectionMode(1);
        int n = jFileChooser.showDialog(this.bonj, "Select");
        if (n == 0) {
            this.bonj.bomp.setText(jFileChooser.getSelectedFile().getPath());
        }
    }
}

