// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class izh
extends lzg
implements bnz,
lct {
    private int ResourceType = 0;
    private String jpD = null;
    protected boolean jpE = false;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected jei Rotation = new jei();
    protected boolean Visible = true;
    protected float Scale = 1.0f;
    protected gcu acg = null;
    protected float hBu = 0.0f;
    protected float hBv = 0.0f;
    protected boolean fin = false;
    protected SFGUID jpF = null;
    protected double jpG = 0.0;
    protected SFGameTime CurrentTime = new SFGameTime(0.0, 0.0, 0, 0);
    protected cdq jpH = null;
    protected jqc jpI = null;
    protected boolean jpJ = false;
    protected boolean gdW = false;
    protected boolean jpK = false;
    private final float jpL = Float.MAX_VALUE;
    private boolean jpM = false;
    private SFGUID PhysicsStateSensorGUID = null;
    private boolean jpN = false;
    private SFGUID cCO = null;
    private boolean jpO = false;
    private SFGUID cCR = null;
    private boolean jpP = false;
    private boolean aDh = false;
    private boolean dZO = true;
    private SFGUID jpQ = null;
    private boolean jpR = true;
    private boolean jpS = false;
    protected List jpT = null;
    private boolean jpU = false;
    private bfy jpV = new bfy();
    private int jpW = 0;
    private double jpX = 0.0;
    protected double jpY = 0.0;
    protected boolean jpZ = false;
    private boolean jqa = false;
    private boolean jqb = false;
    private boolean jqc = false;
    private boolean jqd = false;
    private final int jqe = 2;
    private int jqf = 0;
    private eey jqg = new eey();
    private boolean jqh = true;
    protected Map aDg = kvs.cgz();

    public izh() {
        this.ObjectType = 5;
        this.jpH = new cdq(this);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public void mz(boolean bl2) {
        this.jpE = bl2;
    }

    public gcu Jv() {
        return this.acg;
    }

    public void e(gcu gcu2) {
        this.acg = gcu2;
        if (this.acg == null) {
            this.ResourceType = 0;
            if (this.jqb) {
                return;
            }
        } else {
            this.ResourceType = this.acg.br();
        }
        if (this.jpR && this.Initialized && this.gdW) {
            this.JE();
        }
    }

    public String bLS() {
        return this.jpD;
    }

    public void oS(String string) {
        if (this.jpD == null) {
            this.jpD = string;
        } else {
            dkh.c(4, "spenefett.gamelogic.framework.object.worldobject.SFWorldMeshObject", "setDefaultShader() : Defaultshader already set!");
        }
    }

    @Override
    public final boolean isReadyToRun() {
        return this.gdW;
    }

    public final boolean bLT() {
        if (!this.jpK) {
            return true;
        }
        return this.jqg.aBB();
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public final SFVector3 Js() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ge |= 4;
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
        this.ge |= 8;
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
        this.Rotation = jei2;
        this.ge |= 8;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
        if (this.Initialized) {
            if (this.MessageDelegator != null) {
                kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
                kwa2.i(this.GUID);
                kwa2.Fs(2);
                kwa2.c(this.ckF);
                kwa2.setVisible(this.Visible);
                this.MessageDelegator.a(kwa2);
            } else {
                dkh.c(5, "SFWorldMeshObject", "setVisible() MessageDelegator is null!");
            }
        }
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        if (this.Scale != f2) {
            this.Scale = f2;
        }
    }

    public void iA(float f2) {
        this.hBu = f2;
    }

    public void iB(float f2) {
        this.hBv = f2;
    }

    public void gS(boolean bl2) {
        this.fin = bl2;
    }

    public jqc bLU() {
        return this.jpI;
    }

    public void a(jqc jqc2) {
        this.jpI = jqc2;
    }

    public boolean bLV() {
        return this.jpJ;
    }

    public void mA(boolean bl2) {
    }

    public void mB(boolean bl2) {
        this.jpK = bl2;
    }

    public void mC(boolean bl2) {
        this.jpM = bl2;
    }

    public void ks(SFGUID sFGUID) {
        this.PhysicsStateSensorGUID = sFGUID;
    }

    public void mD(boolean bl2) {
        this.jpN = bl2;
    }

    public void kt(SFGUID sFGUID) {
        this.cCO = sFGUID;
    }

    public void mE(boolean bl2) {
        this.jpO = bl2;
    }

    public void ku(SFGUID sFGUID) {
        this.cCR = sFGUID;
    }

    public void mF(boolean bl2) {
        this.jpP = bl2;
    }

    public boolean bLW() {
        return this.jpR;
    }

    public void mG(boolean bl2) {
        this.jpR = bl2;
    }

    public boolean bLX() {
        return this.jpS;
    }

    public void mH(boolean bl2) {
        this.jpS = bl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.jpK && !this.jqg.aBz()) {
            assert (this.ServerObject);
            if (this.jqg.aBv() && this.jqg.aBB()) {
                this.Position = this.jqg.aBx();
                this.Rotation = this.jqg.aBy();
                this.jqg.gP(true);
                assert (!this.gdW);
                this.gdW = true;
                this.bMd();
            }
        }
        this.CurrentTime = sFGameTime;
        if (this.jqd) {
            if (2 == this.jqf) {
                this.bLY();
                this.jqd = false;
                this.jqf = 0;
                return;
            }
            ++this.jqf;
        }
        if (this.jpZ && this.gdW) {
            double d2 = this.CurrentTime.TotalTime - this.jpY;
            this.jpY = this.CurrentTime.TotalTime;
            this.y(8, false);
            this.jpZ = false;
            this.ge = 0;
        }
        if (!this.lCH && this.CurrentTime.TotalTime > this.jpX + 1.0) {
            this.jpX = this.CurrentTime.TotalTime;
            this.jpW = 0;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.bLY();
            this.Initialized = true;
        }
    }

    private void bLY() {
        if (this.jpR) {
            if (this.ServerObject && (hip.bqD() || hip.bqA())) {
                if (this.jpK) {
                    this.bMe();
                } else {
                    this.ahY();
                }
            } else {
                this.ahX();
            }
        } else {
            this.gdW = true;
            this.ckF = null;
            this.jpH.initialize();
        }
    }

    @Override
    public void cleanUp() {
        if (this.GUID != null && !this.CleanedUp) {
            if (this.fin && this.jpF != null) {
                this.bMb();
            }
            if (this.lCH && this.aJe != null) {
                this.biw();
            }
            if (this.jpM && this.PhysicsStateSensorGUID != null) {
                this.removePhysicsStateSensor();
            }
            if (this.jpN && this.cCO != null) {
                this.Rz();
            }
            if (this.jpR) {
                this.sendObjectRemoveRequest();
            }
            if (this.jpH != null) {
                this.jpH.cleanUp();
            }
            if (this.jqg.getGUID() != null) {
                this.MessageDelegator.bv(this.jqg.getGUID());
            }
        }
        super.cleanUp();
    }

    protected void sendObjectRemoveRequest() {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.i(this.GUID);
        dyu2.eE(dyu.aMk);
        dyu2.c(this.ckF);
        this.MessageDelegator.a(dyu2);
        this.jqb = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized) : "Cannot receive Messages before Object is initialized! \n\n Message = " + sFMessageBase + "\n\n";
        if (!this.gdW) {
            if (this.jpT == null) {
                this.jpT = kvs.cgy();
            }
            this.jpT.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.caC()) {
            case 774: {
                this.a((kkf)sFMessageBase);
                break;
            }
            case 1025: {
                this.a((enl)sFMessageBase);
                break;
            }
            case 1029: {
                this.a((jjx)sFMessageBase);
                break;
            }
            case 1028: {
                this.a((djh)sFMessageBase);
                break;
            }
            case 1030: {
                this.a((caa)sFMessageBase);
                break;
            }
            case 1031: {
                this.a((eff)sFMessageBase);
                break;
            }
            case 1034: {
                this.a((dyv)sFMessageBase);
                break;
            }
            case 3330: {
                this.a((iln)sFMessageBase);
                break;
            }
            case 5635: {
                this.a((ggn)sFMessageBase);
                break;
            }
            case 6401: {
                this.a((lcf)sFMessageBase);
                break;
            }
            case 6402: {
                this.a((caf)sFMessageBase);
                break;
            }
            case 6913: {
                this.b((ahp)sFMessageBase);
                break;
            }
            case 6914: {
                this.bMw();
                break;
            }
            case 6915: {
                this.a((azu)sFMessageBase);
                break;
            }
            case 6916: {
                this.a((imp)sFMessageBase);
                break;
            }
            case 6917: {
                this.a((dyy)sFMessageBase);
                break;
            }
            case 6918: {
                this.a((dze)sFMessageBase);
                break;
            }
            case 6919: {
                this.a((jqh)sFMessageBase);
                break;
            }
            case 1032: {
                this.a((fni)sFMessageBase);
                break;
            }
            case 7430: {
                this.a((gfd)sFMessageBase);
                break;
            }
            case 11033: {
                super.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                if (this.acg != null) {
                    sFMessageBase.hD(this.acg.getGUID());
                    this.MessageDelegator.x(sFMessageBase);
                    break;
                }
                dkh.c(4, "SFWorldMeshObject", "receiveMessage() Received unknown Message: " + sFMessageBase.getClass().getName());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fni fni2) {
        int n2 = fni2.aRm();
        if ((n2 & 2) != 0) {
            this.jpV.p(fni2.LA());
        }
        if ((n2 & 4) != 0) {
            this.jpV.setPower(fni2.getPower());
        }
        if ((n2 & 8) != 0) {
            this.jpV.ce(fni2.dT());
        }
        if ((n2 & 1) != 0) {
            this.bLZ();
        }
    }

    private void bLZ() {
        if (this.ServerObject && !hip.bqE()) {
            return;
        }
        li li2 = (li)this.MessageDelegator.ef(3589);
        lkp lkp2 = this.jpV.LA().getVector4();
        lkp2.iF(this.jpV.LB());
        li2.b(lkp2);
        li2.setPower(this.jpV.getPower());
        li2.a(new lkp());
        li2.aL(0);
        li2.dK(0);
        li2.c(this.GUID);
        li2.i(this.GUID);
        li2.aK(3);
        this.MessageDelegator.a(li2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1024: {
                agy agy2 = (agy)sFResponseBase;
                int n2 = agy2.getResult();
                break;
            }
            case 1026: {
                this.a((bdj)sFResponseBase);
                break;
            }
            case 5633: {
                try {
                    mae mae2 = (mae)sFResponseBase;
                    int[] nArray = mae2.cuH();
                    String[] stringArray = mae2.cuG();
                    this.jpI = new jqc();
                    bqx bqx2 = null;
                    int n3 = mae2.cuI();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        bqx2 = new bqx();
                        bqx2.dK(i2);
                        bqx2.p(0);
                        bqx2.setShaderName(stringArray[i2]);
                        bqx2.dt(false);
                        bqx2.dL(nArray[i2]);
                        cyw cyw2 = new cyw();
                        cyw2.p(1);
                        cyw2.a(new String[0]);
                        this.jpI.c(bqx2);
                    }
                    break;
                }
                catch (ClassCastException classCastException) {
                    dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldMeshObject", "receiveResponse() : SFFile is CLASS: ->" + sFResponseBase.getClass());
                    dkh.log("SFWorldMeshObject", classCastException);
                    break;
                }
            }
            case 4868: {
                bwu bwu2 = (bwu)sFResponseBase;
                if (bwu2.getResult() != 0) {
                    dkh.c(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + bwu2.getResult());
                    break;
                }
                for (int i3 = 0; i3 < bwu2.Yl().length; ++i3) {
                    if (bwu2.Yl()[i3]) {
                        SFVector3 sFVector3 = bwu2.Ym()[i3];
                        this.Position.y = sFVector3.y;
                        this.y(8, false);
                        continue;
                    }
                    dkh.c(5, "SFWorldMeshObject", "receiveResponse() Ray didnt intersect with object! Intersectiing[" + bwu2.Yl()[i3] + "], Result=[" + bwu2.getResult() + "], Value [" + bwu2.Ym()[i3] + "]");
                }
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
            case 518: {
                this.a((hyz)sFResponseBase);
                break;
            }
            case 519: {
                this.a((wo)sFResponseBase);
                break;
            }
            case 527: {
                this.a((bcq)sFResponseBase);
                break;
            }
            case 5376: {
                this.a((cdg)sFResponseBase);
                break;
            }
            default: {
                dkh.c(0, "SFWorldMeshObject", "receiveResponse() Unknown response received: " + sFResponseBase.getClass().getName());
            }
        }
    }

    protected void a(bdj bdj2) {
        bdj bdj3 = bdj2;
        if (bdj3.getResult() != 0) {
            dkh.c(5, "SFWorldMeshObject", "receiveResponse() ObjectPosInfoRequest failed! GUID=" + this.GUID + " Mesh=" + this.ObjectDescriptionFilename);
            return;
        }
        this.setPosition(bdj3.getPosition());
        this.setRotation(bdj3.getRotation());
        dkh.c(0, this.getClass().getName(), "receiveResponse() Received ObjectPositionInfoResponse. Object [" + this.GUID + "], Position=[" + this.Position + "], Rotation=" + this.Rotation);
    }

    private void a(ggn ggn2) {
        apm apm2 = (apm)this.MessageDelegator.a(5636, this.GUID, ggn2.cC());
        this.MessageDelegator.a(ggn2, apm2);
        apm2.aNN = ggn2.bdS();
        if ((ggn2.bdS() & 1) != 0 && this.acg != null) {
            apm2.aau = this.acg.getGUID();
        }
        if ((ggn2.bdS() & 4) != 0) {
            apm2.aAX = this.ckF;
        }
        this.MessageDelegator.w(apm2);
    }

    private void a(iln iln2) {
        dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
        dkg2.ob(dkg.ets);
        dkg2.d(new SFVector3[]{new SFVector3(this.Position)});
        dkg2.c(iln2.aj());
        dkg2.i(this.GUID);
        this.MessageDelegator.a(dkg2);
        dkh.c(0, this.getClass().getName(), "Sending RayObjectContainmentRequest. Position: " + this.Position + ", RequestGUID=" + dkg2.getGUID() + ", ObjectGUID=" + dkg2.aj() + "");
    }

    private void a(jjx jjx2) {
        if (jjx2.bRR() == 3) {
            this.bMx();
            return;
        }
        if (jjx2.bRR() == 1) {
            kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
            kwa2.i(this.GUID);
            kwa2.Fs(1);
            kwa2.c(this.ckF);
            this.Scale = jjx2.getScale();
            kwa2.setScale(this.Scale);
            this.MessageDelegator.a(kwa2);
        }
        if (jjx2.bRR() == 2) {
            this.setVisible(jjx2.isVisible());
        }
    }

    private void a(djh djh2) {
        djh djh3 = (djh)this.MessageDelegator.a(1028, this.GUID, djh2.cC());
        djh3.Position = this.getPosition();
        djh3.Rotation = this.getRotation();
        this.MessageDelegator.w(djh3);
    }

    private void a(caa caa2) {
        hve hve2 = (hve)this.MessageDelegator.ef(1032);
        hve2.dq(caa2.aas());
        hve2.AY(caa2.aap());
        hve2.r(caa2.aar());
        hve2.setRotation(new SFVector3(caa2.getRotation()));
        hve2.ad(caa2.aaq());
        hve2.c(this.ckF);
        hve2.i(this.GUID);
        this.MessageDelegator.a(hve2);
        this.bMf();
    }

    private void a(eff eff2) {
        if (this.fin) {
            if (eff2.aBF()) {
                dkh.c(4, "SFWorldMeshObject", "handleObjectInterpolationMessage() Object " + this.GUID + " already uses interpolation.");
                return;
            }
            this.fin = false;
            if (this.jpF != null) {
                this.bMb();
            }
        } else {
            if (!eff2.aBF()) {
                dkh.c(4, "SFWorldMeshObject", "handleObjectInterpolationMessage() Object " + this.GUID + " does not use interpolation.");
                return;
            }
            this.fin = true;
            if (this.jpF == null) {
                this.bMa();
            }
        }
    }

    private void a(dyv dyv2) {
        assert (this.Initialized);
        if (dyv2.eKM <= 0) {
            dkh.c(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ModifyMessageType is invalid.");
            return;
        }
        if (dyv2.ResourceType <= 0) {
            dkh.c(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        if (!hsj.bvJ().contains(dyv2.ResourceType)) {
            dkh.c(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        this.ResourceType = dyv2.ResourceType;
        dkh.c(0, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType for " + this.GUID + " is '" + hsj.bvJ().getName(this.ResourceType) + "'");
        this.JE();
    }

    private void JE() {
        assert (this.jpR);
        assert (this.Initialized);
        assert (this.gdW);
        assert (this.ckF != null);
        if (this.isScheduledForRemoval()) {
            dkh.c(5, "SFWorldMeshObject", "sendObjectTypeModifyRequest() WorldMeshObject Scheduled for removal. Not modifying object");
            return;
        }
        bft bft2 = (bft)this.MessageDelegator.ef(1035);
        bft2.i(this.GUID);
        bft2.c(this.ckF);
        bft2.hu(1);
        bft2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(bft2);
    }

    private void bMa() {
        assert (this.jpF == null);
        this.jpF = this.MessageDelegator.DT();
        fpt fpt2 = (fpt)this.MessageDelegator.ef(2307);
        fpt2.i(this.GUID);
        fpt2.c(this.ckF);
        fpt2.cy(this.jpF);
        fpt2.ud(1);
        this.MessageDelegator.a(fpt2);
    }

    private void bMb() {
        assert (this.jpF != null);
        fpt fpt2 = (fpt)this.MessageDelegator.ef(2307);
        fpt2.i(this.GUID);
        fpt2.c(this.ckF);
        fpt2.cy(this.jpF);
        fpt2.ud(32768);
        this.MessageDelegator.a(fpt2);
        this.MessageDelegator.gA(this.jpF);
        this.jpF = null;
    }

    protected final void bMc() {
    }

    protected void a(enl enl2) {
        if (enl2.aEZ() == 32 || enl2.aEZ() == 33) {
            this.b(enl2);
            return;
        }
        if (null != enl2.getPosition() && enl2.getPosition().isZero() && null != enl2.getRotation() && enl2.getRotation().bPb().isZero()) {
            return;
        }
        if (this.ServerObject) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.i(this.GUID);
            bog2.c(this.ckF);
            bog2.cIB = enl2.aEZ();
            bog2.cIC = enl2.getPosition().x;
            bog2.cID = enl2.getPosition().y;
            bog2.cIE = enl2.getPosition().z;
            if (enl2.aFc()) {
                bog2.cym = this.Rotation.x;
                bog2.cyn = this.Rotation.y;
                bog2.cyo = this.Rotation.z;
                bog2.cIF = this.Rotation.jxk;
            } else {
                bog2.cym = enl2.getRotation().x;
                bog2.cyn = enl2.getRotation().y;
                bog2.cyo = enl2.getRotation().z;
                bog2.cIF = enl2.getRotation().jxk;
            }
            this.MessageDelegator.a(bog2);
            return;
        }
        if (!this.fin) {
            if (this.jqh) {
                bog bog3 = (bog)this.MessageDelegator.ef(1025);
                bog3.i(this.GUID);
                bog3.cIB = enl2.aEZ();
                bog3.c(this.ckF);
                bog3.cIC = enl2.getPosition().x;
                bog3.cID = enl2.getPosition().y;
                bog3.cIE = enl2.getPosition().z;
                bog3.cym = enl2.getRotation().x;
                bog3.cyn = enl2.getRotation().y;
                bog3.cyo = enl2.getRotation().z;
                bog3.cIF = enl2.getRotation().jxk;
                this.MessageDelegator.a(bog3);
                if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
                    assert (false) : "Contact Ricki! Cloning not supported";
                    enl enl3 = null;
                    SFGUID sFGUID = null;
                    int n2 = this.ObserverObjects.size();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        enl3 = (enl)enl2.clone();
                        sFGUID = (SFGUID)this.ObserverObjects.get(i2);
                        enl3.hD(sFGUID);
                        this.MessageDelegator.w(enl3);
                    }
                }
            } else {
                this.setPosition(enl2.getPosition());
                this.setRotation(enl2.getRotation());
            }
        } else {
            if (this.jqh) {
                if (this.jpF == null) {
                    this.bMa();
                }
                fpt fpt2 = (fpt)this.MessageDelegator.ef(2307);
                fpt2.i(this.GUID);
                fpt2.c(this.ckF);
                fpt2.cy(this.jpF);
                fpt2.ud(2 | 0x1000 | 0x2000 | 0x800 | 0x400 | 8 | 0x10);
                fpt2.iV(true);
                fpt2.bn(this.Position);
                fpt2.bo(this.uX());
                fpt2.bl(enl2.getPosition());
                fpt2.bm(enl2.getRotation().bPb());
                fpt2.gl((float)this.jpG);
                fpt2.gk((float)this.CurrentTime.TotalTime);
                this.MessageDelegator.a(fpt2);
                this.jpG = this.CurrentTime.TotalTime;
            }
            this.setPosition(enl2.getPosition());
            this.setRotation(enl2.getRotation());
        }
    }

    private void a(lcf lcf2) {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.i(this.GUID);
        igp2.c(this.ckF);
        if ((lcf2.ckr() & 4) > 0) {
            igp2.Cn(igp2.bEq() | 4);
            igp2.ae(lcf2.aau());
        }
        if ((lcf2.ckr() & 1) > 0) {
            igp2.Cn(igp2.bEq() | 1);
            igp2.setCollider(lcf2.isCollider());
            dkh.c(0, "SFWorldMeshObject", "handlePhysicsModifyObjectMessage() Setting object Collider=" + igp2.isCollider());
        }
        if ((lcf2.ckr() & 2) > 0) {
            igp2.Cn(igp2.bEq() | 2);
            igp2.hV(lcf2.LL());
        }
        if ((igp2.bEq() & 4) > 0) {
            igp2.dZ(lcf2.aaw());
            igp2.ea(lcf2.aax());
            igp2.setCapForceToXZPlane(lcf2.isCapForceToXZPlane());
            igp2.eb(lcf2.aay());
        }
        if (lcf2.bEs()) {
            igp2.mb(lcf2.bEs());
            igp2.cq(lcf2.bEt());
            igp2.hX(lcf2.bEv());
            igp2.hW(lcf2.bEu());
        }
        this.MessageDelegator.a(igp2);
    }

    private void a(caf caf2) {
        dmf dmf2 = (dmf)this.MessageDelegator.ef(3330);
        dmf2.i(this.GUID);
        dmf2.c(this.ckF);
        if ((caf2.aat() | 1) > 0) {
            dmf2.on(dmf2.arj() | 1);
            dmf2.ae(caf2.aau());
            dmf2.dZ(caf2.aaw());
            dmf2.ea(caf2.aax());
            dmf2.eb(caf2.aay());
            dmf2.ec(caf2.aaz());
        } else assert (false);
        this.MessageDelegator.a(dmf2);
    }

    private void b(enl enl2) {
        if (enl2.aEZ() == 32) {
            if (enl2.aFb() == 1) {
                SFVector3 sFVector3 = this.uX();
                sFVector3.setX(0.0f);
                sFVector3.setZ(0.0f);
                this.x(sFVector3);
                bog bog2 = (bog)this.MessageDelegator.ef(1025);
                bog2.cIB = 8;
                bog2.cIC = this.Position.x;
                bog2.cID = this.Position.y;
                bog2.cIE = this.Position.z;
                bog2.cym = this.Rotation.x;
                bog2.cyn = this.Rotation.y;
                bog2.cyo = this.Rotation.z;
                bog2.cIF = this.Rotation.jxk;
                bog2.ey(false);
                bog2.c(this.ckF);
                bog2.i(this.GUID);
                this.MessageDelegator.a(bog2);
                System.out.println("## Sending Align to XZ-PlaneMsg! Rotation:" + this.Rotation + ", Pos:" + this.Position + "");
                dkh.c(0, "##", "Sending Align to XZ-PlaneMsg! Rotation:" + this.Rotation);
                return;
            }
            if (enl2.aFb() == 2) {
                SFVector3 sFVector3 = this.uX();
                sFVector3.setX(0.0f);
                sFVector3.setZ(0.0f);
                this.x(sFVector3);
                this.y(32, false);
            } else if (enl2.aFb() == 3) {
                SFVector3 sFVector3 = this.uX();
                sFVector3.setY(0.0f);
                sFVector3.setZ(0.0f);
                this.x(sFVector3);
                this.y(32, false);
            }
        } else {
            dkh.c(4, this.getClass().getName(), ".handleAxisAlignedMovement() NOT IMPLEMENTED FOR GUID=" + this.GUID);
        }
    }

    public void u(SFVector3 sFVector3, jei jei2) {
        assert (this.acg != null);
        assert (this.acg.isServerObject());
        assert (this.GUID != null);
        if (this.ckF == null || !this.gdW) {
            dkh.c(5, "SFWorldMeshObject", "setServerPositionAndRotation() ResourceAssembled=" + this.gdW + " CurrentTime=" + this.MessageDelegator.yx());
            dkh.c(5, "SFWorldMeshObject", "setServerPositionAndRotation() GUID=" + this.GUID + " EngineGUID=" + this.ckF);
            dkh.c(5, "SFWorldMeshObject", "setServerPositionAndRotation() ServerObject=" + this.ServerObject + " FileName=" + this.ObjectDescriptionFilename);
            return;
        }
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.i(this.GUID);
        bog2.c(this.ckF);
        bog2.cIB = 8;
        bog2.cIC = sFVector3.x;
        bog2.cID = sFVector3.y;
        bog2.cIE = sFVector3.z;
        bog2.cym = jei2.x;
        bog2.cyn = jei2.y;
        bog2.cyo = jei2.z;
        bog2.cIF = jei2.jxk;
        this.MessageDelegator.a(bog2);
    }

    public void n(SFVector3 sFVector3, SFVector3 sFVector32) {
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(this.Position);
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.add(this.uX());
        this.i(sFVector33, sFVector34);
    }

    public void i(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 != null) {
            this.setPosition(sFVector3);
        }
        if (sFVector32 != null) {
            this.x(sFVector32);
        }
        this.y(8, false);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 1) {
            exm exm2 = (exm)sFResourceResponseBase;
            if (exm2.getResult() == 0) {
                this.fT(exm2.aj());
                if (this.jpK) {
                    assert (this.ServerObject);
                    this.jqg.setGUID(this.MessageDelegator.DT());
                    this.MessageDelegator.a(this.jqg);
                    this.jqg.fY(this.Jr());
                    this.jqg.fZ(this.getGUID());
                    this.jqg.l(this.Rotation);
                    this.jqg.aH(this.Position);
                    this.jqg.setObjectType(this.ResourceType);
                    this.jqg.gJ(this.jpE);
                    this.jqg.aBl();
                } else {
                    this.gdW = true;
                    this.bMd();
                }
                if (this.jpE && !this.jpK) {
                    // empty if block
                }
            } else {
                dkh.c(5, "SFWorldMeshObject", "receiveResourceResponse() Could not assemble object " + this.GUID + " DescFile='" + this.ObjectDescriptionFilename + "'");
                dkh.c(5, "SFWorldMeshObject", "receiveResourceResponse() ErrorString='" + ((exm)sFResourceResponseBase).getErrorString() + "'");
                this.MessageDelegator.bv(this.GUID);
            }
        } else {
            dkh.c(4, "SFWorldMeshObject", "receiveResourceResponse() Unknown ResourceResponseType received: " + sFResourceResponseBase.aFn());
        }
    }

    private void bMd() {
        if (this.lCH) {
            this.biv();
        }
        if (this.jpM) {
            this.RC();
        }
        if (this.jpN) {
            this.Ry();
        }
        if (this.jpO) {
            this.RA();
        }
        if (this.jpP) {
            this.bMu();
        }
        if (this.jpT != null) {
            int n2 = this.jpT.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.receiveMessage((SFMessageBase)this.jpT.get(i2));
            }
            this.jpT.clear();
            this.jpT = null;
        }
        this.jpH.initialize();
        this.mA(this.jpJ);
        if (this.jpU) {
            this.bLZ();
        }
        if (this.ServerObject && !hip.iep) {
            this.setVisible(false);
        }
        if (this.jpR && this.ResourceType > 0) {
            this.JE();
        }
    }

    protected void ahX() {
        assert (this.GUID != null);
        assert (this.ckF != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.jpS) {
            adf2.di(64);
        } else {
            adf2.di(4);
        }
        adf2.c(this.ckF);
        adf2.i(this.GUID);
        adf2.bt(this.ObjectDescriptionFilename);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(adf2);
    }

    protected void ahY() {
        assert (this.GUID != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.ckF == null) {
            adf2.di(8);
        } else {
            adf2.di(4);
            adf2.c(this.ckF);
        }
        adf2.i(this.GUID);
        adf2.bt(this.ObjectDescriptionFilename);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(adf2);
    }

    protected void bMe() {
        assert (this.GUID != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.ckF == null) {
            adf2.di(128);
        } else {
            adf2.di(64);
            adf2.c(this.ckF);
        }
        adf2.i(this.GUID);
        adf2.bt(this.ObjectDescriptionFilename);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(adf2);
    }

    private void y(int n2, boolean bl2) {
        if (this.MessageDelegator != null) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.cIC = this.Position.x;
            bog2.cID = this.Position.y;
            bog2.cIE = this.Position.z;
            bog2.cym = this.Rotation.x;
            bog2.cyn = this.Rotation.y;
            bog2.cyo = this.Rotation.z;
            bog2.cIF = this.Rotation.jxk;
            bog2.c(this.ckF);
            bog2.i(this.GUID);
            bog2.ey(bl2);
            bog2.cIB = n2;
            this.MessageDelegator.a(bog2);
        } else {
            dkh.c(0, this.getClass().getName(), "sendObjectPositionInfoRequest() : MessageDelegator is null!");
        }
    }

    protected void bMf() {
        bqd bqd2 = (bqd)this.MessageDelegator.ef(1027);
        bqd2.cLh = 3;
        bqd2.c(this.ckF);
        bqd2.i(this.GUID);
        bqd2.ey(true);
        this.MessageDelegator.a(bqd2);
    }

    protected void bMg() {
        kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
        kwa2.c(this.ckF);
        kwa2.i(this.GUID);
        kwa2.ey(false);
        kwa2.setScale(1.0f);
        dkh.c(0, "SFWorldMeshObject", "sendObjectPropertyRequest() Sending ObjectPropertyRequest.");
        this.MessageDelegator.a(kwa2);
    }

    protected void ahW() {
        if (this.GUID != null) {
            adf adf2 = (adf)this.MessageDelegator.eh(1);
            adf2.dh(1);
            adf2.di(4);
            adf2.c(this.GUID);
            adf2.i(this.GUID);
            adf2.bt(this.ObjectDescriptionFilename);
            adf2.aH(true);
            adf2.bD("");
            adf2.bC("");
            adf2.setPosition(this.Position);
            adf2.setRotation(this.Rotation);
            adf2.setObjectType(this.ResourceType);
            this.MessageDelegator.a(adf2);
            dkh.c(0, "SFWorldMeshObject", "sendResourceRequest() GUID " + this.GUID + ", GUIDLong=" + this.GUID.getGUID() + ", Pos=" + this.Position + ", Descfile=" + this.ObjectDescriptionFilename);
        } else {
            dkh.c(5, "SFWorldMeshObject", "sendResourceRequest() GUID is null for: " + this.ObjectDescriptionFilename);
        }
    }

    @Override
    protected void a(lzg lzg2) {
        super.a(lzg2);
        izh izh2 = (izh)lzg2;
        izh2.S(this.ResourceType);
        izh2.mz(this.jpE);
        izh2.setPosition(this.getPosition());
        izh2.setRotation(this.getRotation());
        izh2.setVisible(this.Visible);
        izh2.setScale(this.Scale);
        izh2.iA(this.hBu);
        izh2.iB(this.hBv);
        izh2.gS(this.fin);
        izh2.iB(this.hBv);
        izh2.oS(this.jpD);
        izh2.mA(this.jpJ);
        izh2.mB(this.jpK);
        izh2.mC(this.jpM);
        izh2.mD(this.jpN);
        izh2.mG(this.jpR);
        izh2.mH(this.jpS);
        izh2.mJ(this.jpU);
        if (this.jpV != null) {
            izh2.a(new bfy(this.jpV));
        }
    }

    @Override
    public void a(enm[] enmArray, boolean bl2) {
        if (enmArray == null) {
            dkh.c(5, "SFWorldMeshObject", "handleSubscriptionEvent() PropertyUpdates is null for object " + this.GUID);
            return;
        }
        this.jqc = false;
        for (int i2 = 0; i2 < enmArray.length; ++i2) {
            this.b(enmArray[i2]);
        }
        this.jqc = false;
        if (!(!bl2 || this.jpE || this.jpP || (this.ge & 4) <= 0 && (this.ge & 8) <= 0 || this.jpS)) {
            this.jpZ = true;
        }
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.setObjectDescriptionFilename(((cho)enm2).Value);
                break;
            }
            case 2: {
                this.setPosition(((gne)enm2).blw);
                this.jqc = true;
                break;
            }
            case 3: {
                this.setRotation(((bhw)enm2).ctt);
                this.jqc = true;
                break;
            }
            case 4: {
                this.S(((kyx)enm2).Value);
                if (!this.jpR || !this.Initialized || !this.gdW) break;
                this.JE();
                break;
            }
        }
    }

    protected void a(kkf kkf2) {
        hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
        hgf2.ey(true);
        hgf2.i(this.GUID);
        hgf2.ze(kkf2.bpA());
        hgf2.G(kkf2.jh());
        hgf2.bh(kkf2.vj());
        hgf2.bi(kkf2.vk());
        if ((hgf2.bpA() & 1) > 0) {
            dll dll2;
            hgf2.bd(kkf2.oo());
            hgf2.bT(kkf2.bpB());
            hgf2.bU(kkf2.bpC());
            hgf2.ac(kkf2.os());
            if (this.Jv() != null && this.Jv() instanceof dll && !(dll2 = (dll)this.Jv()).eS()) {
                hgf2.ac(true);
            }
        } else if ((hgf2.bpA() & 2) <= 0) assert (false);
        this.MessageDelegator.a(hgf2);
    }

    public final void bMh() {
        if (this.aJe != null) {
            dkh.c(5, "SFWorldMeshObject", "createSensorPositionalReport() Object " + this.GUID + " already has a reportsensor.");
            return;
        }
        this.lCH = true;
        this.biv();
    }

    public final void bMi() {
        if (this.aJe == null) {
            dkh.c(5, "SFWorldMeshObject", "removeSensorPositionalReport() Object " + this.GUID + " does not have a reportsensor.");
            return;
        }
        this.biw();
    }

    private void a(fwe fwe2) {
        jad jad2 = (jad)this.aDg.get(fwe2.gJ());
        if (jad2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSensorResponse() : Request is null for Response!");
            assert (false);
            return;
        }
        int n2 = jad2.jsf;
        dkh.c(0, this.getClass().getSimpleName(), "handleSensorResponse() : Got response for RequestType []. SizeOf cache = " + this.aDg.size());
        if (fwe2.getResult() != 0) {
            if (this.lCH && this.aJe == null) {
                dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() ReportSensor could not be created: " + fwe2.getResult());
            }
            assert (false);
            return;
        }
        switch (n2) {
            case 520: {
                assert (this.jpN);
                if (this.cCO != null) {
                    dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsMotionStateSensorGUID is already set.");
                    return;
                }
                this.kt(fwe2.Jr());
                break;
            }
            case 519: {
                assert (this.jpM);
                if (this.PhysicsStateSensorGUID != null) {
                    dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsStateSensorGUID is already set.");
                    return;
                }
                this.ks(fwe2.Jr());
                break;
            }
            case 527: {
                assert (this.jpO);
                if (this.cCR != null) {
                    dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsMovementSensorGUID is already set.");
                    return;
                }
                this.ku(fwe2.Jr());
                dkh.c(0, "SFWorldMeshObject", "handleSensorResponse() PhysicsMovementSensor created OK. PhysicsMovementSensorGUID=" + this.cCR);
                dkh.c(0, "SFWorldMeshObject", "handleSensorResponse() GUID=" + this.GUID + " ServerObject=" + this.ServerObject);
                break;
            }
            case 517: {
                assert (this.lCH);
                if (this.aJe != null) {
                    dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() ReportSensorGUID is already set.");
                    return;
                }
                this.by(fwe2.Jr());
                break;
            }
            default: {
                dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() Unhandled sensorresponse with RequestType=" + n2);
                dkh.c(5, "SFWorldMeshObject", "handleSensorResponse() GUID=" + this.GUID + " ServerObject=" + this.ServerObject);
            }
        }
    }

    private void biv() {
        assert (this.aJe == null);
        if (this.lCH) {
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.i(this.GUID);
            kef2.GS(1);
            kef2.GT(1 | 2);
            kef2.GU(1);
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

    private void biw() {
        assert (this.aJe != null);
        if (this.lCH) {
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.i(this.GUID);
            kef2.GS(2);
            kef2.GU(1);
            kef2.a(this.aJe);
            kef2.eq(this.ckF);
            dkh.c(0, "SFWorldMeshObject", "removeReportSensor() Removing PositionalReportSensor " + this.aJe + " from object " + this.GUID);
            this.MessageDelegator.a(kef2);
            this.lCH = false;
            this.aJe = null;
        }
    }

    protected void a(dit dit2) {
        this.kJx = dit2.oN();
        --this.kJx;
        if (this.aJe == null) {
            dkh.c(4, "SFWorldMeshObject", "handlePositionalReportResponse() ReportSensorGUID == null");
            return;
        }
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(4);
        kef2.GU(1);
        kef2.i(this.GUID);
        kef2.a(this.aJe);
        kef2.eq(this.ckF);
        this.MessageDelegator.a(kef2);
        if (this.ServerObject || !this.jpE || !dit2.getPosition().equals(this.Position)) {
            // empty if block
        }
        this.setPosition(dit2.getPosition());
        this.setRotation(dit2.getRotation());
        if (hip.iep) {
            return;
        }
        if (this.ServerObject) {
            if (this.jpE) {
                this.acg.a(this.getPosition(), this.getRotation());
            }
            aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.GUID, bvd.cVY);
            aqz2.RV = 1;
            aqz2.Position = this.getPosition();
            aqz2.Rotation = this.getRotation();
            this.MessageDelegator.d(aqz2);
        } else if (this.jpE) {
            this.acg.a(this.getPosition(), this.getRotation());
        }
    }

    public final void bMj() {
        if (this.PhysicsStateSensorGUID != null) {
            dkh.c(5, "SFWorldMeshObject", "createSensorPhysicsState() Object " + this.GUID + " already has a physicsstatesensor.");
            return;
        }
        this.jpM = true;
        this.RC();
    }

    public final void bMk() {
        if (this.PhysicsStateSensorGUID == null) {
            dkh.c(5, "SFWorldMeshObject", "removeSensorPhysicsState() Object " + this.GUID + " does not have a physicsstatesensor.");
            return;
        }
        this.removePhysicsStateSensor();
    }

    private void RC() {
        if (this.PhysicsStateSensorGUID != null) {
            dkh.c(5, "SFWorldMeshObject", "createPhysicsStateSensor() A PhysicsStateSensor has already been created.");
            return;
        }
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.i(this.GUID);
        diu2.nW(1);
        diu2.nX(1);
        diu2.b(true);
        diu2.a(this.ckF);
        diu2.ey(true);
        diu2.eq(this.ckF);
        this.MessageDelegator.a(diu2);
        this.aDg.put(diu2.GUID, diu2);
    }

    private void removePhysicsStateSensor() {
        if (this.PhysicsStateSensorGUID == null) {
            dkh.c(5, "SFWorldMeshObject", "removePhysicsStateSensor() A PhysicsStateSensor has not been created.");
            return;
        }
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.i(this.GUID);
        diu2.nW(2);
        diu2.nX(1);
        diu2.a(this.PhysicsStateSensorGUID);
        diu2.eq(this.ckF);
        dkh.c(0, "SFWorldMeshObject", "removePhysicsStateSensor() Removing PhysicsStateSensor " + this.PhysicsStateSensorGUID + " from object " + this.GUID);
        this.MessageDelegator.a(diu2);
        this.PhysicsStateSensorGUID = null;
    }

    private void a(hyz hyz2) {
        if (this.acg != null) {
            azt azt2 = new azt();
            azt2.brO = hyz2.brO;
            azt2.brP = hyz2.brP;
            azt2.brQ = hyz2.brQ;
            azt2.brR = hyz2.brR;
            azt2.brS = hyz2.brS;
            this.acg.a(azt2);
        }
    }

    public final void bMl() {
        if (this.cCO != null) {
            dkh.c(5, "SFWorldMeshObject", "createSensorPhysicsMotionState() Object " + this.GUID + " already has a physicsmotionstatesensor.");
            return;
        }
        this.jpN = true;
        this.Ry();
    }

    public final void bMm() {
        if (this.cCO == null) {
            dkh.c(5, "SFWorldMeshObject", "removeSensorPhysicsMotionState() Object " + this.GUID + " does not have a physicsmotionstatesensor.");
            return;
        }
        this.Rz();
    }

    private void Ry() {
        if (this.cCO != null) {
            dkh.c(5, "SFWorldMeshObject", "createPhysicsMotionStateSensor() A PhysicsMotionStateSensor has already been created.");
            return;
        }
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.i(this.GUID);
        jgd2.EZ(1);
        jgd2.Fa(1);
        jgd2.ep(10);
        jgd2.b(true);
        jgd2.a(this.ckF);
        jgd2.ey(true);
        jgd2.eq(this.ckF);
        jgd2.iH(0.0f);
        this.MessageDelegator.a(jgd2);
        this.aDg.put(jgd2.GUID, jgd2);
    }

    private void Rz() {
        if (this.cCO == null) {
            dkh.c(5, "SFWorldMeshObject", "removePhysicsMotionStateSensor() A PhysicsMotionStateSensor has not been created.");
            return;
        }
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.i(this.GUID);
        jgd2.EZ(2);
        jgd2.Fa(1);
        jgd2.a(this.cCO);
        jgd2.eq(this.ckF);
        dkh.c(0, "SFWorldMeshObject", "removePhysicsMotionStateSensor() Removing PhysicsMotionStateSensor " + this.cCO + " from object " + this.GUID);
        this.MessageDelegator.a(jgd2);
        this.cCO = null;
    }

    private void a(wo wo2) {
        if (this.cCO == null) {
            dkh.c(4, "SFWorldMeshObject", "handlePhysicsMotionStateSensorResponse() PhysicsMotionStateSensorGUID = null");
            return;
        }
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.i(this.GUID);
        jgd2.a(this.cCO);
        jgd2.EZ(4);
        this.MessageDelegator.a(jgd2);
        if (this.acg != null) {
            this.acg.d(wo2.getVelocity());
        }
    }

    public void bMn() {
        if (!this.isReadyToRun()) {
            dkh.c(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics on a non-assembled object");
            assert (false);
            return;
        }
        if (this.Jr() == null) {
            dkh.c(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics with no engineguid");
            assert (false);
            return;
        }
    }

    public void bMo() {
        if (!this.isReadyToRun()) {
            dkh.c(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics on a non-assembled object");
            return;
        }
        if (this.Jr() == null) {
            dkh.c(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics with no engineguid");
            return;
        }
    }

    public final void bMp() {
        if (this.cCR != null) {
            dkh.c(5, "SFWorldMeshObject", "createSensorPhysicsMovement() Object " + this.GUID + " already has a physicsmovementsensor.");
            return;
        }
        this.jpO = true;
        this.RA();
    }

    public final void bMq() {
        if (this.cCR == null) {
            dkh.c(5, "SFWorldMeshObject", "removeSensorPhysicsMovement() Object " + this.GUID + " does not have a physicsmovementsensor.");
            return;
        }
        this.RB();
    }

    private void RA() {
        if (this.cCR != null) {
            dkh.c(5, "SFWorldMeshObject", "createPhysicsMovementSensor() A PhysicsMovementSensor has already been created.");
            return;
        }
        ijh ijh2 = (ijh)this.MessageDelegator.ef(527);
        ijh2.i(this.GUID);
        ijh2.CR(1);
        ijh2.ep(100);
        ijh2.b(true);
        ijh2.a(this.ckF);
        ijh2.ey(true);
        ijh2.eq(this.ckF);
        this.MessageDelegator.a(ijh2);
        this.aDg.put(ijh2.GUID, ijh2);
    }

    private void RB() {
        if (this.cCR == null) {
            dkh.c(5, "SFWorldMeshObject", "removePhysicsMovementSensor() A PhysicsMovementSensor has not been created.");
            return;
        }
        ijh ijh2 = (ijh)this.MessageDelegator.ef(527);
        ijh2.i(this.GUID);
        ijh2.CR(2);
        ijh2.a(this.cCR);
        ijh2.eq(this.ckF);
        dkh.c(0, "SFWorldMeshObject", "removePhysicsMovementSensor() Removing PhysicsMovementSensor " + this.cCR + " from object " + this.GUID);
        this.MessageDelegator.a(ijh2);
        this.cCR = null;
    }

    private void a(bcq bcq2) {
        if (this.cCR == null) {
            dkh.c(4, "SFWorldMeshObject", "handlePhysicsMovementSensorResponse() PhysicsMovementSensorGUID = null");
            return;
        }
        if (this.acg != null) {
            mq mq2 = new mq(bcq2.IT(), bcq2.IS(), bcq2.getRotation(), bcq2.IU());
            this.acg.a(mq2);
        }
    }

    public final void bMr() {
        assert (!this.jpP);
        assert (!this.ServerObject);
        assert (!this.jpE);
        assert (this.acg != null);
        if (this.jpQ != null) {
            dkh.c(5, "SFWorldMeshObject", "createControllerAnimationStream() Object " + this.GUID + " already has an animationstream controller.");
            return;
        }
        this.jpP = true;
        if (this.gdW) {
            this.bMu();
        }
    }

    public final void mI(boolean bl2) {
        if (!this.jpP) {
            dkh.c(5, "SFWorldMeshObject", "setAnimationStreamControllerActive() EH This object isn't using AnimationStreamController.No point in activating/deactivating it: " + this.getMeshXML());
            assert (false);
            return;
        }
        if (bl2 && this.jpQ == null) {
            dkh.c(5, "SFWorldMeshObject", "setAnimationStreamControllerActive() You are trying to activate an animationstreamcontroller, where the GUID is null");
            assert (false);
            return;
        }
        if (this.jpQ != null) {
            afq afq2 = (afq)this.MessageDelegator.ef(3341);
            afq2.i(this.GUID);
            afq2.ey(false);
            afq2.mP(false);
            afq2.Type = 4;
            afq2.c(this.jpQ);
            afq2.Active = bl2;
            this.MessageDelegator.a(afq2);
            if (bl2) {
                this.bMs();
            } else {
                this.bMt();
            }
        }
    }

    private void bMs() {
        assert (this.jpP);
        assert (this.jpQ != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(1);
        igp2.i(this.GUID);
        igp2.c(this.ckF);
        igp2.setCollider(true);
        this.MessageDelegator.a(igp2);
        igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(8);
        igp2.i(this.GUID);
        igp2.c(this.ckF);
        igp2.jV(this.jpQ);
        this.MessageDelegator.a(igp2);
    }

    private void bMt() {
        assert (this.jpQ != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(1);
        igp2.i(this.GUID);
        igp2.c(this.ckF);
        igp2.setCollider(true);
        this.MessageDelegator.a(igp2);
        igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(16);
        igp2.i(this.GUID);
        igp2.c(this.ckF);
        igp2.jV(this.jpQ);
        this.MessageDelegator.a(igp2);
    }

    private void bMu() {
        assert (this.jpP);
        if (this.jpQ != null) {
            dkh.c(5, "SFWorldMeshObject", "createAnimationStreamController() An AnimationStreamController has already been created.");
            return;
        }
        afq afq2 = (afq)this.MessageDelegator.ef(3341);
        afq2.i(this.GUID);
        afq2.Type = 257;
        afq2.V = true;
        afq2.apF = this.aDh;
        afq2.apM = this.dZO;
        afq2.ey(true);
        afq2.c(this.GUID);
        this.MessageDelegator.a(afq2);
        this.aDg.put(afq2.GUID, afq2);
    }

    private void bMv() {
        assert (this.jpP);
        if (this.jpQ == null) {
            dkh.c(5, "SFWorldMeshObject", "removeAnimationStreamController() An AnimationStreamController has not been created.");
            return;
        }
        afq afq2 = (afq)this.MessageDelegator.ef(3341);
        afq2.i(this.GUID);
        afq2.Type = 2;
        afq2.c(this.jpQ);
        dkh.c(0, "SFWorldMeshObject", "removeAnimationStreamController() Removing AnimationStreamController " + this.jpQ + " for object " + this.GUID);
        this.MessageDelegator.a(afq2);
    }

    private void n(mq mq2) {
        Object object;
        assert (this.jpP);
        assert (this.jpQ != null);
        assert (mq2 != null);
        if (hip.bqA()) {
            object = mq2.jI();
            ((eog)object).x = (int)((float)((eog)object).x + 65536.0f);
            mq2 = new mq(mq2.vS, (eog)object, mq2.jJ(), mq2.vT);
        }
        object = (afq)this.MessageDelegator.ef(3341);
        ((jad)object).i(this.GUID);
        ((afq)object).Type = 8;
        ((zc)object).c(this.jpQ);
        ((afq)object).vS = mq2.vS;
        ((afq)object).apG = mq2.jI();
        ((afq)object).Rotation = mq2.jJ();
        ((afq)object).apH = mq2.vT;
        this.MessageDelegator.a((jad)object);
    }

    private void a(cdg cdg2) {
        jad jad2 = (jad)this.aDg.get(cdg2.gJ());
        if (jad2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handlePhysicsResponse() : Request is null for Response!");
            assert (false);
            return;
        }
        int n2 = jad2.jsf;
        dkh.c(0, this.getClass().getSimpleName(), "handlePhysicsResponse() : Got response for RequestType []. SizeOf cache = " + this.aDg.size());
        if (cdg2.getResult() != 0) {
            if (this.jpQ == null) {
                dkh.c(5, "SFWorldMeshObject", "handlePhysicsResponse() AnimationStreamController could not be created: " + cdg2.getResult());
            }
            assert (false);
            return;
        }
        switch (n2) {
            case 3341: {
                if (this.jpQ != null) {
                    dkh.c(5, "SFWorldMeshObject", "handlePhysicsResponse() AnimationStreamControllerGUID is already set.");
                    return;
                }
                this.jpQ = cdg2.Jr();
                this.bMs();
                break;
            }
            default: {
                dkh.c(5, "SFWorldMeshObject", "handlePhysicsResponse() Unhandled physicsresponse with RequestType=" + n2);
                dkh.c(5, "SFWorldMeshObject", "handlePhysicsResponse() GUID=" + this.GUID + " ServerObject=" + this.ServerObject);
                assert (false);
                break;
            }
        }
    }

    private void bMw() {
        ioa ioa2 = (ioa)this.MessageDelegator.ef(3586);
        ioa2.cU(7);
        ioa2.c(this.ckF);
        ioa2.i(this.GUID);
        ioa2.ey(false);
        dkh.c(0, "SFWorldMeshObject", "sendShaderInfoRequest() Sending ShaderInfoRequest for object " + this.GUID);
        this.MessageDelegator.a(ioa2);
    }

    private void b(ahp ahp2) {
        iqj iqj2 = (iqj)this.MessageDelegator.ef(3585);
        iqj2.c(this.ckF);
        iqj2.i(this.GUID);
        iqj2.dJ(ahp2.wb());
        iqj2.dL(ahp2.wd());
        iqj2.dK(ahp2.wc());
        iqj2.p(ahp2.aQ());
        iqj2.mP(true);
        iqj2.aZ(ahp2.wa());
        if (ahp2.we() && this.jpD != null) {
            iqj2.setShaderName(this.jpD);
        } else {
            iqj2.setShaderName(ahp2.kG());
        }
        this.MessageDelegator.a(iqj2);
        dkh.c(0, "SFWorldMeshObject", "handleModifyShaderMessage() GUID=" + this.GUID + " EngineGUID=" + iqj2.aj() + "ShaderName='" + iqj2.kG() + "'");
    }

    private void a(azu azu2) {
        if (azu2.lw() == 1) {
            this.mA(azu2.lx());
        } else {
            dkh.c(5, "SFWorldMeshObject", "handleShadowShaderMessage() Wrong SFModifyShadowShaderMessageType: " + azu2.lw());
        }
    }

    private void a(imp imp2) {
        if ((imp2.bGp() & 2) > 0) {
            this.c(imp2.wc(), imp2.bGq(), imp2.bGr());
        }
        if ((imp2.bGp() & 1) > 0) {
            this.h(imp2.wc(), imp2.bGs(), imp2.bGr());
        }
    }

    private void a(dyy dyy2) {
        assert (this.jpH != null);
        if (dyy2.eKU == null) {
            dkh.c(5, "SFWorldMeshObject", "handleShaderSetShaderMessage() Shaders array is null for object " + this.GUID);
            return;
        }
        bqx[] bqxArray = dyy2.eKU;
        for (int i2 = 0; i2 < bqxArray.length; ++i2) {
            this.jpH.a(bqxArray[i2]);
        }
    }

    private void a(dze dze2) {
        assert (this.jpH != null);
        if (dze2.eLf == null) {
            dkh.c(5, "SFWorldMeshObject", "handleShaderSetMaterialMessage() Materials array is null for object " + this.GUID);
            return;
        }
        cyw[] cywArray = dze2.eLf;
        for (int i2 = 0; i2 < cywArray.length; ++i2) {
            this.jpH.a(cywArray[i2]);
        }
    }

    private void a(gfd gfd2) {
        hij hij2 = new hij();
        hij2.dK(gfd2.hhR);
        hij2.o(gfd2.hhT);
        this.jpH.a(hij2);
    }

    private void a(jqh jqh2) {
        this.jpH.b(jqh2.lh, jqh2.dh, jqh2.NK);
    }

    public void a(int n2, String string, boolean bl2, int n3) {
        iqj iqj2 = (iqj)this.MessageDelegator.ef(3585);
        iqj2.i(this.GUID);
        iqj2.c(this.ckF);
        iqj2.dK(n2);
        iqj2.setShaderName(string);
        if (bl2) {
            iqj2.dJ(17);
            iqj2.aZ(true);
        } else {
            iqj2.dJ(18);
            iqj2.p(n3);
            iqj2.aZ(false);
        }
        this.MessageDelegator.a(iqj2);
    }

    public void c(int n2, int n3, String string) {
        inq inq2 = (inq)this.MessageDelegator.ef(3588);
        inq2.i(this.GUID);
        inq2.c(this.ckF);
        inq2.dK(n2);
        inq2.Dp(2);
        inq2.Dq(n3);
        inq2.nS(string);
        this.MessageDelegator.a(inq2);
    }

    public void h(int n2, String string, String string2) {
        inq inq2 = (inq)this.MessageDelegator.ef(3588);
        inq2.i(this.GUID);
        inq2.c(this.ckF);
        inq2.dK(n2);
        inq2.Dp(1);
        inq2.nT(string);
        inq2.nS(string2);
        this.MessageDelegator.a(inq2);
    }

    public void a(int n2, int n3, aca aca2) {
        Object object;
        assert (aca2 != null);
        if (aca2.hI() != null) {
            object = aca2.hI();
            ((lkp)object).x = 1.0f - ((lkp)object).x;
            ((lkp)object).z = 1.0f - ((lkp)object).z;
            ((lkp)object).jxk = 1.0f - ((lkp)object).jxk;
        }
        object = (li)this.MessageDelegator.ef(3589);
        ((jad)object).i(this.GUID);
        ((cgd)object).c(this.ckF);
        if (n2 < 0) {
            dkh.c(0, "SFWorldMeshObject", "sendModifyShaderMaterialRequest() Changing global material in " + this.GUID);
            dkh.c(0, "SFWorldMeshObject", "sendModifyShaderMaterialRequest() " + aca2);
            ((cgd)object).dK(0);
            ((li)object).aL(0);
            if (aca2.hI() != null) {
                ((li)object).aK(((li)object).hG() | 4);
                ((li)object).a(aca2.hI());
            }
            if (aca2.hJ() != null) {
                ((li)object).aK(((li)object).hG() | 1);
                ((li)object).b(aca2.hJ());
            }
            if (aca2.getPower() > 0.0f) {
                ((li)object).aK(((li)object).hG() | 2);
                ((li)object).setPower(aca2.getPower());
            }
        } else {
            ((cgd)object).dK(n2);
            ((li)object).aL(n3);
            if (aca2.hI() != null) {
                ((li)object).aK(((li)object).hG() | 0x20);
                ((li)object).a(aca2.hI());
            }
            if (aca2.hJ() != null && !aca2.hJ().isAbsoluteZero()) {
                ((li)object).aK(((li)object).hG() | 8);
                ((li)object).b(aca2.hJ());
            }
            if (aca2.getPower() > 0.0f) {
                ((li)object).aK(((li)object).hG() | 0x10);
                ((li)object).setPower(aca2.getPower());
            }
        }
        this.MessageDelegator.a((jad)object);
    }

    public void G(int n2, String string) {
        lbw lbw2 = (lbw)this.MessageDelegator.ef(3591);
        lbw2.i(this.GUID);
        lbw2.c(this.ckF);
        lbw2.IO(1);
        lbw2.dK(n2);
        lbw2.rq(string);
        lbw2.oz(true);
        this.MessageDelegator.a(lbw2);
    }

    @Override
    public void reset() {
        super.reset();
        this.ckF = null;
        this.gdW = false;
        this.aJe = null;
        this.CleanedUp = false;
    }

    public void bMx() {
        this.jpR = true;
        this.gdW = false;
        this.sendObjectRemoveRequest();
        this.jqd = true;
        if (this.lCH && this.aJe != null) {
            this.aJe = null;
            this.biw();
        }
        if (this.jpM && this.PhysicsStateSensorGUID != null) {
            this.PhysicsStateSensorGUID = null;
        }
        if (this.jpN && this.cCO != null) {
            this.cCO = null;
        }
        if (this.jpH != null) {
            this.jpH.cleanUp();
        }
    }

    public bfy bMy() {
        return this.jpV;
    }

    public void a(bfy bfy2) {
        this.jpV = bfy2;
    }

    public boolean bMz() {
        return this.jpU;
    }

    public void mJ(boolean bl2) {
        this.jpU = bl2;
    }

    public final boolean bMA() {
        return this.jqa;
    }

    public final void mK(boolean bl2) {
        this.jqa = bl2;
    }

    @Override
    public String toString() {
        return super.toString() + "WO-> Pos = " + this.Position + ", Rot = " + this.Rotation;
    }

    public eey bMB() {
        return this.jqg;
    }

    public boolean bMC() {
        return this.jqh;
    }

    public void mL(boolean bl2) {
        this.jqh = bl2;
    }

    public boolean xJ() {
        return this.aDh;
    }

    public void bg(boolean bl2) {
        this.aDh = bl2;
    }

    public boolean bMD() {
        return this.dZO;
    }

    public void eQ(boolean bl2) {
        this.dZO = bl2;
    }

    public void mM(boolean bl2) {
        this.jpZ = bl2;
    }
}

