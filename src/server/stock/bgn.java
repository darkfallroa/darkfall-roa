// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bgn
extends jfm {
    private aje cqW = null;
    private mp aCv = null;
    private boolean cqX = false;
    private boolean cqY = false;

    @Override
    public void lF() {
        super.lF();
    }

    @Override
    public void lG() {
        super.lG();
        this.aCv = null;
        this.cqW = null;
    }

    @Override
    protected void n(int n2, int n3) {
        khv khv2 = (khv)this.MessageDelegator.a(8449, this.getGUID(), bvd.cWv);
        khv2.ep(true);
        khv2.setPosition(this.jxW.getPosition());
        khv2.setRotation(this.jxW.getRotation());
        khv2.eu(this.getGUID());
        khv2.Hl(n2);
        khv2.j(n3);
        int n4 = guh.xz(n2);
        if (n4 <= 0) {
            dkh.c(5, "SFGunStructure", "createStructure() ERROR IN GUNRESOURCETYPE");
            return;
        }
        assert (n4 > 0);
        khv2.S(n4);
        this.MessageDelegator.w(khv2);
    }

    @Override
    protected void a(gcu gcu2) {
        assert (gcu2 instanceof mp);
        this.cqW.be(false);
        this.cqW.iY();
        this.MessageDelegator.bv(this.cqW.getGUID());
        this.MessageDelegator.bv(this.aCv.getGUID());
        super.a(gcu2);
        this.cqW = null;
        this.aCv = null;
    }

    @Override
    protected void lC() {
        super.lC();
        if (this.cqW == null) {
            dkh.c(5, "SFGunStructure", "notifyAnimationUpDone() GunServer == null");
            return;
        }
        if (this.aCv == null) {
            dkh.c(5, "SFGunStructure", "notifyAnimationUpDone() GunBase == null");
            return;
        }
        if (this.cqW.bu() == null || this.aCv.bu() == null) {
            dkh.c(5, "SFGunStructure", "notifyAnimationUpDone() MeshObjects null");
            return;
        }
        mq mq2 = new mq(-1, new eog(this.aCv.bu().getPosition()), this.aCv.bu().getRotation(), true);
        this.cqW.a(mq2, true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cqX && this.aCv.bu().isReadyToRun() && this.cqW.bu().isReadyToRun()) {
            this.cqX = false;
            this.cqW.j(this.aCv.getGUID());
            this.cqW.F(this.aCv.bu().Jr());
            this.cqW.K(this.aCv.bu().getGUID());
            this.cqW.iX();
            this.cqW.jc();
            if (this.cqY) {
                mq mq2 = new mq(-1, new eog(this.aCv.bu().getPosition()), this.aCv.bu().getRotation(), true);
                this.cqW.a(mq2, true);
                this.cqY = false;
            }
            this.jxV = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8451: {
                this.a((jnx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jnx jnx2) {
        if (jnx2.ac() < jya) {
            assert (false);
            return;
        }
        if (jnx2.bSM() == null || jnx2.bSO() == null) {
            dkh.c(5, "SFGunStructure", "handleGunCreateResponse() Gun or Base is NULL");
            this.jxV = true;
            return;
        }
        this.jxV = true;
        if (jnx2.ac() == jyb) {
            dkh.c(0, "SFBuildingStructure", "handleBuildingCreateResponse() ChaningStructureDamage");
            this.b(jnx2);
            return;
        }
        if (jnx2.ac() == jya) {
            this.a(this.aCv);
            this.aCv = null;
            this.acg = null;
            this.cqW = null;
        }
        assert (jnx2.bSM().length == 1);
        assert (jnx2.bSO().length == 1);
        this.cqW = (aje)jnx2.bSM()[0];
        this.aCv = jnx2.bSO()[0];
        this.cqW.iD();
        this.aCv.iD();
        this.cqW.c(this);
        this.acg = this.aCv;
        if (jnx2.ac() == jyd) {
            this.bPs();
            this.cqY = true;
        } else {
            this.bBS();
        }
        if (jnx2.ac() != jyd) {
            this.a(this.aCv, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
        SFVector3 sFVector3 = this.jxW.getPosition();
        this.cqW.bu().setRotation(new jei(this.jxW.getRotation()));
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        assert (this.cqW.iV() != null);
        sFVector32.add(this.cqW.iV());
        this.cqW.bu().setPosition(sFVector32);
        this.MessageDelegator.a(this.cqW);
        if (jnx2.ac() != jyd) {
            this.a(this.cqW, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            this.aCv.jo();
            this.bPt();
            this.cqW.baZ().l(352, this.jxW.bcZ());
        }
        this.cqX = true;
    }

    @Override
    public void b(gcu gcu2) {
        assert (gcu2 == this.aCv || gcu2 == this.cqW);
        if (gcu2 == this.cqW) {
            super.b(this.aCv);
        } else {
            super.b(this.aCv);
        }
    }

    private void b(jnx jnx2) {
        super.s(jnx2.bSO()[0]);
        this.cqW = (aje)jnx2.bSM()[0];
        this.aCv = jnx2.bSO()[0];
        this.cqX = true;
    }
}

