// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class smh
implements ndf {
    static final /* synthetic */ boolean cxfa;
    final /* synthetic */ lnp cxfb;

    smh(lnp lnp2) {
        this.cxfb = lnp2;
    }

    public final void acp(SFMessageBase sFMessageBase) {
        if (!cxfa && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!cxfa && sFMessageBase.ess() == null) {
            throw new AssertionError();
        }
        sFMessageBase.aal(net.bpbg);
        lnp.aac(this.cxfb).abd(sFMessageBase);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.acp((SFMessageBase)object);
    }

    static {
        cxfa = !lnp.class.desiredAssertionStatus();
    }
}

