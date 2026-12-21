// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pim
implements ActionListener {
    final /* synthetic */ pif cagp;

    pim(pif pif2) {
        this.cagp = pif2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cagp.aft(actionEvent);
    }
}

