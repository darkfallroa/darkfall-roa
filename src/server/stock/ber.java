// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class ber
extends mp {
    private static final String cnE = "aaa_mount_collscheme_dead.static.SFSPHERECOLLECTIONCOLLISIONSCHEME.sfc";
    protected ehx cnF = null;
    private bay cnG = null;

    public ber(boolean bl2) {
        super(bl2);
        this.ObjectType = 86;
        this.cnF = bl2 ? new ghh((khe)this) : new brb((gvv)this);
        this.cnG = new bay(this);
    }

    public final ehx KN() {
        return this.cnF;
    }

    @Override
    public final bga iH() {
        return this.cnF;
    }

    @Override
    public final boolean KO() {
        return true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.cnF.doTick(sFGameTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cnF.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.cnF);
    }

    public final void KP() {
        if (!this.Initialized || this.ScheduledForRemoval) {
            return;
        }
        if (this.bu() == null) {
            return;
        }
        hal hal2 = (hal)this.MessageDelegator.ef(3353);
        hal2.i(this.GUID);
        hal2.c(this.bu().Jr());
        hal2.hQn = cnE;
        hal2.hQo = cnE;
        hal2.hQp = "dummy.sfc";
        hal2.hQm = true;
        this.MessageDelegator.a(hal2);
        if (this.ServerObject) {
            jne jne2 = (jne)this.MessageDelegator.a(12054, this.GUID, bvd.cVY);
            jne2.RV = 1;
            jne2.ioB = true;
            this.MessageDelegator.w(jne2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1042: {
                this.a((byb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5385: {
                this.a((oc)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.cnF.setActive(false);
        this.MessageDelegator.bv(this.cnF.getGUID());
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        ber ber2 = (ber)gcu2;
        if (this.cnF != null) {
            this.cnF.b(ber2.KN());
        }
    }

    private void a(oc oc2) {
        if (!oc2.IS) {
            return;
        }
    }

    public final void b(float f2, float f3, int n2) {
        assert (!this.ServerObject);
        assert (f2 > 0.0f);
        assert (f3 > 0.0f);
        assert (n2 > 0);
        assert (this.cnG != null);
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.iR());
        byb2.dfc = f2;
        byb2.dfd = f3;
        byb2.brT = n2;
        this.MessageDelegator.w(byb2);
        this.cnG.a(f2, f3, n2);
    }

    public final void a(float f2, float f3, int[] nArray) {
        assert (!this.ServerObject);
        assert (f2 > 0.0f);
        assert (f3 > 0.0f);
        assert (nArray != null);
        assert (this.cnG != null);
        if (nArray.length == 0) {
            return;
        }
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.iR());
        byb2.dfc = f2;
        byb2.dfd = f3;
        byb2.brU = nArray;
        this.MessageDelegator.w(byb2);
        this.cnG.a(f2, f3, nArray);
    }

    public void b(keb keb2, boolean bl2) {
    }

    private void a(byb byb2) {
        assert (this.ServerObject);
        if (this.bu() == null) {
            return;
        }
        if (byb2.dfc <= 0.0f) {
            return;
        }
        if (byb2.dfd <= 0.0f) {
            return;
        }
        float f2 = 0.0f;
        float f3 = this.aup().q(352);
        float f4 = this.aup().ps(352);
        if (byb2.brT > 0) {
            this.cnG.a(byb2.dfc, byb2.dfd, byb2.brT);
        } else {
            assert (byb2.brU != null);
            assert (byb2.brU.length > 0);
            this.cnG.a(byb2.dfc, byb2.dfd, byb2.brU);
            float f5 = this.cnG.a(byb2.dfc, byb2.dfd, byb2.brU, f3, f4);
            if (f5 > 0.0f) {
                f5 = -f5;
                int n2 = 352;
                int n3 = mk.uq;
                int n4 = arc.aQQ;
                this.a(n2, n3, this.br(), n4, f5, null);
            }
        }
    }
}

