// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lem
extends guh {
    private bv kVV = null;
    private float kVW = 0.0f;
    private float kVX = 0.0f;
    private SFGUID kVY = null;
    private SFGUID kVZ = null;
    private SFGUID kWa = null;
    private jei kWb = new jei();
    private SFVector3 kWc = new SFVector3();
    private static float emH = 0.06666667f;
    private float kWd = 0.0f;
    private cjd kWe = null;
    private cjd kWf = null;
    List kWg = kvs.cgy();
    SFGUID kWh = null;

    public lem() {
        super(false);
        if (!hip.bqy() || hip.bqA()) {
            this.kWe = new cjd(false);
            this.kWf = new cjd(false);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.kWe != null) {
            this.kWe.cleanUp();
        }
        if (this.kWf != null) {
            this.kWf.cleanUp();
        }
        for (SFGUID sFGUID : this.kWg) {
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = sFGUID;
            this.MessageDelegator.w(cvu2);
        }
        this.kWg.clear();
        if (this.kWh != null) {
            cvu cvu3 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
            cvu3.eer = 1;
            cvu3.kl = this.kWh;
            this.MessageDelegator.w(cvu3);
            this.kWh = null;
        }
    }

    private SFGUID ik(SFGUID sFGUID) {
        return bvd.i(sFGUID, this.lf);
    }

    @Override
    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    public void mA(SFGUID sFGUID) {
        if (this.bjD() == null) {
            return;
        }
        if (this.bjD().akQ() > 0) {
            this.kWh = this.MessageDelegator.bk(bvd.cZb);
            gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
            gmp2.SpecialEffectType = this.bjD().akQ();
            gmp2.kl = this.kWh;
            gmp2.TargetObjectGUID = this.bu().getGUID();
            gmp2.TargetPosition = this.bu().getPosition();
            gmp2.SourceObjectGUID = sFGUID;
            gmp2.hsW = 1;
            this.MessageDelegator.w(gmp2);
        }
    }

    public void ckG() {
        if (this.kWh != null) {
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = this.kWh;
            this.MessageDelegator.w(cvu2);
            this.kWh = null;
        }
    }

    @Override
    protected void q() {
        super.q();
        cvt cvt2 = (cvt)hsj.bvV().get(this.br());
        if (cvt2 == null) {
            assert (false) : "No CannonInfo for this: " + this.getResourceName();
            return;
        }
        this.a(cvt2);
        if (this.kWe != null) {
            this.kWe.setMessageDelegator(this.MessageDelegator);
            this.kWe.b(this.bu());
            this.kWe.e("AttachPoint_Gun Damage 01", 10, this.hGq.akz());
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            if (efr2 != null) {
                this.kWe.c(efr2, f2);
            }
        }
    }

    @Override
    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, jei jei2, bdf bdf2) {
        dqc dqc2;
        this.kVY = sFGUID;
        this.kVZ = sFGUID2;
        this.kWa = sFGUID3;
        super.a(sFGUID, sFGUID2, sFGUID3, sFVector3, jei2, bdf2);
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 != null && (dqc2 = (dqc)map2.get("AttachPoint_Gun Base Gun")) != null) {
            this.m(dqc2.kD());
            this.a(new jei(dqc2.getRotation()));
        }
        if (this.kWf != null) {
            this.kWf.setMessageDelegator(this.MessageDelegator);
            this.kWf.b(bdf2);
            this.kWf.e("AttachPoint_Gun Damage 01", 10, this.hGq.akz());
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            if (efr2 != null) {
                this.kWf.c(efr2, f2);
            }
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        if (efr2.getType() == 352) {
            this.f(efr2);
        }
        super.a(efr2, f2);
    }

    private void f(efr efr2) {
        float f2 = this.aup().ps(352);
        if (this.kWe != null) {
            this.kWe.c(efr2, f2);
        }
        if (this.kWf != null) {
            this.kWf.c(efr2, f2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.kVV != null) {
            if (this.kVY == null) {
                return;
            }
            this.kVV.a((float)sFGameTime.FrameTime);
            SFVector3 sFVector3 = new SFVector3(this.kVV.aC(), this.kVV.aB(), 0.0f);
            if (!sFVector3.equals(this.kWc)) {
                jei jei2;
                this.kWc = new SFVector3(sFVector3);
                SFVector3 sFVector32 = this.iW().bPb();
                sFVector3.add(sFVector32);
                this.kWb = jei2 = new jei(sFVector3);
                clc clc2 = (clc)this.MessageDelegator.ef(778);
                clc2.jse = false;
                clc2.awP = false;
                clc2.DeltaRot = jei2;
                clc2.RelationGUID = this.kVY;
                clc2.amv = this.kVZ;
                clc2.amw = this.kWa;
                clc2.DeltaPos = this.iV();
                clc2.ada = this.getGUID();
                clc2.dIO = 256;
                this.MessageDelegator.a(clc2);
            }
        }
        this.rd();
    }

    private void ae(SFGameTime sFGameTime) {
        if ((double)(this.kWd + emH) > sFGameTime.TotalTime) {
            return;
        }
        this.kWd = (float)sFGameTime.TotalTime;
        this.vm = true;
        at at2 = (at)this.MessageDelegator.a(777, this.getGUID(), this.ik(this.getGUID()));
        at2.Rotation = this.kWb;
        this.MessageDelegator.w(at2);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        this.vk = sFVector3;
        this.vl = jei2;
        this.ae(this.MessageDelegator.yx());
    }

    private void rd() {
        if (this.gRN) {
            return;
        }
        if (this.hGq == null) {
            return;
        }
        if (this.hGq.akH()) {
            this.gRN = true;
            return;
        }
        if (this.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Gun Camera");
        assert (dqc2 != null);
        this.vn = dqc2.kD();
        this.vp = new jei(dqc2.getRotation());
        this.gRN = true;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    public boolean aWo() {
        return this.hGr + this.hGo < this.MessageDelegator.yx().TotalTime;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8452: {
                if (!this.aWo()) break;
                if (this.vl == null) {
                    return;
                }
                if (this.vk == null) {
                    return;
                }
                jqs jqs2 = (jqs)this.MessageDelegator.a(8452, this.getGUID(), bvd.i(this.getGUID(), this.lf));
                jqs2.Rotation = this.vl;
                jqs2.Position = this.vk;
                this.MessageDelegator.d(jqs2);
                this.hGr = this.MessageDelegator.yx().TotalTime;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean akH() {
        assert (this.hGq != null);
        return this.hGq.akH();
    }

    @Override
    public void je() {
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.jse = false;
        clc2.awP = false;
        clc2.DeltaRot = this.iW();
        clc2.RelationGUID = this.kVY;
        clc2.amv = this.kVZ;
        clc2.amw = this.kWa;
        clc2.DeltaPos = this.iV();
        clc2.ada = this.getGUID();
        clc2.dIO = 256;
        this.MessageDelegator.a(clc2);
        this.kVV = new bv();
        assert (this.hGq != null);
        this.kVV.f(this.hGq.akq());
        this.kVV.k(this.hGq.akp());
        this.kVV.l(this.hGq.akm());
        this.kVV.g(this.hGq.akm());
        this.kVV.m(this.hGq.akm());
        this.kVV.h(this.hGq.akm());
        this.kVV.e(this.hGq.ako());
        this.kVV.j(this.hGq.ako());
        float f2 = 40.0f;
        this.kVV.d(f2);
        this.kVV.i(f2);
        um um2 = (um)this.bu();
        assert (um2.nV() != null);
        um2.nV().Rw();
        this.kVW = 0.0f;
        this.kVX = 0.0f;
    }

    @Override
    public void jf() {
        this.kVV = null;
        um um2 = (um)this.bu();
        if (um2 == null) {
            return;
        }
        if (um2.nV() == null) {
            return;
        }
        um2.nV().Rx();
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.jse = false;
        clc2.awP = false;
        clc2.DeltaRot = this.iW();
        clc2.RelationGUID = this.kVY;
        clc2.amv = this.kVZ;
        clc2.amw = this.kWa;
        clc2.DeltaPos = this.iV();
        clc2.ada = this.getGUID();
        clc2.dIO = 256;
        this.MessageDelegator.a(clc2);
    }

    @Override
    public void n(SFVector3 sFVector3) {
    }

    @Override
    public void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (this.kVV != null) {
            float f2 = sFVector32.y;
            float f3 = sFVector32.x;
            this.kVX = sFVector32.y;
            this.kVW = sFVector32.x;
            this.kVV.b(f2);
            this.kVV.c(f3);
        }
    }
}

