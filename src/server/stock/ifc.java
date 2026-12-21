// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ifc
extends gpb
implements rw {
    private iys iNQ = null;

    public ifc() {
        super(false);
    }

    @Override
    public void initialize() {
        this.iNQ = new iys();
        this.iNQ.setGUID(this.MessageDelegator.DT());
        this.iNQ.a(this);
        this.MessageDelegator.a(this.iNQ);
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4878: {
                if (this.bhC() == null) {
                    return;
                }
                this.bhC().receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void e(boolean bl2) {
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                this.tY(((kyx)enm2).Value);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    @Override
    protected final void q() {
        assert (this.iNQ != null);
        this.iNQ.bIP();
    }

    @Override
    protected final void eT() {
        assert (this.iNQ != null);
        super.eT();
        this.iNQ.ciJ();
    }
}

