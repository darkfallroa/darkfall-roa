// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class osk
implements ActionListener {
    final /* synthetic */ osi bypl;

    osk(osi osi2) {
        this.bypl = osi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bypl.aei(actionEvent);
    }
}

