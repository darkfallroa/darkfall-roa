// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class plk
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog caob;

    public plk(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.caob = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nwx nwx2 = new nwx();
        nwx2.setCurrentDirectory(new lqo(SFVendorTrainerDialog.calc));
        int n = nwx2.showOpenDialog(this.caob.bwdk);
        if (n == 0) {
            lqo lqo2 = nwx2.tfa();
            this.caob.abx(lqo2);
        }
    }
}

