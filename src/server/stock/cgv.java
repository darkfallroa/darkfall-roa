// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class cgv
extends drx
implements cyh {
    protected abq dDQ = null;
    protected SFGUID dDR = null;
    private SFGUID dDS = null;

    public cgv(boolean bl2) {
        super(bl2);
    }

    @Override
    public final gsz iC() {
        return this.dDQ;
    }

    public final void ex(SFGUID sFGUID) {
        this.dDR = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.dDQ != null) {
            this.dDQ.doTick(sFGameTime);
        }
    }

    public final kls adS() {
        assert (this.ServerObject);
        return (kls)this.yg();
    }

    public final float adT() {
        assert (this.isServerObject());
        kls kls2 = (kls)this.yg();
        return kls2.adT();
    }

    @Override
    public final void b(keb keb2, boolean bl2) {
        assert (keb2 != null);
        super.b(keb2, bl2);
        if (!this.ServerObject && this.dDR != null) {
            this.a(this.dDR, keb2.bXL());
        }
    }

    @Override
    public void initialize() {
        if (this.ServerObject) {
            exf exf2 = new exf();
            exf2.setType(10352);
            exf2.hL(false);
            this.aup().d(exf2);
            efr efr2 = new efr();
            efr2.setType(10512);
            efr2.cL(this.adS().ccD());
            this.aup().d(efr2);
            efr2 = new efr();
            efr2.setType(10528);
            efr2.cL(this.adS().ccE());
            this.aup().d(efr2);
        }
        super.initialize();
        if (this.ServerObject) {
            this.dDQ = new abq(this);
            this.dDQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.dDQ);
        }
    }

    @Override
    public final boolean KL() {
        return true;
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.dDQ != null) {
            this.MessageDelegator.bv(this.dDQ.getGUID());
        }
        if (!this.ServerObject) {
            this.adV();
        }
    }

    @Override
    protected void q() {
        super.q();
        if (!this.ServerObject) {
            this.adU();
        }
    }

    @Override
    protected void eT() {
        super.eT();
        if (!this.ServerObject) {
            this.adV();
        }
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 4: {
                keb keb2 = ((jrt)enm2).jOK;
                if (this.eS()) {
                    this.iH().a(keb2);
                } else {
                    this.iH().LC().b(keb2);
                    this.i(keb2);
                }
                if (this.dDR != null) {
                    this.a(this.dDR, keb2.bXL());
                }
                this.a(SFPhysicalObject$Aspects.ASPECT_OBJECT_STATE);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    private void adU() {
        assert (!this.ServerObject);
        Integer n2 = (Integer)hsj.bwF().get(this.br());
        if (n2 == null) {
            return;
        }
        this.dDS = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = this.dDS;
        gmp2.StartTime = 0.0;
        gmp2.hsU = true;
        gmp2.TargetObjectGUID = this.bu().getGUID();
        gmp2.TargetPosition = this.bu().getPosition();
        gmp2.hsW = 0;
        this.MessageDelegator.w(gmp2);
    }

    private void adV() {
        assert (!this.ServerObject);
        if (this.dDS == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.dDS;
        this.MessageDelegator.w(cvu2);
        this.dDS = null;
    }

    @Override
    public final boolean lu(int n2) {
        assert (!this.isServerObject());
        return this.atT().lu(n2);
    }

    @Override
    public final boolean lv(int n2) {
        assert (!this.isServerObject());
        return this.atT().lv(n2);
    }

    @Override
    public final boolean lw(int n2) {
        assert (!this.isServerObject());
        return this.atT().lw(n2);
    }

    @Override
    public List adW() {
        if (this.ServerObject || this.bu() == null) {
            return kvs.Il(0);
        }
        ArrayList arrayList = kvs.Il(5);
        List list = ((igg)this.bu()).bEa().bSQ();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hb hb2 = (hb)list.get(i2);
            int n3 = hb2.fk();
            int n4 = byg.kq(n3);
            if (n4 != 0x5000000) continue;
            arrayList.add(n3);
        }
        return arrayList;
    }

    @Override
    public final float LL() {
        assert (!this.isServerObject());
        return this.iH().LG();
    }

    @Override
    public final boolean lx(int n2) {
        assert (!this.isServerObject());
        return this.atT().lx(n2);
    }
}

