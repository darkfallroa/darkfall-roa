// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class plf
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canw;

    public plf(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canw = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nwx nwx2 = new nwx();
        nwx2.setCurrentDirectory(new lqo(SFVendorTrainerDialog.calf));
        int n = nwx2.showOpenDialog(this.canw.bwdk);
        if (n == 0) {
            this.canw.abw(nwx2.tfa());
        }
    }
}

