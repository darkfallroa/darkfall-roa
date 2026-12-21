// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pku
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canh;

    public pku(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canh = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canh.uad();
    }
}

