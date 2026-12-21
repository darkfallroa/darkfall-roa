// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pkx
implements ActionListener {
    final /* synthetic */ JPanel cank;
    final /* synthetic */ String canl;
    final /* synthetic */ SFVendorTrainerDialog canm;

    public pkx(SFVendorTrainerDialog sFVendorTrainerDialog, JPanel jPanel, String string) {
        this.canm = sFVendorTrainerDialog;
        this.cank = jPanel;
        this.canl = string;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.canm.camn.remove((Component)this.cank);
        this.canm.camn.revalidate();
        this.canm.cajy.remove(this.canl);
        this.canm.uaa();
    }
}

