// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class jle
extends lmp
implements lct {
    private boolean jJJ = true;

    public jle(drx drx2) {
        super(drx2);
    }

    public void nf(boolean bl2) {
        this.jJJ = bl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20483: {
                this.a((exx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void a(exx var1);

    protected final void a(SFGUID sFGUID, mq mq2) {
        assert (sFGUID != null);
        assert (mq2 != null);
        SFGUID sFGUID2 = bvd.cVY;
        if (sFGUID.getNodeID() != this.GUID.getNodeID()) {
            sFGUID2 = bvd.i(bvd.cVY, sFGUID.getNodeID());
        }
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, sFGUID, sFGUID2);
        aqz2.RV = 4;
        aqz2.aQa = mq2;
        this.MessageDelegator.w(aqz2);
    }

    private void ng(boolean bl2) {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.i(this.GUID);
        igp2.c(this.aZn.bu().Jr());
        igp2.Cn(1);
        igp2.setCollider(bl2);
        this.MessageDelegator.a(igp2);
    }
}

