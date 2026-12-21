// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class caj
extends fgx {
    protected int duZ = 0;
    protected int EffectType = 0;
    protected int dva = 0;
    protected int dvb = 0;
    protected int dvc = 0;
    private int dvd = 0;
    private int dve = 0;
    private int dvf = 0;
    private float dvg = 0.0f;
    protected boolean dvh = false;
    protected boolean dqO = false;
    protected SFGUID dqP = null;

    @Override
    public int aaA() {
        return this.duZ;
    }

    public void kE(int n2) {
        this.duZ = n2;
    }

    public int es() {
        return this.EffectType;
    }

    public void ab(int n2) {
        this.EffectType = n2;
    }

    public int aaB() {
        return this.dva;
    }

    public void kF(int n2) {
        this.dva = n2;
    }

    public int aaC() {
        return this.dvb;
    }

    public void kG(int n2) {
        this.dvb = n2;
    }

    public int aaD() {
        return this.dvc;
    }

    public void kH(int n2) {
        this.dvc = n2;
    }

    public int aaE() {
        return this.dvd;
    }

    public void kI(int n2) {
        this.dvd = n2;
    }

    public int aaF() {
        return this.dve;
    }

    public void kJ(int n2) {
        this.dve = n2;
    }

    public int aaG() {
        return this.dvf;
    }

    public void kK(int n2) {
        this.dvf = n2;
    }

    public float aaH() {
        return this.dvg;
    }

    public void ds(float f2) {
        this.dvg = f2;
    }

    public boolean aaI() {
        return this.dvh;
    }

    public void ed(boolean bl2) {
        this.dvh = bl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9221: {
                this.a((cgx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void ZO() {
        assert (!this.dqO);
        assert (this.dqP == null);
        assert (this.loO != null);
        bks bks2 = this.aaL();
        if (bks2 == null) {
            dkh.c(5, "SFModificationSkill", "beginPerforming() TargetGroup is null.");
            return;
        }
        if (!bks2.im(this.loO.TargetResourceType)) {
            return;
        }
        this.dqO = true;
        this.e(this.loO);
    }

    public final float aaJ() {
        assert (this.dve > 0);
        assert (this.loO != null);
        assert (this.loO.IY > 0);
        return this.bW(this.loO.IY, this.dve);
    }

    protected final float dt(float f2) {
        return f2 * this.dvg;
    }

    protected final float aaK() {
        assert (this.dvc > 0);
        assert (this.loO != null);
        if (this.dvc == 1) {
            return 0.0f;
        }
        kor kor2 = this.HM.jm(this.loO.IY);
        if (kor2 == null) {
            dkh.c(5, "SFModificationSkill", "computeForce() ContainerSkill '" + Xl.getName(this.loO.IY) + "' was not found.");
            assert (false);
            return 0.0f;
        }
        return djw.c(kor2, this.dvf);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        caj caj2 = (caj)kor2;
        caj2.kE(this.duZ);
        caj2.ab(this.EffectType);
        caj2.kF(this.dva);
        caj2.kG(this.dvb);
        caj2.kH(this.dvc);
        caj2.kI(this.dvd);
        caj2.kJ(this.dve);
        caj2.kK(this.dvf);
        caj2.ds(this.dvg);
        caj2.ed(this.dvh);
    }

    @Override
    protected void Ne() {
        assert (this.loO != null);
        assert (!this.dvh);
        bks bks2 = this.aaL();
        if (bks2 == null) {
            dkh.c(5, "SFModificationSkill", "doAction() TargetGroup is null.");
            return;
        }
        if (!bks2.im(this.loO.TargetResourceType)) {
            return;
        }
        this.e(this.loO);
    }

    @Override
    protected final void ZP() {
        this.dqO = false;
        if (this.dqP != null) {
            this.gR(this.dqP);
            this.dqP = null;
        }
    }

    @Override
    protected final void ZQ() {
        this.dqO = false;
        if (this.dqP != null) {
            this.gR(this.dqP);
            this.dqP = null;
        }
    }

    protected final bks aaL() {
        assert (this.duZ > 0);
        bks bks2 = lji.Fr(this.duZ);
        if (bks2 == null) {
            dkh.c(5, "SFModificationSkill", "getTargetGroup() Could not find targetgroup " + this.duZ);
            return null;
        }
        return bks2;
    }

    private void a(cgx cgx2) {
        if (cgx2.dqP == null) {
            dkh.c(5, "SFModificationSkill", "handleFunctionObjectGUIDMessage() FunctionObjectGUID is null.");
            return;
        }
        if (this.dqO) {
            this.dqP = cgx2.dqP;
        } else {
            assert (this.dqP == null);
            this.gR(cgx2.dqP);
        }
    }

    private void e(oe oe2) {
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.dvh) {
            gsx2.aYS = 4;
        }
        gsx2.bt = this.getFunctionType();
        gsx2.SourceObjectGUID = this.HM.bWI().getGUID();
        gsx2.TargetObjectGUID = oe2.TargetObjectGUID;
        gsx2.IW = gsx2.SourceObjectGUID;
        gsx2.NG = this.HM.bWI().br();
        gsx2.IY = oe2.IY;
        gsx2.IZ = oe2.IZ;
        gsx2.Magnitude = this.dt(oe2.Magnitude);
        gsx2.Duration = oe2.Duration;
        gsx2.hFe = this.aaK();
        gsx2.a(oe2.IV);
        gsx2.hQ = oe2.hQ;
        gsx2.EffectType = this.EffectType;
        gsx2.dva = this.dva;
        gsx2.dvb = this.dvb;
        gsx2.EffectDuration = this.aaJ();
        gsx2.hFg = this.HM.Gw(oe2.hQ);
        gsx2.Ja = oe2.Ja;
        gsx2.SourcePosition = oe2.SourcePosition;
        this.MessageDelegator.x(gsx2);
        if (izc.B(gsx2.hFe, 1.0E-6f)) {
            return;
        }
        if (!lft.Jb(oe2.TargetResourceType)) {
            return;
        }
        float f2 = gsx2.hFe;
        SFVector3 sFVector3 = new SFVector3(oe2.TargetPosition);
        sFVector3.subtract(oe2.SourcePosition);
        sFVector3.normalize();
        if (sFVector3.isZero()) {
            sFVector3 = new SFVector3(Math.random(), Math.random(), Math.random());
            sFVector3.normalize();
        }
        if (f2 < 0.0f) {
            sFVector3.negate();
            f2 = -f2;
        }
        bla bla2 = (bla)this.MessageDelegator.a(4622, this.GUID, bvd.cXy);
        bla2.bp = oe2.IU;
        bla2.Direction = sFVector3;
        bla2.cCz = f2;
        this.MessageDelegator.w(bla2);
    }
}

