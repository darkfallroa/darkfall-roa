// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jvv
extends esw {
    private SFGUID ckF = null;
    private SFVector3 Position = null;
    private boolean jSP = false;
    private float emK = 100.0f;
    private SFGUID ab = null;
    private Random ipC = new Random();
    private int emL = 0;

    public jvv(SFVector3 sFVector3, boolean bl2, float f2) {
        assert (sFVector3 != null);
        this.Position = sFVector3;
        this.jSP = bl2;
        this.emK = f2;
    }

    public void shutdown() {
        if (this.ab != null) {
            this.bBB();
        }
        if (this.ckF != null) {
            this.sendObjectRemoveRequest();
        }
    }

    public void cH(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.ckF != null) {
            this.cJ(sFVector3);
        }
    }

    public boolean bVg() {
        if (this.jSP) {
            return this.ckF != null && this.ab != null;
        }
        return this.ckF != null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cI(this.Position);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 1: {
                exm exm2 = (exm)sFResourceResponseBase;
                this.ckF = exm2.aj();
                if (!this.jSP) break;
                this.bVj();
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                fwe fwe2 = (fwe)sFResponseBase;
                this.ab = fwe2.ckF;
                break;
            }
            case 530: {
                break;
            }
            case 531: {
                break;
            }
            case 4865: {
                break;
            }
            case 6144: {
                om om2 = (om)sFResponseBase;
                this.MessageDelegator.gA(om2.pt);
                break;
            }
            case 6145: {
                anr anr2 = (anr)sFResponseBase;
                this.b(anr2);
                break;
            }
        }
    }

    public void bVh() {
        jei jei2 = new jei(new SFVector3(this.ipC.nextFloat(), this.ipC.nextFloat(), this.ipC.nextFloat()));
        lou lou2 = (lou)this.MessageDelegator.ef(2821);
        lou2.i(this.GUID);
        lou2.vp(0);
        lou2.lpx = this.Position;
        lou2.dvV = jei2.cx(new SFVector3(0.0f, 1.0f, 0.0f));
        lou2.lpy = jei2.cx(new SFVector3(0.0f, 0.0f, 1.0f));
        lou2.dpc = 2.0f;
        lou2.liF = izc.iy(60.0f);
        lou2.eiK = new SFGUID[]{this.ckF};
        this.MessageDelegator.a(lou2);
    }

    public void FU(int n2) {
        while (this.emL < n2) {
            this.bVi();
        }
    }

    private void bVi() {
        SFGUID sFGUID;
        ++this.emL;
        jei jei2 = new jei(new SFVector3(this.ipC.nextFloat(), this.ipC.nextFloat(), this.ipC.nextFloat()));
        jdj jdj2 = (jdj)this.MessageDelegator.ef(2308);
        jdj2.ada = this.GUID;
        jdj2.jse = false;
        jdj2.awP = false;
        jdj2.dt = bvd.cVR;
        jdj2.kre = false;
        jdj2.V = true;
        jdj2.eQ = sFGUID = this.MessageDelegator.DT();
        jdj2.GUID = sFGUID;
        jdj2.bT = this.GUID;
        jdj2.Position = this.Position;
        jdj2.Rotation = jei2;
        jdj2.StartDirection = jei2.cx(new SFVector3(0.0f, 1.0f, 0.0f));
        jdj2.eR = 200.0f;
        jdj2.eS = 10.0f;
        jdj2.jwz = 50.0f;
        jdj2.eT = (float)this.MessageDelegator.yx().TotalTime;
        jdj2.eX = true;
        jdj2.eY = false;
        jdj2.fa = false;
        jdj2.fb = new SFGUID[]{this.ckF};
        jdj2.fc = true;
        jdj2.fd = true;
        this.MessageDelegator.a(jdj2);
    }

    private void b(anr anr2) {
        gxa gxa2 = (gxa)this.MessageDelegator.ef(2310);
        gxa2.ada = this.GUID;
        gxa2.jse = false;
        gxa2.awP = false;
        gxa2.GUID = anr2.pt;
        gxa2.dt = anr2.ckF;
        gxa2.kre = false;
        gxa2.V = false;
        this.MessageDelegator.a(gxa2);
        --this.emL;
    }

    private void cI(SFVector3 sFVector3) {
        assert (this.GUID != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(8);
        adf2.i(this.GUID);
        adf2.bt("prop/all/all_bed001.xml");
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(sFVector3);
        adf2.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
        adf2.setObjectType(lft.kYH);
        this.MessageDelegator.a(adf2);
    }

    private void sendObjectRemoveRequest() {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.i(this.GUID);
        dyu2.ey(false);
        dyu2.mP(false);
        dyu2.aMl = dyu.aMk;
        dyu2.bT = this.ckF;
        this.MessageDelegator.a(dyu2);
    }

    private void cJ(SFVector3 sFVector3) {
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.i(this.GUID);
        bog2.ey(false);
        bog2.mP(false);
        bog2.cIB = 8;
        bog2.cIC = sFVector3.x;
        bog2.cID = sFVector3.y;
        bog2.cIE = sFVector3.z;
        bog2.cym = 0.0f;
        bog2.cyn = 0.0f;
        bog2.cyo = 0.0f;
        bog2.cIF = 1.0f;
        bog2.c(this.ckF);
        this.MessageDelegator.a(bog2);
    }

    private void bVj() {
        assert (this.ckF != null);
        eij eij2 = (eij)this.MessageDelegator.ef(531);
        eij2.i(this.GUID);
        eij2.ey(true);
        eij2.mP(false);
        eij2.wE = true;
        eij2.V = true;
        eij2.aa = false;
        eij2.ab = bvd.cUz;
        eij2.OuterRadius = this.emK;
        eij2.dzd = this.ckF;
        this.MessageDelegator.a(eij2);
    }

    private void bBB() {
        assert (this.ab != null);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.i(this.GUID);
        agc2.ey(false);
        agc2.mP(false);
        agc2.a(this.ab);
        this.MessageDelegator.a(agc2);
    }
}

