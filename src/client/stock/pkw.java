// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pkw
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canj;

    public pkw(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canj = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canj.uab();
    }
}

