// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jct
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jct(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = bdl.c(this.cpN).getType(bdl.b(this.cpN).getText());
        if (n2 <= 0) {
            return;
        }
        int n3 = bdl.a(this.cpN, bdl.d(this.cpN).getText());
        if (n3 <= 0) {
            return;
        }
        float f2 = bdl.b(this.cpN, bdl.e(this.cpN).getText());
        if (f2 < -1.0f || f2 > 1.0f) {
            return;
        }
        float f3 = bdl.b(this.cpN, bdl.f(this.cpN).getText());
        if (f3 <= 0.0f) {
            return;
        }
        int n4 = bdl.c(this.cpN).getType(bdl.g(this.cpN).getText());
        if (!bdl.c(this.cpN).isDescendant(n4, lft.kYb)) {
            return;
        }
        bdl.h(this.cpN).S(n2);
        bdl.h(this.cpN).aa(n3);
        bdl.h(this.cpN).aA(f2);
        bdl.h(this.cpN).aB(f3);
        bdl.h(this.cpN).cO(n4);
        bdl.a(this.cpN).aXn();
    }
}

