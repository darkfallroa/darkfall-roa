// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

class pay
implements ActionListener {
    final /* synthetic */ ozk bzig;

    pay(ozk ozk2) {
        this.bzig = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bzig.bzgb.size() > 0 && JOptionPane.showConfirmDialog(this.bzig, "Changes were made that have not been saved. Are you sure you want to load another file? ", "Warning", 0) == 1) {
            return;
        }
        String string = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/";
        JFileChooser jFileChooser = new JFileChooser(string);
        if (jFileChooser.showDialog(null, null) == 0) {
            String string2 = "";
            try {
                lzj lzj2 = new lzj();
                string2 = jFileChooser.getSelectedFile().getAbsolutePath();
                string2 = string2.substring(SFDarkfallConfig.bprh.length(), string2.length());
                lzj2.aaa(string2, SFGamelogicInfo.jde(), true, false);
                this.bzig.bzgb.clear();
                this.bzig.tux();
                this.bzig.bwm("");
                this.bzig.bxfs.setEnabled(true);
                this.bzig.setTitle("Effects Dialog Editing : " + string2);
                ozk.bzgd = string2;
            }
            catch (acf acf2) {
                nhv.aav(5, this.getClass().getName(), "SFEffectDialog() : Exception thrown whil parsing " + string + " Msg:" + acf2.getMessage());
                JOptionPane.showMessageDialog(null, "Failed to load file " + string2 + " because " + acf2.getMessage());
            }
        }
    }
}

