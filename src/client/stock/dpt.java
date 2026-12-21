// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dpt
extends cgf {
    private SFGUID eer = null;
    private List yoo = null;
    private float gso = 4.0f;
    private float MaxVelocity = 300.0f;
    private float yop = 9000.0f;
    private float etu = 0.2f;
    private float yoq = 0.0f;
    private float yor = 0.2f;
    private boolean you = false;
    private SFVector3 StartDirection = null;
    private SFVector3 StartPosition = null;
    private SFVector3 ypf = null;
    private boolean UseCollision = true;
    private SFGUID yow = null;
    private boolean ypc = false;

    @Override
    public void initialize() {
        super.initialize();
        this.jgd();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 6146: {
                mty mty2 = (mty)sFResponseBase;
                this.ypf = mty2.kph() != 0 ? this.StartPosition : mty2.getPosition();
                this.ypc = true;
                this.jge();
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
        this.jge();
    }

    private void jgd() {
        assert (this.eer != null);
        this.yow = this.MessageDelegator.kbu();
        mou mou2 = (mou)this.MessageDelegator.aae(2309);
        mou2.ayg(false);
        mou2.bjk(false);
        mou2.avf(false);
        mou2.blu(this.getGUID());
        mou2.bbw(this.yow);
        mou2.bnq(true);
        mou2.anw(this.yoq);
        mou2.setPosition(this.StartPosition);
        mou2.setRotation(new nir());
        mou2.setStartDirection(this.StartDirection);
        mou2.ani(this.you);
        if (this.yoo != null && !this.yoo.isEmpty()) {
            mou2.bno(true);
            mou2.aad(this.yoo.toArray(new SFGUID[this.yoo.size()]));
        } else {
            mou2.bno(false);
            mou2.aad(new SFGUID[0]);
        }
        mou2.aio(new SFVector3());
        mou2.ahm(this.eer);
        mou2.bnn(true);
        mou2.aik(this.etu);
        mou2.aip(this.yor);
        mou2.abt(this.yop);
        mou2.setMaxVelocity(this.MaxVelocity);
        mou2.bnm(this.UseCollision);
        mou2.abv(this.gso);
        this.MessageDelegator.aaa(mou2);
    }

    private void jge() {
        if (this.yow == null) {
            return;
        }
        mow mow2 = (mow)this.MessageDelegator.aae(2310);
        mow2.ayg(false);
        mow2.bjk(false);
        mow2.avf(false);
        mow2.blu(this.getGUID());
        mow2.bbw(this.yow);
        this.MessageDelegator.aaa(mow2);
        this.MessageDelegator.bel(this.yow);
        this.yow = null;
    }

    public float jgl() {
        return this.yoq;
    }

    public void anw(float f) {
        this.yoq = f;
    }

    public List jgn() {
        return this.yoo;
    }

    public void ada(List list) {
        this.yoo = list;
    }

    public float ggz() {
        return this.etu;
    }

    public void aik(float f) {
        this.etu = f;
    }

    public float jgo() {
        return this.yop;
    }

    public void anx(float f) {
        this.yop = f;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public float jgs() {
        return this.yor;
    }

    public void anz(float f) {
        this.yor = f;
    }

    public boolean jgu() {
        return this.you;
    }

    public void asi(boolean bl) {
        this.you = bl;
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

    public float ghm() {
        return this.gso;
    }

    public void abv(float f) {
        this.gso = f;
    }

    public boolean isUseCollision() {
        return this.UseCollision;
    }

    public void setUseCollision(boolean bl) {
        this.UseCollision = bl;
    }

    public boolean jgm() {
        return this.ypc;
    }

    public SFVector3 jgx() {
        return this.ypf;
    }
}

