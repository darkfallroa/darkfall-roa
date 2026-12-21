// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dpv
extends dpx
implements bbj,
cgj {
    protected float ypo = 1.0f;
    protected float ypp = 500.0f;
    protected int ypq = 0;
    protected int ypr = 0;
    protected float yps = 0.7853982f;
    protected float ypt = 1.3f;
    protected float ypu = 1.15f;
    protected float ypv = 0.025f;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected nir Rotation = new nir();
    protected float ypw = 0.0f;
    protected float ypx = 0.0f;
    protected float[] ypy;
    protected float[] ypz;
    protected SFVector3 avv = new SFVector3(0.0f, 0.0f, 0.0f);
    protected SFVector3 Direction = new SFVector3(0.0f, 0.0f, 1.0f);
    protected int yqa = 0;
    protected int yqb = 0;
    protected SFVector3 yqc = new SFVector3();
    private SFVector3 yqd = new SFVector3();
    protected nir yqe = new nir();
    private SFClientStateInfo yqf = null;
    protected Map ppd = ner.rzk();
    private double azy = 0.0;

    public dpv() {
        this.ObjectType = 3;
    }

    public float jhf() {
        return this.ypo;
    }

    public void aod(float f) {
        this.ypo = f;
    }

    public float jhg() {
        return this.ypp;
    }

    public void aoe(float f) {
        this.ypp = f;
    }

    public int jhh() {
        return this.ypq;
    }

    public void ccr(int n) {
        this.ypq = n;
    }

    public int jhi() {
        return this.ypr;
    }

    public void ccs(int n) {
        this.ypr = n;
    }

    public float jhj() {
        return this.yps;
    }

    public void aof(float f) {
        this.yps = f;
    }

    public float jhk() {
        return this.ypt;
    }

    private void aog(float f) {
        this.ypt = f;
    }

    public float jhl() {
        return this.ypu;
    }

    private void aoh(float f) {
        this.ypu = f;
    }

    public float jhm() {
        return this.ypv;
    }

    private void aoi(float f) {
        this.ypv = f;
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    @Override
    public nir getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new nir(this.Rotation);
    }

    @Override
    public void setRotation(nir nir2) {
        this.Rotation = new nir(nir2);
        nir nir3 = new nir(this.Rotation);
        nir3.sho();
        assert (nir3.shl()) : "Not unit quaternion: " + String.valueOf(nir3);
        nsk nsk2 = new nsk(nir3);
        this.Direction = nsk2.akl(new SFVector3(0.0f, 0.0f, 1.0f));
        this.Direction.normalize();
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public int jhp() {
        return this.yqa;
    }

    public void cct(int n) {
        this.yqa = n;
    }

    public int jhq() {
        return this.yqb;
    }

    public void ccu(int n) {
        this.yqb = n;
    }

    public SFVector3 jhr() {
        return this.yqc;
    }

    public void aft(SFVector3 sFVector3) {
        this.yqc = sFVector3;
    }

    public void afu(SFVector3 sFVector3) {
        this.yqc.add(sFVector3);
    }

    public nir jhs() {
        return this.yqe;
    }

    public void abk(nir nir2) {
        this.yqe = nir2;
    }

    public void abl(nir nir2) {
        this.yqe.aco(nir2);
        this.yqe.normalize();
        nir nir3 = new nir(this.getRotation());
        nir3.aco(this.yqe);
        nir3.normalize();
    }

    public SFVector3 jht() {
        SFVector3 sFVector3 = this.getPosition();
        sFVector3.add(this.yqc);
        return sFVector3;
    }

    public nir jhu() {
        nir nir2 = this.getRotation();
        nir2.aco(this.yqe);
        return nir2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.jhr().isAbsoluteZero() || !this.yqd.isAbsoluteZero()) {
            this.abw(sFGameTime);
            this.yqd = this.yqc;
            this.aft(new SFVector3());
        }
        if (SFDarkfallConfig.bpli) {
            nir nir2 = new nir(this.getRotation());
            this.abn(nir2);
        }
        this.jhx();
    }

    private void abw(SFGameTime sFGameTime) {
        mkw mkw2;
        Object object;
        if (SFDarkfallConfig.sam()) {
            return;
        }
        if (this.yqf.kao()) {
            assert (net.CameraRelationGUID != null);
            object = new SFVector3(this.yqf.kar());
            ((SFVector3)object).add(this.jhr());
            mkw2 = (mkw)this.MessageDelegator.aae(773);
            mkw2.blwz = 1024;
            mkw2.RelationGUID = net.CameraRelationGUID;
            mkw2.afs = this.GUID;
            mkw2.DeltaPos = object;
            this.MessageDelegator.aaa(mkw2);
        }
        if (this.yqf.kaw()) {
            assert (net.CameraRelationGUID != null);
            object = new SFVector3(this.yqf.kav());
            ((SFVector3)object).add(this.jhr());
            mkw2 = (mkw)this.MessageDelegator.aae(773);
            mkw2.blwz = 1024;
            mkw2.RelationGUID = net.CameraRelationGUID;
            mkw2.afs = this.GUID;
            mkw2.DeltaPos = object;
            this.MessageDelegator.aaa(mkw2);
        }
        if (this.yqf.kax() || this.yqf.kak()) {
            assert (net.bpbi != null);
            object = (mgx)this.MessageDelegator.aae(2057);
            ((mgx)object).aak(net.bpbi);
            ((mgx)object).dpd(1);
            ((mgx)object).aib(this.jhr());
            ((mfr)object).blu(this.getGUID());
            ((mhc)object).bgk(net.bbr);
            this.MessageDelegator.aaa((mfr)object);
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null) : "GUID is null!";
            this.bdt(this.GUID);
            this.Initialized = true;
            this.yqf = SFClientStateInfo.kaj();
            this.jhv();
            this.gfa();
            SFDarkfallConfig.bpiz = true;
        }
        super.initialize();
    }

    @Override
    public void cleanUp() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2049: {
                this.aaa((equ)sFMessageBase);
                break;
            }
            case 2050: {
                this.aaa((eqv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 2306: {
                mqw mqw2 = (mqw)sFResponseBase;
                this.ypy = mqw2.bmyu;
                this.ypz = mqw2.bmyw;
                SFClientStateInfo.kaj().aae(this.ypy);
                SFClientStateInfo.kaj().aaf(this.ypz);
                SFClientStateInfo.kaj().abs(this.getRotation());
                this.avv = mqw2.rny();
                break;
            }
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 516: {
                this.aaa((mtk)sFResponseBase);
                break;
            }
        }
    }

    protected void jhv() {
        this.jhw();
        this.aaw(12, false);
    }

    protected void jhw() {
        mgy mgy2 = (mgy)this.MessageDelegator.aae(2051);
        mgy2.dpe(1);
        mgy2.blu(this.GUID);
        mgy2.bgk(this.ple);
        mgy2.aod(this.ypo);
        mgy2.aoe(this.ypp);
        mgy2.ccs(this.ypr);
        mgy2.ccr(this.ypq);
        mgy2.aof(this.yps);
        mgy2.aog(this.ypt);
        mgy2.aoh(this.ypu);
        mgy2.aoi(this.ypv);
        mgy2.setActive(true);
        this.MessageDelegator.aaa(mgy2);
    }

    protected void gfa() {
        if (this.znc) {
            int n = 0;
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.blu(this.GUID);
            mnc2.dth(1);
            n = 1;
            if (SFDarkfallConfig.bpli) {
                n |= 2;
            }
            mnc2.dti(n);
            mnc2.dtj(2);
            mnc2.dtk(1);
            mnc2.ayg(true);
            mnc2.bll(this.ple);
            mnc2.bjk(true);
            mnc2.apw(this.ple);
            mnc2.apf(this.ypw);
            mnc2.apg(this.ypx);
            mnc2.axj(this.znd);
            mnc2.cby(this.zne);
            this.MessageDelegator.aaa(mnc2);
            this.ppd.put(mnc2.GUID, mnc2);
        }
    }

    protected void aaa(mtm mtm2) {
        mfr mfr2 = (mfr)this.ppd.remove(mtm2.qvs());
        if (mfr2 == null) {
            return;
        }
        int n = mfr2.bjvl;
        if (mtm2.kph() != 0) {
            if (n == 517) {
                // empty if block
            }
            return;
        }
        if (n == 517) {
            this.bby(mtm2.gau());
        }
    }

    protected void gfb() {
        if (this.znc) {
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.blu(this.GUID);
            mnc2.dth(2);
            mnc2.dtj(2);
            mnc2.bll(this.psc);
            mnc2.apw(this.GUID);
            this.MessageDelegator.aaa(mnc2);
            this.znc = false;
            this.psc = null;
        }
    }

    protected void aaa(mtk mtk2) {
        this.psd = mtk2.jcq();
        this.setPosition(mtk2.getPosition());
        if (SFDarkfallConfig.bpli) {
            // empty if block
        }
        --this.psd;
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(4);
        mnc2.dtj(2);
        mnc2.blu(this.GUID);
        mnc2.bll(this.psc);
        mnc2.apw(this.GUID);
        this.MessageDelegator.aaa(mnc2);
        chn.adn(this.getPosition());
    }

    protected void aaa(equ equ2) {
        if (this.MessageDelegator == null) {
            return;
        }
        mhb mhb2 = (mhb)this.MessageDelegator.aae(2049);
        mhb2.cqj(equ2.krd());
        mhb2.blu(this.GUID);
        mhb2.bgk(this.GUID);
        if ((equ2.krd() & 8) == 8) {
            this.setRotation(equ2.getRotation());
            mhb2.setRotation(this.getRotation());
        }
        if ((equ2.krd() & 4) == 4) {
            this.setPosition(equ2.getPosition());
            mhb2.setPosition(this.Position);
        }
        if ((equ2.krd() & 1) == 1) {
            mhb2.setPosition(equ2.getPosition());
        }
        if ((equ2.krd() & 2) == 2) {
            this.Rotation.aco(equ2.getRotation());
            mhb2.setRotation(equ2.getRotation());
        }
        if ((equ2.krd() & 0x10) == 16) {
            mhb2.agx(equ2.getPosition());
        }
        this.MessageDelegator.aaa(mhb2);
    }

    protected void aaa(eqv eqv2) {
        eqv eqv3 = (eqv)this.MessageDelegator.aap(2050, this.GUID, eqv2.aej());
        eqv3.apr = this.getRotation();
        this.MessageDelegator.abd(eqv3);
    }

    public void afv(SFVector3 sFVector3) {
        this.setPosition(new SFVector3(sFVector3));
        this.aaw(4, true);
    }

    public void aam(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.setPosition(new SFVector3(sFVector3));
        this.aab(new SFVector3(sFVector32));
        this.aaw(12, true);
    }

    public void abf(SFVector3 sFVector3, nir nir2) {
        this.setPosition(new SFVector3(sFVector3));
        this.setRotation(new nir(nir2));
        this.aaw(12, true);
    }

    public void aal(float f, float f2, float f3) {
        SFVector3 sFVector3 = new SFVector3(f2, f3, f);
        mhb mhb2 = (mhb)this.MessageDelegator.aae(2049);
        mhb2.blu(this.GUID);
        mhb2.bgk(this.GUID);
        mhb2.cqj(16);
        mhb2.agx(sFVector3);
        this.MessageDelegator.aaa(mhb2);
    }

    public void aaa(float f, float f2, float f3, nir nir2) {
        SFVector3 sFVector3 = new SFVector3(f, f2, f3);
        nir nir3 = new nir(this.getRotation());
        nir3.aco(nir2);
        nir3.normalize();
        this.setRotation(nir3);
        this.aaa(16, sFVector3, nir2, true);
    }

    public void abm(nir nir2) {
        this.setRotation(nir2);
        if (!this.Initialized) {
            return;
        }
        this.abn(this.getRotation());
    }

    protected void aaw(int n, boolean bl) {
        if (this.MessageDelegator != null) {
            this.aaa(n, this.Position, this.Rotation, bl);
        }
    }

    protected void aaa(int n, SFVector3 sFVector3, nir nir2, boolean bl) {
        if (this.MessageDelegator != null) {
            mhb mhb2 = (mhb)this.MessageDelegator.aae(2049);
            mhb2.blu(this.GUID);
            mhb2.bgk(this.GUID);
            mhb2.cqj(n);
            mhb2.setRotation(nir2);
            mhb2.setPosition(sFVector3);
            mhb2.agx(sFVector3);
            this.MessageDelegator.aaa(mhb2);
            if (bl) {
                // empty if block
            }
        }
    }

    public void jhx() {
        mgz mgz2 = (mgz)this.MessageDelegator.aae(2050);
        mgz2.bgk(this.GUID);
        mgz2.blu(this.GUID);
        mgz2.dpf(3);
        mgz2.cnd(this.yqa);
        mgz2.cne(this.yqb);
        mgz2.bjk(true);
        this.MessageDelegator.aaa(mgz2);
    }

    private void abn(nir nir2) {
        mhb mhb2 = (mhb)this.MessageDelegator.aae(2049);
        mhb2.blu(this.GUID);
        mhb2.bgk(this.GUID);
        mhb2.cqj(8);
        mhb2.setRotation(nir2);
        this.MessageDelegator.aaa(mhb2);
    }

    public SFVector3 jhy() {
        return this.Position;
    }

    public float[] jhz() {
        return this.ypy;
    }

    public float[] jia() {
        return this.ypz;
    }

    @Override
    public SFVector3 cob() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.shq();
    }

    @Override
    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
    }
}

