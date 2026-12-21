// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pll
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog caoc;

    public pll(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.caoc = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JButton jButton = (JButton)actionEvent.getSource();
        JPanel jPanel = (JPanel)this.caoc.cane.get(actionEvent.getSource());
        this.caoc.canc.remove((Component)jPanel);
        this.caoc.canc.revalidate();
        this.caoc.nwo.remove(jButton.getName());
    }
}

