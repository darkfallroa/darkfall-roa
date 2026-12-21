// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

class ief
implements ActionListener {
    final /* synthetic */ jah dB;

    ief(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (jah.j(this.dB).size() > 0 && JOptionPane.showConfirmDialog(this.dB, "Changes were made that have not been saved. Are you sure you want to load another file? ", "Warning", 0) == 1) {
            return;
        }
        String string = hip.igT + "xml-files/common/specialeffect/";
        JFileChooser jFileChooser = new JFileChooser(string);
        if (jFileChooser.showDialog(null, null) == 0) {
            String string2 = "";
            try {
                jal jal2 = new jal();
                string2 = jFileChooser.getSelectedFile().getAbsolutePath();
                string2 = string2.substring(hip.igT.length(), string2.length());
                jal2.a(string2, hsj.bvN(), true, false);
                jah.j(this.dB).clear();
                jah.k(this.dB);
                jah.b(this.dB, "");
                jah.l(this.dB).setEnabled(true);
                this.dB.setTitle("Effects Dialog Editing : " + string2);
                jah.oX(string2);
            }
            catch (iyg iyg2) {
                dkh.c(5, this.getClass().getName(), "SFEffectDialog() : Exception thrown whil parsing " + string + " Msg:" + iyg2.getMessage());
                JOptionPane.showMessageDialog(null, "Failed to load file " + string2 + " because " + iyg2.getMessage());
            }
        }
    }
}

