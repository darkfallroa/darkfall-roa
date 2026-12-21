// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class jcy
extends AbstractAction {
    final /* synthetic */ bdl cpN;

    jcy(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = bdl.n(this.cpN).getType(bdl.m(this.cpN).getText());
        if (n2 <= 0) {
            return;
        }
        float f2 = bdl.b(this.cpN, bdl.o(this.cpN).getText());
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = bdl.b(this.cpN, bdl.p(this.cpN).getText());
        if (f3 < 0.0f || f3 > 1.0f) {
            return;
        }
        boolean bl2 = bdl.q(this.cpN).isSelected();
        bdl.r((bdl)this.cpN).SkillType = n2;
        bdl.r((bdl)this.cpN).SkillLevel = f2;
        bdl.r((bdl)this.cpN).iVx = f3;
        bdl.r((bdl)this.cpN).jAE = bl2;
        bdl.a(this.cpN).aXn();
    }
}

