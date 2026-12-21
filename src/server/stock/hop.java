// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class hop
extends KeyAdapter {
    final /* synthetic */ aoq ii;

    hop(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        int n2 = 20;
        try {
            n2 = Integer.parseInt(aoq.c(this.ii).getText());
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(0, this.getClass().getSimpleName(), "keyReleased() Bad Number = " + aoq.c(this.ii).getText());
            return;
        }
        epl epl2 = aoq.a(this.ii).Qb();
        if (epl2 != null) {
            epl2.rf(n2);
        }
    }
}

