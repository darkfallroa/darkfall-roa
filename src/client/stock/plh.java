// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class plh
implements ActionListener {
    final /* synthetic */ JDialog cany;

    public plh(SFVendorTrainerDialog sFVendorTrainerDialog, JDialog jDialog) {
        this.cany = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cany.dispose();
    }
}

