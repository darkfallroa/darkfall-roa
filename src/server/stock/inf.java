// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class inf
extends ejd {
    private final double iYt = 20.0;
    private static final boolean iYu = true;
    private boolean vJ = true;
    private fvx iYv = null;
    private fvx iYw = null;
    private fvx iYx = null;
    private boolean iYy = false;
    private double iYz;
    private double iYA = 20.0;
    private boolean iYB = false;
    private boolean iYC = true;
    private aqk iYD;
    private bg iYE;
    private iua iYF;
    private kbh hFS;
    private ead iYG;
    private ktc iYH;
    private boolean gVS;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n2 = this.D(sFGameTime);
        if (this.vJ) {
            if (hip.ier && !hip.bqD()) {
                this.aWN();
                this.iYE.e(sFGameTime);
            }
            this.bGR();
            this.vJ = false;
            return;
        }
        if (!this.gVS) {
            if (this.bGS() && this.iYH != null) {
                this.a(this.iYH);
                this.iYH = null;
            }
            return;
        }
        if (!hip.ier) {
            return;
        }
        super.doTick(sFGameTime);
        if (this.iYC) {
            this.iYD.doTick(sFGameTime);
        }
        this.iYE.e(sFGameTime);
        if (this.iYB && this.iYv != null) {
            this.iYv.ux(n2);
            this.iYB = false;
        }
        if (this.iYv != null) {
            if (this.foz) {
                this.iYv.jh(this.foz);
                this.foz = false;
            }
            if (this.iYy) {
                this.iYv.jg(false);
            }
            if (this.iYC) {
                this.iYv.uv(n2);
            }
        }
        if (this.iYy) {
            this.iYw.jg(false);
            this.aa(sFGameTime);
        }
        if (this.iYx != null && !this.iYy && this.iYx.aWS() == ltp.ca) {
            this.a(this.iYx, (float)this.iYA);
            this.iYx = null;
        }
    }

    private void bGQ() {
    }

    private void bGR() {
        kgy kgy2 = new kgy();
        kgy2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(kgy2);
    }

    private void aa(SFGameTime sFGameTime) {
        Object object;
        apy apy2;
        apy apy3;
        int n2;
        if (!this.iYy) {
            return;
        }
        if (sFGameTime.TotalTime > this.iYz + this.iYA) {
            this.iYy = false;
            fvx fvx2 = this.iYv;
            this.iYv = this.iYw;
            this.iYw = fvx2;
            this.iYv.jg(true);
            this.iYw.jg(false);
            this.iYv.aWR();
            if (this.iYw != null) {
                this.fov.remove(this.iYw.getGUID());
                this.MessageDelegator.bv(this.iYw.getGUID());
                this.iYw = null;
            }
            return;
        }
        float f2 = (float)((sFGameTime.TotalTime - this.iYz) / this.iYA);
        f2 = izc.r(f2, 0.0f, 1.0f);
        Map map2 = null;
        if (this.iYv != null) {
            map2 = this.iYv.aWV();
            this.iYv.jg(true);
        } else {
            map2 = kvs.cgJ();
        }
        Map map3 = this.iYw.aWV();
        int n3 = this.D(sFGameTime);
        Iterator iterator = map2.keySet().iterator();
        while (iterator.hasNext()) {
            n2 = (Integer)iterator.next();
            apy3 = (apy)map2.get(n2);
            apy2 = (apy)map3.get(n2);
            if (apy2 == null) {
                if (n3 > apy3.Bp()) {
                    apy3.w(apy3.Bq());
                    this.iYv.a(apy3);
                    continue;
                }
                object = this.iYv.c(apy3.Bt(), apy3.Bq(), f2);
                if (object == null) continue;
                apy3.w(object);
                this.iYv.a(apy3);
                continue;
            }
            object = null;
            object = this.iYv.c(apy3.Bx(), apy2.Bx(), f2);
            apy3.w(object);
            if (object == null) continue;
            this.iYv.a(apy3);
        }
        iterator = map3.keySet().iterator();
        while (iterator.hasNext()) {
            n2 = (Integer)iterator.next();
            apy3 = (apy)map2.get(n2);
            apy2 = (apy)map3.get(n2);
            if (apy3 != null) continue;
            object = this.iYv.c(apy2.Bt(), apy2.Bq(), f2);
            apy2.w(object);
            if (object == null) continue;
            this.iYv.a(apy2);
        }
        this.iYv.jg(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1802: {
                if (!this.gVS) {
                    this.iYH = (ktc)sFMessageBase;
                    break;
                }
                this.a((ktc)sFMessageBase);
                break;
            }
            case 1803: {
                this.a((hvo)sFMessageBase);
                break;
            }
            case 1804: {
                this.a((kcz)sFMessageBase);
                break;
            }
            case 1805: {
                this.a((kod)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kod kod2) {
        if (kod2.kFk == null) {
            return;
        }
        fvx fvx2 = kod2.kFk;
        float f2 = kod2.kFl;
        this.a(fvx2, f2);
    }

    private void a(fvx fvx2, float f2) {
        if (fvx2 == null) {
            return;
        }
        if (this.iYy) {
            this.iYx = fvx2;
            return;
        }
        if (this.iYw != null) {
            this.fov.remove(this.iYw.getGUID());
            this.MessageDelegator.bv(this.iYw.getGUID());
            this.iYw = null;
        }
        this.iYw = fvx2;
        this.iYA = f2;
        this.iYy = true;
        this.iYz = this.MessageDelegator.yx().TotalTime;
        this.iYw.setGUID(this.MessageDelegator.DT());
        if (!this.iYw.isInitialized()) {
            this.MessageDelegator.a(this.iYw);
        }
        if (!this.iYC) {
            this.iYv.ux(0);
            this.iYw.ux(0);
        } else {
            this.iYw.uw(this.D(this.MessageDelegator.yx()));
            if (!hip.idh) {
                this.b(this.iYw);
            }
        }
        this.fov.add(this.iYw.getGUID());
        if (this.iYw.Wi() != SFEnvironment$AllowedEffects.RAIN && this.iYF != null) {
            this.iYF.mt(false);
        }
        if (this.iYw.Wi() != SFEnvironment$AllowedEffects.SNOW && this.iYG != null) {
            this.iYG.gy(false);
        }
    }

    private void a(kcz kcz2) {
        boolean bl2 = kcz2.ioR;
        if (this.iYC != kcz2.kkj) {
            this.iYC = kcz2.kkj;
            if (!this.iYC && this.iYD != null) {
                this.iYD.BD();
            }
        }
        if (bl2 == hip.ier) {
            return;
        }
        hip.ier = bl2;
        if (this.iYv == null) {
            return;
        }
        if (!bl2) {
            this.iYv.aWQ();
        } else {
            this.iYB = true;
        }
    }

    private void a(hvo hvo2) {
        if (hvo2.iCb) {
            // empty if block
        }
    }

    private void a(ktc ktc2) {
        dkh.c(0, this.getClass().getSimpleName(), "handleClientUpdateMessage() : AreaID = " + ktc2.aWS());
        fvx fvx2 = new fvx();
        fvx2.uD(ktc2.cge());
        fvx2.uC(ktc2.aWS());
        fio[] fioArray = ktc2.cgb();
        for (int i2 = 0; i2 < fioArray.length; ++i2) {
            fioArray[i2].aPh();
            fvx2.a(fioArray[i2]);
        }
        this.a(fvx2, (float)this.iYA);
        if (this.iYE != null) {
            this.iYE.ar();
        }
    }

    @Override
    public void addRelation(abg abg2) {
        if (abg2.rG().equals(this.GUID) && !abg2.rH().equals(this.GUID)) {
            kof kof2 = this.MessageDelegator.br(abg2.rH());
            if (kof2 != null && kof2 instanceof dt) {
                this.fov.add(kof2.getGUID());
            } else {
                dkh.c(4, this.getClass().getName(), "addRelation() : Object-Type not SFEnvironmentObjectInterface! Object= " + kof2);
            }
        } else {
            String string = "Cannot add Relation for Object [" + this.GUID + "]. StartPoint doesnt have matching GUID, or Endpoint has matching GUID. The Relation is: " + abg2 + ".";
            dkh.c(5, "spenefett.gamelogic.framework.object.logicobject.SFLogicObject", "addRelation() : " + string);
            assert (false) : string;
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private boolean bGS() {
        if (this.gVS) {
            return true;
        }
        dt dt2 = (dt)this.MessageDelegator.br(bvd.cYS);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYR);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYM);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYN);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYP);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYO);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYT);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYQ);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYU);
        if (dt2 == null) {
            return false;
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYV);
        if (dt2 == null) {
            return false;
        }
        this.gVS = true;
        return true;
    }

    private void aWN() {
        izm izm2 = new izm();
        izm2.setGUID(bvd.cYT);
        this.MessageDelegator.a(izm2);
        assert (bvd.cYQ != null);
        dpe dpe2 = new dpe();
        dpe2.setGUID(bvd.cYQ);
        this.MessageDelegator.a(dpe2);
        this.hFS = new kbh();
        this.hFS.setGUID(bvd.cYS);
        this.MessageDelegator.a(this.hFS);
        drw drw2 = new drw();
        drw2.setGUID(bvd.cYR);
        this.MessageDelegator.a(drw2);
        this.iYF = new iua();
        this.iYF.setGUID(bvd.cYU);
        this.MessageDelegator.a(this.iYF);
        this.iYG = new ead();
        this.iYG.setGUID(bvd.cYV);
        this.MessageDelegator.a(this.iYG);
        this.iYE = new bg();
        this.iYE.setGUID(bvd.cYZ);
        this.MessageDelegator.a(this.iYE);
        this.iYD = new aqk();
        this.iYD.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iYD);
        this.bGT();
    }

    private void bGT() {
        fvx fvx2 = new fvx();
        String string = "xml-files/object/environment/" + hip.ikO;
        btu btu2 = new btu();
        btu2.a(string, fvx2);
        fvx2.jg(true);
        fvx2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(fvx2);
        this.fov.add(fvx2.getGUID());
        this.iYv = fvx2;
        this.b(fvx2);
    }

    private void bGU() {
        fvx fvx2 = new fvx();
        String string = "xml-files/object/environment/human_cloudy.xml";
        btu btu2 = new btu();
        btu2.a(string, fvx2);
        fvx2.jg(true);
        fvx2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(fvx2);
        this.fov.add(fvx2.getGUID());
        this.iYw = fvx2;
        csf csf2 = null;
        csf2 = new csf();
        csf2.eR(57600);
        csf2.tg(360);
        csf2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        csf2.th(1);
        csf2.setValue(true);
        fvx2.a(csf2);
        csf2 = new csf();
        csf2.eR(68400);
        csf2.tg(360);
        csf2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        csf2.th(1);
        csf2.setValue(false);
        fvx2.a(csf2);
    }

    private void b(fvx fvx2) {
        Object var2_2 = null;
    }
}

