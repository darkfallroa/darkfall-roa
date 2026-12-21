// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pky
implements ActionListener {
    final /* synthetic */ String cann;
    final /* synthetic */ SFVendorTrainerDialog cano;

    public pky(SFVendorTrainerDialog sFVendorTrainerDialog, String string) {
        this.cano = sFVendorTrainerDialog;
        this.cann = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cano.uab();
        this.cano.camr.byg(SFVendorTrainerDialog.calb + "/" + this.cann);
        this.cano.camr.aac(new lqo(SFVendorTrainerDialog.calb), new lqo(SFVendorTrainerDialog.calb + "/" + this.cann));
    }
}

