// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dpw
extends dpx {
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected nir Rotation = new nir();
    private float yqh = 0.0f;
    private float yqi = 1.0f;
    private float yqj = 1.0f;
    private SFVector3 yqk = new SFVector3(0.0f, 1.0f, 0.0f);
    private SFVector3 yql = new SFVector3(0.0f, 0.0f, 1.0f);
    private SFVector3 cyx = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFGUID RelationGUID = null;
    private int yqm = 128;
    private float yqn = 150.0f;
    private float yqo = 1.0f;

    public dpw() {
        this.ObjectType = 25;
    }

    public float jib() {
        return this.yqh;
    }

    public void aoj(float f) {
        this.yqh = f;
    }

    public float jic() {
        return this.yqi;
    }

    public void aok(float f) {
        this.yqi = f;
    }

    public float jid() {
        return this.yqj;
    }

    public void aol(float f) {
        this.yqj = f;
    }

    public SFVector3 jie() {
        return this.yqk;
    }

    public void afw(SFVector3 sFVector3) {
        this.yqk = sFVector3;
    }

    public SFVector3 jif() {
        return this.yql;
    }

    public void afx(SFVector3 sFVector3) {
        this.yql = sFVector3;
    }

    public SFVector3 getVelocity() {
        return this.cyx;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.cyx = sFVector3;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            this.bdt(this.GUID);
            this.jig();
            this.jih();
            this.Initialized = true;
        }
    }

    public void aam(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.setPosition(sFVector3);
        this.aab(sFVector32);
        this.ccv(24);
    }

    private void jig() {
        mgt mgt2 = (mgt)this.MessageDelegator.aae(1285);
        mgt2.blu(this.GUID);
        mgt2.bme(this.GUID);
        mgt2.dox(1);
        mgt2.setActive(true);
        mgt2.setPosition(this.Position);
        mgt2.aoj(this.yqh);
        mgt2.aok(this.yqi);
        mgt2.aol(this.yqj);
        mgt2.afw(this.yqk);
        mgt2.afx(this.yql);
        mgt2.setVelocity(this.cyx);
        mgt2.doy(this.yqm);
        mgt2.awa(this.yqn);
        mgt2.awb(this.yqo);
        this.MessageDelegator.aaa(mgt2);
    }

    private void jih() {
        this.RelationGUID = this.MessageDelegator.kbu();
        mkz mkz2 = (mkz)this.MessageDelegator.aae(774);
        mkz2.blu(this.GUID);
        mkz2.ayg(false);
        mkz2.axs(this.RelationGUID);
        mkz2.bim(net.bbr);
        mkz2.bin(this.GUID);
        mkz2.drm(69);
        mkz2.setEnabled(true);
        mkz2.aik(new SFVector3(0.0f, 0.2f, -0.2f));
        mkz2.acj(new nir());
        this.MessageDelegator.aaa(mkz2);
    }

    private void ccv(int n) {
        mgu mgu2 = (mgu)this.MessageDelegator.aae(1284);
        mgu2.blu(this.GUID);
        mgu2.bme(this.GUID);
        mgu2.doz(n);
        mgu2.setPosition(this.Position);
        mgu2.setRotation(this.cob());
        this.MessageDelegator.aaa(mgu2);
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 cob() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.shq();
    }

    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
    }

    public nir getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new nir(this.Rotation);
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }
}

