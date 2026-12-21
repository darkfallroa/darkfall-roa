// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pkz
implements ActionListener {
    final /* synthetic */ String canp;
    final /* synthetic */ SFVendorTrainerDialog canq;

    public pkz(SFVendorTrainerDialog sFVendorTrainerDialog, String string) {
        this.canq = sFVendorTrainerDialog;
        this.canp = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canq.bxg(this.canp);
    }
}

