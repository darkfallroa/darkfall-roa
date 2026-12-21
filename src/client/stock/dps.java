// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dps
extends cgf
implements cgj {
    private SFGUID yon = null;
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private List yoo = null;
    private float gso = 4.0f;
    private float MaxVelocity = 300.0f;
    private float yop = 9000.0f;
    private float etu = 0.2f;
    private float yoq = 0.0f;
    private float yor = 0.2f;
    private boolean yos = true;
    private float yot = 0.3f;
    private boolean you = false;
    private SFVector3 StartDirection = null;
    private SFVector3 StartPosition = null;
    private int yov = 3;
    private SFGUID yow = null;
    private int yox = 0;
    private float yoy = 0.0f;
    private SFVector3 yoz = null;
    private float ypa = 0.0f;
    private boolean ypb = false;
    private boolean ypc = false;
    private SFVector3 ypd = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.yoq = (float)sFGameTime.TotalTime;
        if (!this.ypb && this.yos && this.MeshAtom != null) {
            this.ypa += this.yoy;
            nir nir2 = new nir(this.yoz, this.ypa);
            this.MeshAtom.setRotation(nir2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jgd();
        if (this.yos && this.MeshAtom != null) {
            this.jgf();
            nir nir2 = new nir(this.yoz, this.ypa);
            this.MeshAtom.setRotation(nir2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 6146: {
                mty mty2 = (mty)sFResponseBase;
                if (!mty2.rqa() || mty2.kph() != 0) {
                    this.ypb = true;
                    this.jge();
                    break;
                }
                if (SFDarkfallConfig.sah() && (mty2.bsf().getNodeID() == 3 || mty2.bsf().getNodeID() == 7000)) break;
                this.ypc = true;
                ++this.yox;
                if (this.yox >= this.yov) {
                    this.ypb = true;
                    this.jge();
                    this.aab(mty2);
                    break;
                }
                this.jge();
                this.aab(mty2);
                this.jgd();
                this.jgf();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aab(mty mty2) {
        this.StartPosition = mty2.fuv();
        this.MeshAtom.setPosition(this.StartPosition);
        SFVector3 sFVector3 = new SFVector3(mty2.getPosition());
        sFVector3.subtract(mty2.fuv());
        sFVector3 = new SFVector3(mty2.getVelocity());
        sFVector3.normalize();
        this.StartDirection = SFVector3.reflect(sFVector3, mty2.rqc());
        if (!this.StartDirection.isNormalized()) {
            this.StartDirection.normalize();
            if (!this.StartDirection.isNormalized()) {
                this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
            }
        }
        if (this.StartDirection.isZero()) {
            this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
        }
        this.ypd = mty2.fuv();
        float f = mty2.getVelocity().length();
        this.gso *= 0.999999f;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.jge();
    }

    private void jgd() {
        assert (this.yon != null);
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
        mou2.ahm(this.yon);
        mou2.bnn(true);
        mou2.aik(this.etu);
        mou2.aip(this.yor);
        mou2.abt(this.yop);
        mou2.setMaxVelocity(this.MaxVelocity);
        mou2.bnm(true);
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

    private void jgf() {
        SFVector3 sFVector3 = new SFVector3((float)Math.random(), (float)Math.random(), (float)Math.random());
        sFVector3.normalize();
        this.yoz = sFVector3;
        this.yoy = (float)Math.random() * this.yot;
        this.ypa = 0.0f;
    }

    public int jgg() {
        return this.yox;
    }

    public void ccp(int n) {
        this.yox = n;
    }

    public float jgh() {
        return this.yoy;
    }

    public void anu(float f) {
        this.yoy = f;
    }

    public float jgi() {
        return this.ypa;
    }

    public void anv(float f) {
        this.ypa = f;
    }

    public SFVector3 jgj() {
        return this.yoz;
    }

    public void afo(SFVector3 sFVector3) {
        this.yoz = sFVector3;
    }

    public SFGUID jgk() {
        return this.yow;
    }

    public void bci(SFGUID sFGUID) {
        this.yow = sFGUID;
    }

    public float jgl() {
        return this.yoq;
    }

    public void anw(float f) {
        this.yoq = f;
    }

    public boolean jgm() {
        return this.ypc;
    }

    public void asg(boolean bl) {
        this.ypc = bl;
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

    public int jgp() {
        return this.yov;
    }

    public void ccq(int n) {
        this.yov = n;
    }

    public float jgq() {
        return this.yot;
    }

    public void any(float f) {
        this.yot = f;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public SFSpecialEffectMeshAtom jgr() {
        return this.MeshAtom;
    }

    public void aab(SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        this.MeshAtom = sFSpecialEffectMeshAtom;
        this.yon = this.MeshAtom.getGUID();
    }

    public float jgs() {
        return this.yor;
    }

    public void anz(float f) {
        this.yor = f;
    }

    public boolean jgt() {
        return this.yos;
    }

    public void ash(boolean bl) {
        this.yos = bl;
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

    public float ghm() {
        return this.gso;
    }

    public void abv(float f) {
        this.gso = f;
    }

    public boolean jgv() {
        return this.ypb;
    }

    public SFVector3 jgw() {
        return this.ypd;
    }
}

