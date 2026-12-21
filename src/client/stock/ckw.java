// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class ckw
extends cgf {
    private static final boolean pwe = false;
    private static final int cnms = 65536;
    private final boolean pwf;
    private int gsl = 0;
    private int[] cljz = new int[0];
    protected int cljb;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private double gsm = 0.0;
    private SFVector3 StartDirection = null;
    private float gsn = 0.0f;
    private boolean cnmt = false;
    protected boolean cnmu = false;
    protected SFVector3 cnmv = null;
    protected SFVector3 cnmw = null;
    private float Power = 0.0f;
    private float gso = 0.0f;
    private SFGUID[] gsp = null;
    private boolean pwg = false;
    protected int pwh = 0;
    protected SFGUID pwi = null;
    protected cku pwj = null;
    protected boolean pwk = false;
    private boolean pwl = false;

    public final void adw(int[] nArray) {
        this.cljz = nArray == null ? new int[]{} : (int[])nArray.clone();
    }

    public final int wfv() {
        if (this.pwj == null || !this.pwj.bet(3)) {
            return 0;
        }
        int n = this.pwj.ghq();
        return rct.aad(this.cljz, n);
    }

    public ckw(boolean bl) {
        this.ObjectType = 70;
        this.pwf = bl;
    }

    public final int ghu() {
        return this.gsl;
    }

    public final void bev(int n) {
        this.gsl = n;
    }

    public final SFVector3 ghv() {
        return this.Position;
    }

    public final void aec(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir ghw() {
        return this.Rotation;
    }

    public final void aaq(nir nir2) {
        this.Rotation = nir2;
    }

    public final double ghx() {
        return this.gsm;
    }

    public final void aei(double d) {
        this.gsm = d;
    }

    public final SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public final void aed(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public final float ghy() {
        return this.gsn;
    }

    public final void bwr(boolean bl) {
        this.cnmt = bl;
    }

    public final void bws(boolean bl) {
        this.cnmu = bl;
    }

    public final void aiq(float f) {
        this.gsn = f;
    }

    public final float ghz() {
        return this.Power;
    }

    public final void air(float f) {
        this.Power = f;
    }

    public final float gia() {
        return this.gso;
    }

    public final void ais(float f) {
        this.gso = f;
    }

    public final SFGUID[] gib() {
        return this.gsp;
    }

    public final void aaj(SFGUID[] sFGUIDArray) {
        this.gsp = sFGUIDArray;
    }

    public final void ank(boolean bl) {
        this.pwg = bl;
    }

    @Override
    public void cleanUp() {
        assert (this.pwj != null);
        super.cleanUp();
        if (this.pwi != null) {
            this.gic();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.pwj = (cku)SFGamelogicInfo.sci().get(this.gsl);
        if (this.pwj == null) {
            nhv.aav(5, "SFMissileObject", "initialize() No missileinfo with MissileInfoType=" + this.gsl + " found.");
            this.selfDestruct();
            return;
        }
        if (this.pwf) {
            this.gsn = this.gsn == 0.0f ? this.pwj.ghl() : this.pwj.ghl() * 2.0f;
            if (this.cnmt || this.cnmu) {
                float f;
                this.cnmv = new SFVector3(this.Position);
                SFVector3 sFVector3 = this.Rotation == null ? this.StartDirection : this.Rotation.akc(this.StartDirection);
                float f2 = f = this.cnmu ? rmz.aah(this.Position, sFVector3, this.gsn) : rmz.aag(this.Position, sFVector3, this.gsn);
                if (f >= 0.0f && sFVector3 != null) {
                    this.gsn = Math.max(0.1f, f);
                    float f3 = (float)Math.sqrt(sFVector3.getX() * sFVector3.getX() + sFVector3.getY() * sFVector3.getY() + sFVector3.getZ() * sFVector3.getZ());
                    this.cnmw = new SFVector3(this.Position.getX() + sFVector3.getX() / f3 * this.gsn, this.Position.getY() + sFVector3.getY() / f3 * this.gsn, this.Position.getZ() + sFVector3.getZ() / f3 * this.gsn);
                }
            }
            this.gso = this.pwj.ghi() ? (this.gso == 0.0f ? this.pwj.ghm() : this.pwj.ghm() * 1.4f) : (this.gso == 0.0f ? this.pwj.ghj() : this.pwj.ghj() * 1.4f);
        } else {
            assert (this.gsn > 0.0f);
            assert (this.gso > 0.0f);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 6144: {
                this.aaa((mtz)sFResponseBase);
                break;
            }
            case 6145: {
                this.aab((mtz)sFResponseBase);
                break;
            }
            case 6146: {
                this.aab((mtz)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(5, "SFMissileObject", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
                return;
            }
        }
    }

    protected final void aac(int n, SFGUID sFGUID, boolean bl) {
        assert (n > 0);
        SFGUID sFGUID2 = null;
        sFGUID2 = this.pwf ? net.bpfx : net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID2);
        int n2 = rct.aad(this.cljz, n);
        if (!this.pwf && bl && this.cljb > 0) {
            n2 = this.cljb;
        }
        gsk2.setSpecialEffectType(n2);
        gsk2.aix(sFGUID);
        gsk2.ayt(sFGUID != null);
        gsk2.ctm(this.pwh);
        if (bl) {
            assert (this.Position != null);
            gsk2.adm(new SFVector3(this.Position));
        } else {
            assert (this.pwf);
            SFVector3 sFVector3 = ((cky)this).fuw();
            assert (sFVector3 != null);
            gsk2.adm(new SFVector3(sFVector3));
        }
        if ((this.pwh & 2) > 0) {
            assert (this.Position != null);
            gsk2.adl(this.Position);
        }
        if ((this.pwh & 4) > 0) {
            assert (this.Rotation != null);
            gsk2.setSourceRotation(new nir(this.Rotation));
        }
        if (this.Power > 0.0f) {
            assert (this.Power <= 1.0f);
            gsk2.ctm(gsk2.lni() | 0x10);
            gsk2.abu(this.Power);
            gsk2.setPowerRadius(0.0f);
        }
        this.MessageDelegator.abd(gsk2);
    }

    protected final void bew(int n) {
        assert (this.pwj != null);
        if (this.pwj.ghn() == null) {
            return;
        }
        ckz[] ckzArray = this.pwj.ghn();
        int n2 = ckzArray.length;
        block4: for (int i = 0; i < n2; ++i) {
            if (ckzArray[i].pwt != n) continue;
            switch (n) {
                case 1: 
                case 2: {
                    this.aac(ckzArray[i].pwu, null, false);
                    continue block4;
                }
                case 3: {
                    this.aac(ckzArray[i].pwu, null, true);
                    continue block4;
                }
                default: {
                    nhv.aav(5, "SFMissileObject", "startMissileSpecialEffect() Invalid missilestate provided: " + n);
                    assert (false);
                    return;
                }
            }
        }
    }

    protected final void avk(SFGUID sFGUID) {
        assert (this.pwj != null);
        mou mou2 = (mou)this.MessageDelegator.aae(2309);
        mou2.afs = this.GUID;
        mou2.saj = this.GUID;
        mou2.njs = true;
        mou2.ajnu = true;
        mou2.bmrl = true;
        mou2.Position = this.Position;
        mou2.Rotation = this.Rotation;
        mou2.StartDirection = this.StartDirection;
        mou2.gsn = this.gsn;
        mou2.etu = this.pwj.ggz();
        mou2.bkoy = 65536;
        if (this.pwg) {
            mou2.bkoy |= 0xE;
        }
        mou2.yoq = this.pwf ? (float)this.MessageDelegator.fcs().TotalTime : (float)this.gsm;
        mou2.pvy = this.pwj.ghk();
        mou2.gso = this.gso;
        mou2.MaxVelocity = this.pwj.getMaxVelocity();
        mou2.bmqg = new SFVector3();
        mou2.pvv = this.pwj.ghh();
        if (this.pwf) {
            mou2.bmqh = true;
            if (this.gsp != null) {
                mou2.bmqj = true;
                mou2.gsp = this.gsp;
            } else {
                mou2.bmqj = false;
                mou2.gsp = new SFGUID[0];
            }
            if (sFGUID != null) {
                mou2.bmqi = true;
                mou2.eer = sFGUID;
                mou2.evk = sFGUID;
            } else {
                mou2.bmqi = false;
                mou2.eer = SFGUID.RESERVED_GUID;
                mou2.evk = SFGUID.RESERVED_GUID;
            }
        } else {
            mou2.bmqh = false;
            mou2.bmqj = false;
            mou2.gsp = new SFGUID[0];
            if (sFGUID != null) {
                mou2.bmqi = true;
                mou2.eer = sFGUID;
                mou2.evk = sFGUID;
            } else {
                mou2.bmqi = false;
                mou2.eer = SFGUID.RESERVED_GUID;
                mou2.evk = SFGUID.RESERVED_GUID;
            }
        }
        this.MessageDelegator.aaa(mou2);
    }

    protected final void createVelocityAutoTimer(SFGUID sFGUID) {
        assert (this.pwj != null);
        mov mov2 = (mov)this.MessageDelegator.aae(2308);
        mov2.afs = this.GUID;
        mov2.saj = this.GUID;
        mov2.njs = true;
        mov2.ajnu = true;
        mov2.bmrl = true;
        mov2.Position = this.Position;
        mov2.Rotation = this.Rotation;
        mov2.StartDirection = this.StartDirection;
        mov2.gsn = this.gsn;
        mov2.etu = this.pwj.ggz();
        mov2.bmqm = this.gso;
        mov2.bkoy = 65536;
        if (this.pwg) {
            mov2.bkoy |= 0xE;
        }
        mov2.yoq = this.pwf ? (float)this.MessageDelegator.fcs().TotalTime : (float)this.gsm;
        if (this.pwf) {
            mov2.bmqh = true;
            if (this.gsp != null) {
                mov2.bmqj = true;
                mov2.gsp = this.gsp;
            } else {
                mov2.bmqj = false;
                mov2.gsp = new SFGUID[0];
            }
            if (sFGUID != null) {
                mov2.bmqi = true;
                mov2.eer = sFGUID;
                mov2.evk = sFGUID;
            } else {
                mov2.bmqi = false;
                mov2.eer = SFGUID.RESERVED_GUID;
                mov2.evk = SFGUID.RESERVED_GUID;
            }
        } else {
            mov2.bmqh = false;
            mov2.bmqj = false;
            mov2.gsp = new SFGUID[0];
            if (sFGUID != null) {
                mov2.bmqi = true;
                mov2.eer = sFGUID;
                mov2.evk = sFGUID;
            } else {
                mov2.bmqi = false;
                mov2.eer = SFGUID.RESERVED_GUID;
                mov2.evk = SFGUID.RESERVED_GUID;
            }
        }
        this.MessageDelegator.aaa(mov2);
    }

    protected abstract void aaa(mty var1);

    protected abstract void aaa(mtz var1);

    protected abstract void aaa(mua var1);

    protected final void gic() {
        if (this.pwi == null) {
            return;
        }
        mow mow2 = (mow)this.MessageDelegator.aae(2310);
        mow2.blu(this.GUID);
        mow2.bbw(this.pwi);
        this.MessageDelegator.aaa(mow2);
        this.pwi = null;
        this.pwk = true;
    }

    protected final void gid() {
        if (this.pwi == null) {
            return;
        }
        mow mow2 = (mow)this.MessageDelegator.aae(2310);
        mow2.blu(this.GUID);
        mow2.bbw(this.pwi);
        this.MessageDelegator.aaa(mow2);
        this.pwi = null;
        this.pwk = true;
    }

    private void aab(mtz mtz2) {
        if (this.pwl) {
            return;
        }
        this.pwl = true;
        if (mtz2 instanceof mty) {
            this.gic();
            this.aaa((mty)mtz2);
        } else {
            this.gid();
            this.aaa((mua)mtz2);
        }
    }
}

