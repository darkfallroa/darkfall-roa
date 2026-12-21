// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opc
implements ActionListener {
    final /* synthetic */ opa bxxm;

    opc(opa opa2) {
        this.bxxm = opa2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxxm.acl(actionEvent);
    }
}

