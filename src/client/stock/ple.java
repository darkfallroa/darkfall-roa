// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class ple
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canv;

    public ple(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canv = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canv.tww();
    }
}

