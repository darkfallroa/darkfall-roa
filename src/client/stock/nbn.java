// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nbn
extends AbstractAction {
    static final /* synthetic */ boolean boks;
    final /* synthetic */ nbl bokt;

    nbn(nbl nbl2) {
        this.bokt = nbl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bokt.bokl == null) {
            return;
        }
        if (!boks && this.bokt.bokl == null) {
            throw new AssertionError();
        }
        String string = this.bokt.bokl.getEffectClassName();
        mxp mxp2 = (mxp)this.bokt.bokk.get(string);
        if (mxp2 == null) {
            nhv.aav(5, "SFXMLSpecialEffectPropertyView.ChangeEffectButton", "actionPerformed() EffectPane '" + string + "' was not found.");
            return;
        }
        if (!mxp2.rxf()) {
            nhv.aav(5, "SFXMLSpecialEffectPropertyView.ChangeEffectButton", "actionPerformed() EffectPane '" + string + "' contains invalid propertyvalues.");
            return;
        }
        mxp2.aaf(this.bokt.bokl);
        this.bokt.bnxs.rvc();
    }

    static {
        boks = !nbl.class.desiredAssertionStatus();
    }
}

