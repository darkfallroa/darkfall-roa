// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jdb
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jdb(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = bdl.c(this.cpN).getType(bdl.i(this.cpN).getText());
        if (n2 <= 0) {
            return;
        }
        int n3 = bdl.a(this.cpN, bdl.j(this.cpN).getText());
        if (n3 <= 0) {
            return;
        }
        float f2 = bdl.b(this.cpN, bdl.k(this.cpN).getText());
        if (f2 < 0.0f || f2 > 10.0f) {
            return;
        }
        bdl.l((bdl)this.cpN).ResourceType = n2;
        bdl.l((bdl)this.cpN).jW = n3;
        bdl.l((bdl)this.cpN).itE = f2;
        bdl.a(this.cpN).aXn();
    }
}

