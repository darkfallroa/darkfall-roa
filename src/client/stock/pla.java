// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pla
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canr;

    public pla(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canr = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canr.uaa();
    }
}

