// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pkv
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog cani;

    public pkv(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.cani = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nwx nwx2 = new nwx();
        nwx2.setCurrentDirectory(new lqo(SFVendorTrainerDialog.calb));
        int n = nwx2.showOpenDialog(this.cani.bwdk);
        if (n == 0 && nwx2.tfa() != null) {
            this.cani.abz(nwx2.tfa());
        }
    }
}

