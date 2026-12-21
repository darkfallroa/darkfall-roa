// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class izw
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lyq jrX;

    izw(lyq lyq2) {
        this.jrX = lyq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (lyq.b(this.jrX) == null) {
            return;
        }
        if (!s && lyq.b(this.jrX) == null) {
            throw new AssertionError();
        }
        String string = lyq.b(this.jrX).getEffectClassName();
        hcr hcr2 = (hcr)lyq.d(this.jrX).get(string);
        if (hcr2 == null) {
            dkh.c(5, "SFXMLSpecialEffectPropertyView.ChangeEffectButton", "actionPerformed() EffectPane '" + string + "' was not found.");
            return;
        }
        if (!hcr2.bKR()) {
            dkh.c(5, "SFXMLSpecialEffectPropertyView.ChangeEffectButton", "actionPerformed() EffectPane '" + string + "' contains invalid propertyvalues.");
            return;
        }
        hcr2.b(lyq.b(this.jrX));
        lyq.c(this.jrX).aXo();
    }

    static {
        s = !lyq.class.desiredAssertionStatus();
    }
}

