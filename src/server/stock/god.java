// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class god
extends esw
implements lct {
    private SFGUID hws = null;
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private List hwt = null;
    private float eV = 4.0f;
    private float MaxVelocity = 300.0f;
    private float hwu = 9000.0f;
    private float eS = 0.2f;
    private float eT = 0.0f;
    private float hwv = 0.2f;
    private boolean hww = true;
    private float hwx = 0.3f;
    private boolean hwy = false;
    private SFVector3 StartDirection = null;
    private SFVector3 StartPosition = null;
    private int hwz = 3;
    private SFGUID hwA = null;
    private int hwB = 0;
    private float hwC = 0.0f;
    private SFVector3 hwD = null;
    private float hwE = 0.0f;
    private boolean hwF = false;
    private boolean hwG = false;
    private SFVector3 hwH = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.eT = (float)sFGameTime.TotalTime;
        if (!this.hwF && this.hww && this.MeshAtom != null) {
            this.hwE += this.hwC;
            jei jei2 = new jei(this.hwD, this.hwE);
            this.MeshAtom.setRotation(jei2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bgW();
        if (this.hww && this.MeshAtom != null) {
            this.bgY();
            jei jei2 = new jei(this.hwD, this.hwE);
            this.MeshAtom.setRotation(jei2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 6146: {
                ecr ecr2 = (ecr)sFResponseBase;
                if (!ecr2.Ar() || ecr2.getResult() != 0) {
                    this.hwF = true;
                    this.bgX();
                    break;
                }
                if (hip.bqA() && (ecr2.aj().getNodeID() == 3 || ecr2.aj().getNodeID() == 7000)) break;
                this.hwG = true;
                ++this.hwB;
                if (this.hwB >= this.hwz) {
                    this.hwF = true;
                    this.bgX();
                    this.b(ecr2);
                    break;
                }
                this.bgX();
                this.b(ecr2);
                this.bgW();
                this.bgY();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void b(ecr ecr2) {
        this.StartPosition = ecr2.getSourcePosition();
        this.MeshAtom.setPosition(this.StartPosition);
        SFVector3 sFVector3 = new SFVector3(ecr2.getPosition());
        sFVector3.subtract(ecr2.getSourcePosition());
        sFVector3 = new SFVector3(ecr2.getVelocity());
        sFVector3.normalize();
        this.StartDirection = SFVector3.reflect(sFVector3, ecr2.aAB());
        if (!this.StartDirection.isNormalized()) {
            this.StartDirection.normalize();
            if (!this.StartDirection.isNormalized()) {
                this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
            }
        }
        if (this.StartDirection.isZero()) {
            this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
        }
        this.hwH = ecr2.getSourcePosition();
        float f2 = ecr2.getVelocity().length();
        this.eV *= 0.999999f;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bgX();
    }

    private void bgW() {
        assert (this.hws != null);
        this.hwA = this.MessageDelegator.DT();
        dc dc2 = (dc)this.MessageDelegator.ef(2309);
        dc2.b(false);
        dc2.ey(false);
        dc2.mP(false);
        dc2.i(this.getGUID());
        dc2.cy(this.hwA);
        dc2.nE(true);
        dc2.r(this.eT);
        dc2.setPosition(this.StartPosition);
        dc2.setRotation(new jei());
        dc2.setStartDirection(this.StartDirection);
        dc2.h(this.hwy);
        if (this.hwt != null && !this.hwt.isEmpty()) {
            dc2.i(true);
            dc2.a(this.hwt.toArray(new SFGUID[this.hwt.size()]));
        } else {
            dc2.i(false);
            dc2.a(new SFGUID[0]);
        }
        dc2.c(new SFVector3());
        dc2.c(this.hws);
        dc2.g(true);
        dc2.q(this.eS);
        dc2.s(this.hwv);
        dc2.p(this.hwu);
        dc2.setMaxVelocity(this.MaxVelocity);
        dc2.f(true);
        dc2.t(this.eV);
        this.MessageDelegator.a(dc2);
    }

    private void bgX() {
        if (this.hwA == null) {
            return;
        }
        gxa gxa2 = (gxa)this.MessageDelegator.ef(2310);
        gxa2.b(false);
        gxa2.ey(false);
        gxa2.mP(false);
        gxa2.i(this.getGUID());
        gxa2.cy(this.hwA);
        this.MessageDelegator.a(gxa2);
        this.hwA = null;
    }

    private void bgY() {
        SFVector3 sFVector3 = new SFVector3((float)Math.random(), (float)Math.random(), (float)Math.random());
        sFVector3.normalize();
        this.hwD = sFVector3;
        this.hwC = (float)Math.random() * this.hwx;
        this.hwE = 0.0f;
    }

    public int bgZ() {
        return this.hwB;
    }

    public void wN(int n2) {
        this.hwB = n2;
    }

    public float bha() {
        return this.hwC;
    }

    public void gF(float f2) {
        this.hwC = f2;
    }

    public float bhb() {
        return this.hwE;
    }

    public void gG(float f2) {
        this.hwE = f2;
    }

    public SFVector3 bhc() {
        return this.hwD;
    }

    public void bL(SFVector3 sFVector3) {
        this.hwD = sFVector3;
    }

    public SFGUID bhd() {
        return this.hwA;
    }

    public void ib(SFGUID sFGUID) {
        this.hwA = sFGUID;
    }

    public float bI() {
        return this.eT;
    }

    public void r(float f2) {
        this.eT = f2;
    }

    public boolean bhe() {
        return this.hwG;
    }

    public void kD(boolean bl2) {
        this.hwG = bl2;
    }

    public List bhf() {
        return this.hwt;
    }

    public void aJ(List list) {
        this.hwt = list;
    }

    public float bH() {
        return this.eS;
    }

    public void q(float f2) {
        this.eS = f2;
    }

    public float bhg() {
        return this.hwu;
    }

    public void gH(float f2) {
        this.hwu = f2;
    }

    public int bhh() {
        return this.hwz;
    }

    public void wO(int n2) {
        this.hwz = n2;
    }

    public float bhi() {
        return this.hwx;
    }

    public void gI(float f2) {
        this.hwx = f2;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }

    public SFSpecialEffectMeshAtom bhj() {
        return this.MeshAtom;
    }

    public void a(SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        this.MeshAtom = sFSpecialEffectMeshAtom;
        this.hws = this.MeshAtom.getGUID();
    }

    public float bhk() {
        return this.hwv;
    }

    public void gJ(float f2) {
        this.hwv = f2;
    }

    public boolean bhl() {
        return this.hww;
    }

    public void kE(boolean bl2) {
        this.hww = bl2;
    }

    public boolean bhm() {
        return this.hwy;
    }

    public void kF(boolean bl2) {
        this.hwy = bl2;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
        if (!this.StartDirection.isNormalized()) {
            this.StartDirection.normalize();
            if (!this.StartDirection.isNormalized()) {
                this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
            }
        }
    }

    public SFVector3 getStartPosition() {
        return this.StartPosition;
    }

    public void setStartPosition(SFVector3 sFVector3) {
        this.StartPosition = sFVector3;
    }

    public float bK() {
        return this.eV;
    }

    public void t(float f2) {
        this.eV = f2;
    }

    public boolean isDone() {
        return this.hwF;
    }

    public SFVector3 bhn() {
        return this.hwH;
    }
}

