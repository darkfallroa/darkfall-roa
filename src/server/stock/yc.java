// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class yc
extends esw {
    private static final boolean XA = false;
    private final boolean ServerObject;
    private int Jb = 0;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private double XB = 0.0;
    private SFVector3 StartDirection = null;
    private float eR = 0.0f;
    private float Power = 0.0f;
    private float eV = 0.0f;
    private SFGUID[] fb = null;
    private boolean XC = false;
    protected int XD = 0;
    protected SFGUID XE = null;
    protected aod XF = null;
    protected boolean XG = false;
    private boolean XH = false;

    public yc(boolean bl2) {
        this.ObjectType = 70;
        this.ServerObject = bl2;
    }

    public final int qg() {
        return this.Jb;
    }

    public final void cB(int n2) {
        this.Jb = n2;
    }

    public final SFVector3 getPosition() {
        return this.Position;
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final jei getRotation() {
        return this.Rotation;
    }

    public final void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public final double qh() {
        return this.XB;
    }

    public final void t(double d2) {
        this.XB = d2;
    }

    public final SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public final void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public final float bG() {
        return this.eR;
    }

    public final void p(float f2) {
        this.eR = f2;
    }

    public final float getPower() {
        return this.Power;
    }

    public final void setPower(float f2) {
        this.Power = f2;
    }

    public final float bK() {
        return this.eV;
    }

    public final void t(float f2) {
        this.eV = f2;
    }

    public final SFGUID[] bQ() {
        return this.fb;
    }

    public final void a(SFGUID[] sFGUIDArray) {
        this.fb = sFGUIDArray;
    }

    public final void ap(boolean bl2) {
        this.XC = bl2;
    }

    @Override
    public void cleanUp() {
        assert (this.XF != null);
        super.cleanUp();
        if (this.XE != null) {
            this.qi();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.XF = (aod)hsj.bvU().get(this.Jb);
        if (this.XF == null) {
            dkh.c(5, "SFMissileObject", "initialize() No missileinfo with MissileInfoType=" + this.Jb + " found.");
            this.selfDestruct();
            return;
        }
        if (this.ServerObject) {
            this.eR = this.eR == 0.0f ? this.XF.bG() : this.XF.bG() * 2.0f;
            this.eV = this.XF.At() ? (this.eV == 0.0f ? this.XF.bK() : this.XF.bK() * 1.4f) : (this.eV == 0.0f ? this.XF.Au() : this.XF.Au() * 1.4f);
        } else {
            assert (this.eR > 0.0f);
            assert (this.eV > 0.0f);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 6144: {
                this.a((om)sFResponseBase);
                break;
            }
            case 6145: {
                this.b((om)sFResponseBase);
                break;
            }
            case 6146: {
                this.b((om)sFResponseBase);
                break;
            }
            default: {
                dkh.c(5, "SFMissileObject", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
                return;
            }
        }
    }

    protected final void a(int n2, SFGUID sFGUID, boolean bl2) {
        assert (n2 > 0);
        SFGUID sFGUID2 = null;
        sFGUID2 = this.ServerObject ? bvd.cZc : bvd.cZb;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID2);
        gmp2.setSpecialEffectType(n2);
        gmp2.fL(sFGUID);
        gmp2.ku(sFGUID != null);
        gmp2.wC(this.XD);
        if (bl2) {
            assert (this.Position != null);
            gmp2.setTargetPosition(new SFVector3(this.Position));
        } else {
            assert (this.ServerObject);
            SFVector3 sFVector3 = ((ddg)this).getTargetPosition();
            assert (sFVector3 != null);
            gmp2.setTargetPosition(new SFVector3(sFVector3));
        }
        if ((this.XD & 2) > 0) {
            assert (this.Position != null);
            gmp2.setSourcePosition(this.Position);
        }
        if ((this.XD & 4) > 0) {
            assert (this.Rotation != null);
            gmp2.setSourceRotation(new jei(this.Rotation));
        }
        if (this.Power > 0.0f) {
            assert (this.Power <= 1.0f);
            gmp2.wC(gmp2.bfQ() | 0x10);
            gmp2.setPower(this.Power);
            gmp2.setPowerRadius(0.0f);
        }
        this.MessageDelegator.w(gmp2);
    }

    protected final void cC(int n2) {
        assert (this.XF != null);
        if (this.XF.Av() == null) {
            return;
        }
        md[] mdArray = this.XF.Av();
        int n3 = mdArray.length;
        block4: for (int i2 = 0; i2 < n3; ++i2) {
            if (mdArray[i2].tC != n2) continue;
            switch (n2) {
                case 1: 
                case 2: {
                    this.a(mdArray[i2].SpecialEffectType, null, false);
                    continue block4;
                }
                case 3: {
                    this.a(mdArray[i2].SpecialEffectType, null, true);
                    continue block4;
                }
                default: {
                    dkh.c(5, "SFMissileObject", "startMissileSpecialEffect() Invalid missilestate provided: " + n2);
                    assert (false);
                    return;
                }
            }
        }
    }

    protected final void ax(SFGUID sFGUID) {
        assert (this.XF != null);
        dc dc2 = (dc)this.MessageDelegator.ef(2309);
        dc2.ada = this.GUID;
        dc2.eQ = this.GUID;
        dc2.V = true;
        dc2.awP = true;
        dc2.kre = true;
        dc2.Position = this.Position;
        dc2.Rotation = this.Rotation;
        dc2.StartDirection = this.StartDirection;
        dc2.eR = this.eR;
        dc2.eS = this.XF.bH();
        if (this.XC) {
            dc2.fe = 14;
        }
        dc2.eT = this.ServerObject ? (float)this.MessageDelegator.yx().TotalTime : (float)this.XB;
        dc2.eU = this.XF.bJ();
        dc2.eV = this.eV;
        dc2.MaxVelocity = this.XF.getMaxVelocity();
        dc2.eW = new SFVector3();
        dc2.eZ = this.XF.bO();
        if (this.ServerObject) {
            dc2.eX = true;
            if (this.fb != null) {
                dc2.fa = true;
                dc2.fb = this.fb;
            } else {
                dc2.fa = false;
                dc2.fb = new SFGUID[0];
            }
            if (sFGUID != null) {
                dc2.eY = true;
                dc2.bT = sFGUID;
                dc2.dt = sFGUID;
            } else {
                dc2.eY = false;
                dc2.bT = SFGUID.RESERVED_GUID;
                dc2.dt = SFGUID.RESERVED_GUID;
            }
        } else {
            dc2.eX = false;
            dc2.fa = false;
            dc2.fb = new SFGUID[0];
            if (sFGUID != null) {
                dc2.eY = true;
                dc2.bT = sFGUID;
                dc2.dt = sFGUID;
            } else {
                dc2.eY = false;
                dc2.bT = SFGUID.RESERVED_GUID;
                dc2.dt = SFGUID.RESERVED_GUID;
            }
        }
        this.MessageDelegator.a(dc2);
    }

    protected final void createVelocityAutoTimer(SFGUID sFGUID) {
        assert (this.XF != null);
        jdj jdj2 = (jdj)this.MessageDelegator.ef(2308);
        jdj2.ada = this.GUID;
        jdj2.eQ = this.GUID;
        jdj2.V = true;
        jdj2.awP = true;
        jdj2.kre = true;
        jdj2.Position = this.Position;
        jdj2.Rotation = this.Rotation;
        jdj2.StartDirection = this.StartDirection;
        jdj2.eR = this.eR;
        jdj2.eS = this.XF.bH();
        jdj2.jwz = this.eV;
        if (this.XC) {
            jdj2.fe = 14;
        }
        jdj2.eT = this.ServerObject ? (float)this.MessageDelegator.yx().TotalTime : (float)this.XB;
        if (this.ServerObject) {
            jdj2.eX = true;
            if (this.fb != null) {
                jdj2.fa = true;
                jdj2.fb = this.fb;
            } else {
                jdj2.fa = false;
                jdj2.fb = new SFGUID[0];
            }
            if (sFGUID != null) {
                jdj2.eY = true;
                jdj2.bT = sFGUID;
                jdj2.dt = sFGUID;
            } else {
                jdj2.eY = false;
                jdj2.bT = SFGUID.RESERVED_GUID;
                jdj2.dt = SFGUID.RESERVED_GUID;
            }
        } else {
            jdj2.eX = false;
            jdj2.fa = false;
            jdj2.fb = new SFGUID[0];
            if (sFGUID != null) {
                jdj2.eY = true;
                jdj2.bT = sFGUID;
                jdj2.dt = sFGUID;
            } else {
                jdj2.eY = false;
                jdj2.bT = SFGUID.RESERVED_GUID;
                jdj2.dt = SFGUID.RESERVED_GUID;
            }
        }
        this.MessageDelegator.a(jdj2);
    }

    protected abstract void a(ecr var1);

    protected abstract void a(om var1);

    protected abstract void a(anr var1);

    protected final void qi() {
        if (this.XE == null) {
            return;
        }
        gxa gxa2 = (gxa)this.MessageDelegator.ef(2310);
        gxa2.i(this.GUID);
        gxa2.cy(this.XE);
        this.MessageDelegator.a(gxa2);
        this.XE = null;
        this.XG = true;
    }

    protected final void qj() {
        if (this.XE == null) {
            return;
        }
        gxa gxa2 = (gxa)this.MessageDelegator.ef(2310);
        gxa2.i(this.GUID);
        gxa2.cy(this.XE);
        this.MessageDelegator.a(gxa2);
        this.XE = null;
        this.XG = true;
    }

    private void b(om om2) {
        if (this.XH) {
            return;
        }
        this.XH = true;
        if (om2 instanceof ecr) {
            this.qi();
            this.a((ecr)om2);
        } else {
            this.qj();
            this.a((anr)om2);
        }
    }
}

