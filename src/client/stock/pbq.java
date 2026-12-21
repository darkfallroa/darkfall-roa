// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.darkfall.environment.SFEnvironmentControllerDialog;

public class pbq
implements ActionListener {
    final /* synthetic */ SFEnvironmentControllerDialog bzjy;

    public pbq(SFEnvironmentControllerDialog sFEnvironmentControllerDialog) {
        this.bzjy = sFEnvironmentControllerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzjy.afl(actionEvent);
    }
}

