// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class pfz
implements ActionListener {
    final /* synthetic */ pfv caab;

    pfz(pfv pfv2) {
        this.caab = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caab.abq("Water Vessels", SFResourceConstants.uub);
    }
}

