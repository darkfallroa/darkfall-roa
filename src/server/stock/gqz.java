// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gqz
extends hlp
implements bnz,
lct {
    protected float cvT = 1.0f;
    protected float cvU = 500.0f;
    protected int cvV = 0;
    protected int cvW = 0;
    protected float cvX = 0.7853982f;
    protected float cvY = 1.3f;
    protected float cvZ = 1.15f;
    protected float cwa = 0.025f;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected jei Rotation = new jei();
    protected float hBu = 0.0f;
    protected float hBv = 0.0f;
    protected SFVector3 GS = new SFVector3(0.0f, 0.0f, 0.0f);
    protected SFVector3 Direction = new SFVector3(0.0f, 0.0f, 1.0f);
    protected int aIK = 0;
    protected int aIL = 0;
    protected SFVector3 hBw = new SFVector3();
    private SFVector3 hBx = new SFVector3();
    protected jei hBy = new jei();
    private ltp hBz = null;
    protected Map aDg = kvs.cgz();
    private double brE = 0.0;

    public gqz() {
        this.ObjectType = 3;
    }

    public float On() {
        return this.cvT;
    }

    public void cr(float f2) {
        this.cvT = f2;
    }

    public float Oo() {
        return this.cvU;
    }

    public void cs(float f2) {
        this.cvU = f2;
    }

    public int Op() {
        return this.cvV;
    }

    public void hY(int n2) {
        this.cvV = n2;
    }

    public int Oq() {
        return this.cvW;
    }

    public void hZ(int n2) {
        this.cvW = n2;
    }

    public float Or() {
        return this.cvX;
    }

    public void ct(float f2) {
        this.cvX = f2;
    }

    public float Os() {
        return this.cvY;
    }

    private void cu(float f2) {
        this.cvY = f2;
    }

    public float Ot() {
        return this.cvZ;
    }

    private void cv(float f2) {
        this.cvZ = f2;
    }

    public float Ou() {
        return this.cwa;
    }

    private void cw(float f2) {
        this.cwa = f2;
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
    public jei getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new jei(this.Rotation);
    }

    @Override
    public void setRotation(jei jei2) {
        this.Rotation = new jei(jei2);
        jei jei3 = new jei(this.Rotation);
        jei3.bOZ();
        assert (jei3.bOY()) : "Not unit quaternion: " + jei3;
        eii eii2 = new eii(jei3);
        this.Direction = eii2.aK(new SFVector3(0.0f, 0.0f, 1.0f));
        this.Direction.normalize();
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public int bin() {
        return this.aIK;
    }

    public void xb(int n2) {
        this.aIK = n2;
    }

    public int bio() {
        return this.aIL;
    }

    public void xc(int n2) {
        this.aIL = n2;
    }

    public SFVector3 bip() {
        return this.hBw;
    }

    public void bN(SFVector3 sFVector3) {
        this.hBw = sFVector3;
    }

    public void bO(SFVector3 sFVector3) {
        this.hBw.add(sFVector3);
    }

    public jei biq() {
        return this.hBy;
    }

    public void H(jei jei2) {
        this.hBy = jei2;
    }

    public void I(jei jei2) {
        this.hBy.P(jei2);
        this.hBy.normalize();
        jei jei3 = new jei(this.getRotation());
        jei3.P(this.hBy);
        jei3.normalize();
    }

    public SFVector3 bir() {
        SFVector3 sFVector3 = this.getPosition();
        sFVector3.add(this.hBw);
        return sFVector3;
    }

    public jei bis() {
        jei jei2 = this.getRotation();
        jei2.P(this.hBy);
        return jei2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.bip().isAbsoluteZero() || !this.hBx.isAbsoluteZero()) {
            this.R(sFGameTime);
            this.hBx = this.hBw;
            this.bN(new SFVector3());
        }
        if (hip.iep) {
            jei jei2 = new jei(this.getRotation());
            this.K(jei2);
        }
    }

    private void R(SFGameTime sFGameTime) {
        bxk bxk2;
        Object object;
        if (hip.bqE()) {
            return;
        }
        if (this.hBz.cqP()) {
            assert (bvd.CameraRelationGUID != null);
            object = new SFVector3(this.hBz.cqS());
            ((SFVector3)object).add(this.bip());
            bxk2 = (bxk)this.MessageDelegator.ef(773);
            bxk2.deb = 1024;
            bxk2.RelationGUID = bvd.CameraRelationGUID;
            bxk2.ada = this.GUID;
            bxk2.DeltaPos = object;
            this.MessageDelegator.a(bxk2);
        }
        if (this.hBz.cqW()) {
            assert (bvd.CameraRelationGUID != null);
            object = new SFVector3(this.hBz.cqV());
            ((SFVector3)object).add(this.bip());
            bxk2 = (bxk)this.MessageDelegator.ef(773);
            bxk2.deb = 1024;
            bxk2.RelationGUID = bvd.CameraRelationGUID;
            bxk2.ada = this.GUID;
            bxk2.DeltaPos = object;
            this.MessageDelegator.a(bxk2);
        }
        if (this.hBz.cqX() || this.hBz.cqO()) {
            assert (bvd.cWY != null);
            object = (jwh)this.MessageDelegator.ef(2057);
            ((jwh)object).fg(bvd.cWY);
            ((jwh)object).FW(1);
            ((jwh)object).cK(this.bip());
            ((jad)object).i(this.getGUID());
            ((aeq)object).ba(bvd.cyr);
            this.MessageDelegator.a((jad)object);
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null) : "GUID is null!";
            this.fT(this.GUID);
            this.Initialized = true;
            this.hBz = ltp.cqN();
            this.bit();
            this.biv();
            hip.idj = true;
        }
        super.initialize();
    }

    @Override
    public void cleanUp() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2049: {
                this.a((aka)sFMessageBase);
                break;
            }
            case 2050: {
                this.a((kjh)sFMessageBase);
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
            case 2306: {
                cwr cwr2 = (cwr)sFResponseBase;
                this.setPosition(cwr2.getPosition());
                this.setRotation(cwr2.getRotation());
                this.GS = cwr2.ale();
                this.Direction = cwr2.alf();
                break;
            }
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 516: {
                this.a((dit)sFResponseBase);
                break;
            }
        }
    }

    protected void bit() {
        this.biu();
        this.y(12, false);
    }

    protected void biu() {
        bjn bjn2 = (bjn)this.MessageDelegator.ef(2051);
        bjn2.hX(1);
        bjn2.i(this.GUID);
        bjn2.ba(this.ckF);
        bjn2.cr(this.cvT);
        bjn2.cs(this.cvU);
        bjn2.hZ(this.cvW);
        bjn2.hY(this.cvV);
        bjn2.ct(this.cvX);
        bjn2.cu(this.cvY);
        bjn2.cv(this.cvZ);
        bjn2.cw(this.cwa);
        bjn2.setActive(true);
        this.MessageDelegator.a(bjn2);
    }

    protected void biv() {
        if (this.lCH) {
            int n2 = 0;
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.i(this.GUID);
            kef2.GS(1);
            n2 = 1;
            if (hip.iep) {
                n2 |= 2;
            }
            kef2.GT(n2);
            kef2.GU(2);
            kef2.GV(1);
            kef2.b(true);
            kef2.a(this.ckF);
            kef2.ey(true);
            kef2.eq(this.ckF);
            kef2.iA(this.hBu);
            kef2.iB(this.hBv);
            kef2.iZ(this.lCI);
            kef2.ep(this.lCJ);
            this.MessageDelegator.a(kef2);
            this.aDg.put(kef2.GUID, kef2);
        }
    }

    protected void a(fwe fwe2) {
        jad jad2 = (jad)this.aDg.remove(fwe2.gJ());
        if (jad2 == null) {
            return;
        }
        int n2 = jad2.jsf;
        if (fwe2.getResult() != 0) {
            if (n2 == 517) {
                // empty if block
            }
            return;
        }
        if (n2 == 517) {
            this.by(fwe2.Jr());
        }
    }

    protected void biw() {
        if (this.lCH) {
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.i(this.GUID);
            kef2.GS(2);
            kef2.GU(2);
            kef2.a(this.aJe);
            kef2.eq(this.GUID);
            this.MessageDelegator.a(kef2);
            this.lCH = false;
            this.aJe = null;
        }
    }

    protected void a(dit dit2) {
        this.kJx = dit2.oN();
        this.setPosition(dit2.getPosition());
        if (hip.iep) {
            // empty if block
        }
        --this.kJx;
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(4);
        kef2.GU(2);
        kef2.i(this.GUID);
        kef2.a(this.aJe);
        kef2.eq(this.GUID);
        this.MessageDelegator.a(kef2);
        len.bp(this.getPosition());
    }

    protected void a(aka aka2) {
        if (this.MessageDelegator == null) {
            return;
        }
        fhv fhv2 = (fhv)this.MessageDelegator.ef(2049);
        fhv2.qT(aka2.xV());
        fhv2.i(this.GUID);
        fhv2.ba(this.GUID);
        if ((aka2.xV() & 8) == 8) {
            this.setRotation(aka2.getRotation());
            fhv2.setRotation(this.getRotation());
        }
        if ((aka2.xV() & 4) == 4) {
            this.setPosition(aka2.getPosition());
            fhv2.setPosition(this.Position);
        }
        if ((aka2.xV() & 1) == 1) {
            fhv2.setPosition(aka2.getPosition());
        }
        if ((aka2.xV() & 2) == 2) {
            this.Rotation.P(aka2.getRotation());
            fhv2.setRotation(aka2.getRotation());
        }
        if ((aka2.xV() & 0x10) == 16) {
            fhv2.D(aka2.getPosition());
        }
        this.MessageDelegator.a(fhv2);
    }

    protected void a(kjh kjh2) {
        kjh kjh3 = (kjh)this.MessageDelegator.a(2050, this.GUID, kjh2.cC());
        kjh3.fEo = this.getRotation();
        this.MessageDelegator.w(kjh3);
    }

    public void bP(SFVector3 sFVector3) {
        this.setPosition(new SFVector3(sFVector3));
        this.y(4, true);
    }

    public void i(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.setPosition(new SFVector3(sFVector3));
        this.x(new SFVector3(sFVector32));
        this.y(12, true);
    }

    public void m(float f2, float f3, float f4) {
        SFVector3 sFVector3 = new SFVector3(f3, f4, f2);
        fhv fhv2 = (fhv)this.MessageDelegator.ef(2049);
        fhv2.i(this.GUID);
        fhv2.ba(this.GUID);
        fhv2.qT(16);
        fhv2.D(sFVector3);
        this.MessageDelegator.a(fhv2);
    }

    public void a(float f2, float f3, float f4, jei jei2) {
        SFVector3 sFVector3 = new SFVector3(f2, f3, f4);
        jei jei3 = new jei(this.getRotation());
        jei3.P(jei2);
        jei3.normalize();
        this.setRotation(jei3);
        this.a(16, sFVector3, jei2, true);
    }

    public void J(jei jei2) {
        this.setRotation(jei2);
        if (!this.Initialized) {
            return;
        }
        this.K(this.getRotation());
    }

    protected void y(int n2, boolean bl2) {
        if (this.MessageDelegator != null) {
            this.a(n2, this.Position, this.Rotation, bl2);
        }
    }

    protected void a(int n2, SFVector3 sFVector3, jei jei2, boolean bl2) {
        if (this.MessageDelegator != null) {
            fhv fhv2 = (fhv)this.MessageDelegator.ef(2049);
            fhv2.i(this.GUID);
            fhv2.ba(this.GUID);
            fhv2.qT(n2);
            fhv2.setRotation(jei2);
            fhv2.setPosition(sFVector3);
            fhv2.D(sFVector3);
            this.MessageDelegator.a(fhv2);
            if (bl2) {
                // empty if block
            }
        }
    }

    public void bix() {
        kfx kfx2 = (kfx)this.MessageDelegator.ef(2050);
        kfx2.ba(this.GUID);
        kfx2.i(this.GUID);
        kfx2.Hf(3);
        kfx2.nT(this.aIK);
        kfx2.nU(this.aIL);
        kfx2.ey(true);
        this.MessageDelegator.a(kfx2);
    }

    private void K(jei jei2) {
        fhv fhv2 = (fhv)this.MessageDelegator.ef(2049);
        fhv2.i(this.GUID);
        fhv2.ba(this.GUID);
        fhv2.qT(8);
        fhv2.setRotation(jei2);
        this.MessageDelegator.a(fhv2);
    }

    public SFVector3 biy() {
        return this.Position;
    }

    @Override
    public SFVector3 uX() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.bPb();
    }

    @Override
    public void x(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new jei(sFVector3);
        } else {
            this.Rotation.cw(sFVector3);
        }
    }
}

