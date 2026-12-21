// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ooc
implements ActionListener {
    final /* synthetic */ ony bxuj;

    ooc(ony ony2) {
        this.bxuj = ony2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxuj.acl(actionEvent);
    }
}

