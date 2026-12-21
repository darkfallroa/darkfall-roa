// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class epw
implements ActionListener {
    final /* synthetic */ fup JZ;

    epw(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (iav.iIh == null) {
            return;
        }
        if (!iav.iIh.isVisible()) {
            return;
        }
        kzr kzr2 = iav.iIh.bAF();
        lhr lhr2 = (lhr)fup.c(this.JZ).uk(4105);
        lhr2.ljA = kzr2.cjf();
        lhr2.ljB = true;
        fht fht2 = new fht(this);
        fup.c(this.JZ).a(lhr2, fht2, null);
    }
}

