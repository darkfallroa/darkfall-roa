// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hgr
extends esw {
    private SFGUID bT = null;
    private List hwt = null;
    private float eV = 4.0f;
    private float MaxVelocity = 300.0f;
    private float hwu = 9000.0f;
    private float eS = 0.2f;
    private float eT = 0.0f;
    private float hwv = 0.2f;
    private boolean hwy = false;
    private SFVector3 StartDirection = null;
    private SFVector3 StartPosition = null;
    private SFVector3 hXe = null;
    private boolean UseCollision = true;
    private SFGUID hwA = null;
    private boolean hwG = false;

    @Override
    public void initialize() {
        super.initialize();
        this.bgW();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 6146: {
                ecr ecr2 = (ecr)sFResponseBase;
                this.hXe = ecr2.getResult() != 0 ? this.StartPosition : ecr2.getPosition();
                this.hwG = true;
                this.bgX();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bgX();
    }

    private void bgW() {
        assert (this.bT != null);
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
        dc2.c(this.bT);
        dc2.g(true);
        dc2.q(this.eS);
        dc2.s(this.hwv);
        dc2.p(this.hwu);
        dc2.setMaxVelocity(this.MaxVelocity);
        dc2.f(this.UseCollision);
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

    public float bI() {
        return this.eT;
    }

    public void r(float f2) {
        this.eT = f2;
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

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public float bhk() {
        return this.hwv;
    }

    public void gJ(float f2) {
        this.hwv = f2;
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

    public boolean isUseCollision() {
        return this.UseCollision;
    }

    public void setUseCollision(boolean bl2) {
        this.UseCollision = bl2;
    }

    public boolean bhe() {
        return this.hwG;
    }

    public SFVector3 bpK() {
        return this.hXe;
    }
}

