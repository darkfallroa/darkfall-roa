// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dqc
extends dqd {
    private cyl yrr = null;
    private cys sor = null;
    private boolean yrs = false;
    private boolean yrt = false;

    @Override
    public void jik() {
        super.jik();
    }

    @Override
    public void dyf() {
        super.dyf();
        this.sor = null;
        this.yrr = null;
    }

    @Override
    protected void afg(int n, int n2) {
        fql fql2 = (fql)this.MessageDelegator.aap(8449, this.getGUID(), net.bozw);
        fql2.avn(true);
        fql2.setPosition(this.kwc.getPosition());
        fql2.setRotation(this.kwc.getRotation());
        fql2.bgj(this.getGUID());
        fql2.cor(n);
        fql2.blt(n2);
        int n3 = cyj.blx(n);
        if (n3 <= 0) {
            nhv.aav(5, "SFGunStructure", "createStructure() ERROR IN GUNRESOURCETYPE");
            return;
        }
        assert (n3 > 0);
        fql2.aai(n3);
        this.MessageDelegator.abd(fql2);
    }

    @Override
    protected void aaw(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cys);
        this.yrr.app(false);
        this.yrr.hlc();
        this.MessageDelegator.aoi(this.yrr.getGUID());
        this.MessageDelegator.aoi(this.sor.getGUID());
        super.aaw(sFPhysicalObject);
        this.yrr = null;
        this.sor = null;
    }

    @Override
    protected void jiu() {
        super.jiu();
        if (this.yrr == null) {
            nhv.aav(5, "SFGunStructure", "notifyAnimationUpDone() GunServer == null");
            return;
        }
        if (this.sor == null) {
            nhv.aav(5, "SFGunStructure", "notifyAnimationUpDone() GunBase == null");
            return;
        }
        if (this.yrr.gdz() == null || this.sor.gdz() == null) {
            nhv.aav(5, "SFGunStructure", "notifyAnimationUpDone() MeshObjects null");
            return;
        }
        nip nip2 = new nip(-1, new nmm(this.sor.gdz().gav()), this.sor.gdz().gax(), true);
        this.yrr.aaa(nip2, true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.yrs && this.sor.gdz().isReadyToRun() && this.yrr.gdz().isReadyToRun()) {
            this.yrs = false;
            this.yrr.axp(this.sor.getGUID());
            this.yrr.axr(this.sor.gdz().gau());
            this.yrr.axq(this.sor.gdz().getGUID());
            this.yrr.hkz();
            this.yrr.hlb();
            if (this.yrt) {
                nip nip2 = new nip(-1, new nmm(this.sor.gdz().gav()), this.sor.gdz().gax(), true);
                this.yrr.aaa(nip2, true);
                this.yrt = false;
            }
            this.ysl = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8451: {
                this.aab((fqm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(fqm fqm2) {
        if (fqm2.hqo() < yso) {
            assert (false);
            return;
        }
        if (fqm2.lda() == null || fqm2.ldb() == null) {
            nhv.aav(5, "SFGunStructure", "handleGunCreateResponse() Gun or Base is NULL");
            this.ysl = true;
            return;
        }
        this.ysl = true;
        if (fqm2.hqo() == ysp) {
            nhv.aav(0, "SFBuildingStructure", "handleBuildingCreateResponse() ChaningStructureDamage");
            this.aac(fqm2);
            return;
        }
        if (fqm2.hqo() == yso) {
            this.aaw(this.sor);
            this.sor = null;
            this.aaa(null);
            this.yrr = null;
        }
        assert (fqm2.lda().length == 1);
        assert (fqm2.ldb().length == 1);
        this.yrr = (cyl)fqm2.lda()[0];
        this.sor = fqm2.ldb()[0];
        this.yrr.htk();
        this.sor.htk();
        this.yrr.aaa(this);
        this.aaa(this.sor);
        if (fqm2.hqo() == ysr) {
            this.jjp();
            this.yrt = true;
        } else {
            this.hkp();
        }
        if (fqm2.hqo() != ysr) {
            this.aaa(this.sor, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
        SFVector3 sFVector3 = this.kwc.getPosition();
        this.yrr.gdz().aag(new nir(this.kwc.getRotation()));
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        assert (this.yrr.hle() != null);
        sFVector32.add(this.yrr.hle());
        this.yrr.gdz().ado(sFVector32);
        this.MessageDelegator.aaa(this.yrr);
        if (fqm2.hqo() != ysr) {
            this.aaa(this.yrr, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            this.sor.gxe();
            this.jjq();
            this.yrr.gvz().aac(352, this.kwc.dyj());
        }
        this.yrs = true;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject == this.sor || sFPhysicalObject == this.yrr);
        if (sFPhysicalObject == this.yrr) {
            super.aad(this.sor);
        } else {
            super.aad(this.sor);
        }
    }

    private void aac(fqm fqm2) {
        super.aax(fqm2.ldb()[0]);
        this.yrr = (cyl)fqm2.lda()[0];
        this.sor = fqm2.ldb()[0];
        this.yrs = true;
    }
}

