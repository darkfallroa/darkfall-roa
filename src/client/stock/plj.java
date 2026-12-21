// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class plj
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog caoa;

    public plj(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.caoa = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(this.caoa.camy, "Do you want to clear All?") == 0) {
            this.caoa.tpf();
        }
    }
}

