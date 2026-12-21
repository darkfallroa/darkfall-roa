// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ezy
extends hlp {
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected jei Rotation = new jei();
    private float fTi = 0.0f;
    private float fTj = 1.0f;
    private float fTk = 1.0f;
    private SFVector3 fTl = new SFVector3(0.0f, 1.0f, 0.0f);
    private SFVector3 fTm = new SFVector3(0.0f, 0.0f, 1.0f);
    private SFVector3 Vt = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFGUID RelationGUID = null;
    private int fTn = 128;
    private float fTo = 150.0f;
    private float fTp = 1.0f;

    public ezy() {
        this.ObjectType = 25;
    }

    public float aLq() {
        return this.fTi;
    }

    public void fS(float f2) {
        this.fTi = f2;
    }

    public float aLr() {
        return this.fTj;
    }

    public void fT(float f2) {
        this.fTj = f2;
    }

    public float aLs() {
        return this.fTk;
    }

    public void fU(float f2) {
        this.fTk = f2;
    }

    public SFVector3 aLt() {
        return this.fTl;
    }

    public void aX(SFVector3 sFVector3) {
        this.fTl = sFVector3;
    }

    public SFVector3 aLu() {
        return this.fTm;
    }

    public void aY(SFVector3 sFVector3) {
        this.fTm = sFVector3;
    }

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            this.fT(this.GUID);
            this.aLv();
            this.aLw();
            this.Initialized = true;
        }
    }

    public void i(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.setPosition(sFVector3);
        this.x(sFVector32);
        this.sg(24);
    }

    private void aLv() {
        kge kge2 = (kge)this.MessageDelegator.ef(1285);
        kge2.i(this.GUID);
        kge2.gH(this.GUID);
        kge2.Hg(1);
        kge2.setActive(true);
        kge2.setPosition(this.Position);
        kge2.fS(this.fTi);
        kge2.fT(this.fTj);
        kge2.fU(this.fTk);
        kge2.aX(this.fTl);
        kge2.aY(this.fTm);
        kge2.setVelocity(this.Vt);
        kge2.Er(this.fTn);
        kge2.it(this.fTo);
        kge2.is(this.fTp);
        this.MessageDelegator.a(kge2);
    }

    private void aLw() {
        this.RelationGUID = this.MessageDelegator.DT();
        kyl kyl2 = (kyl)this.MessageDelegator.ef(774);
        kyl2.i(this.GUID);
        kyl2.b(false);
        kyl2.G(this.RelationGUID);
        kyl2.bh(bvd.cyr);
        kyl2.bi(this.GUID);
        kyl2.Iy(69);
        kyl2.setEnabled(true);
        kyl2.cV(new SFVector3(0.0f, 0.2f, -0.2f));
        kyl2.W(new jei());
        this.MessageDelegator.a(kyl2);
    }

    private void sg(int n2) {
        ixq ixq2 = (ixq)this.MessageDelegator.ef(1284);
        ixq2.i(this.GUID);
        ixq2.gH(this.GUID);
        ixq2.Eq(n2);
        ixq2.setPosition(this.Position);
        ixq2.setRotation(this.uX());
        this.MessageDelegator.a(ixq2);
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 uX() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.bPb();
    }

    public void x(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new jei(sFVector3);
        } else {
            this.Rotation.cw(sFVector3);
        }
    }

    public jei getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new jei(this.Rotation);
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }
}

