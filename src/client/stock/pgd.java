// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class pgd
implements ActionListener {
    final /* synthetic */ pfv caaf;

    pgd(pfv pfv2) {
        this.caaf = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caaf.abq("Land Vehicles", SFResourceConstants.utq);
    }
}

