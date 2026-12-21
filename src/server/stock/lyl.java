// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class lyl
extends bga {
    protected final knc hwS;
    protected gfo lBP = null;
    private static dux Xl = hsj.bvK();

    public lyl(knc knc2) {
        this.hwS = knc2;
    }

    public final knc vK() {
        return this.hwS;
    }

    @Override
    public final jcn pW() {
        return this.lBP;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.lBP.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.hwS != null);
        this.lBP.xc();
    }

    public final gfo csc() {
        return this.lBP;
    }

    @Override
    public final gcu pY() {
        return this.hwS;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.lBP = new gfo(this);
        this.lBP.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.lBP);
    }

    @Override
    public final boolean isServerObject() {
        return this.hwS.isServerObject();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        this.lBP.bOy();
        this.hwS.b(keb2, bl2);
    }

    @Override
    public final void b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        double d2 = (double)sFVector33.x + 1.5707963267948966;
        double d3 = d2 / Math.PI;
        d3 = 1.0 - d3;
        ((igg)this.hwS.bu()).bn(d3);
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            jei jei2 = new jei(0.0f, sFVector33.y + (float)Math.PI, 0.0f);
            this.hwS.bu().setRotation(jei2);
            if (this.cpp.LI().aYG() == 1) {
                // empty if block
            }
        }
    }

    @Override
    public final void a(int n2, boolean[] blArray) {
        if (n2 <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl2 = false;
        int n3 = blArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!blArray[i2]) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        assert (this.aYJ.length == blArray.length);
        if (this.cpr != n2) {
            beo beo2;
            this.cpr = n2;
            this.b(blArray);
            if (this.isServerObject() && (this.cpr == arc.aQO || this.cpr == arc.aRb) && this.hwS instanceof beo && (beo2 = (beo)this.hwS).Kw() != null && beo2.Kw().bQR() != null && beo2.Kw().bQR().bu() != null) {
                beo2.Kw().c(this.cpr, lft.kYg, beo2.Kw().bQR().bu().getPosition());
            }
            if (this.LI().Xa()) {
                if (!this.isServerObject()) {
                    if (this.hwS.cde().QJ()) {
                        bni bni2 = (bni)this.hwS.cde().QG();
                        bni2.Tb().a(n2, blArray);
                    } else if (this.hwS.cde().QL()) {
                        jnb jnb2 = (jnb)this.hwS.cde().QG();
                        jnb2.bSy().a(n2, blArray);
                    }
                }
            } else {
                if (this.LI().bXY() && !this.isServerObject()) {
                    ber ber2 = (ber)this.hwS.cde().QG();
                    ber2.KN().a(n2, blArray);
                }
                this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
            }
        }
    }

    @Override
    public final void bz(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr == n2) {
            this.cpr = 0;
            this.b(new boolean[6]);
            if (this.LI().Xa()) {
                if (!this.isServerObject()) {
                    if (this.hwS.cde().QJ()) {
                        bni bni2 = (bni)this.hwS.cde().QG();
                        bni2.Tb().bz(n2);
                    } else if (this.hwS.cde().QL()) {
                        jnb jnb2 = (jnb)this.hwS.cde().QG();
                        jnb2.bSy().bz(n2);
                    }
                }
            } else if (this.LI().bXY()) {
                if (!this.isServerObject()) {
                    ber ber2 = (ber)this.hwS.cde().QG();
                    ber2.KN().bz(n2);
                }
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
            }
        }
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.lBP.bOy();
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.a(ikp2);
                break;
            }
            case HANDLE_LEANINGMODE_CHANGED: {
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.p(ikp2.aOE, ikp2.JL);
                break;
            }
            case HANDLE_POSTUREMODE_CHANGED: {
                this.b(ikp2);
                break;
            }
            case HANDLE_WEAPONMODE_CHANGED: {
                this.c(ikp2);
                break;
            }
            case START_FLYING_ANIMATION: {
                this.d(ikp2);
                break;
            }
            case STOP_CLIMBING: {
                if (this.isServerObject()) break;
                this.e(ikp2);
                break;
            }
            case STOP_CURRENT_MOVEMENTSKILL: {
                this.f(ikp2);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    protected abstract void a(ikp var1);

    private void b(ikp ikp2) {
        if (ikp2.aOE == 1 || ikp2.aOE == 4) {
            if (this.isServerObject()) {
                this.hwS.aty().bsj();
            } else {
                ((dll)this.hwS).aqL().aKJ();
            }
        }
        switch (ikp2.JL) {
            case 1: {
                if (this.isServerObject()) {
                    jua jua2 = (jua)this.hwS.eR().rK();
                    jua2.bUM();
                    break;
                }
                if (this.hwS.cde().QK()) {
                    evf evf2 = (evf)this.hwS.aty().jm(arc.aUa);
                    if (evf2 == null) {
                        return;
                    }
                    ((dll)this.hwS).a(evf2);
                    break;
                }
                if (this.hwS.cde().QL()) {
                    evf evf3 = (evf)this.hwS.aty().jm(arc.aUa);
                    if (evf3 == null) {
                        return;
                    }
                    ((dll)this.hwS).a(evf3);
                    break;
                }
                if (!this.hwS.cde().QJ()) break;
                evf evf4 = (evf)this.hwS.aty().jm(arc.cJF);
                if (evf4 == null) {
                    return;
                }
                ((dll)this.hwS).a(evf4);
                break;
            }
            case 2: {
                if (this.isServerObject()) break;
                this.hwS.atF().xI(5);
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                if (this.isServerObject()) {
                    jua jua3 = (jua)this.hwS.eR().rK();
                    jua3.bUM();
                    break;
                }
                if (!this.LI().abG()) break;
                azt azt2 = this.pg().Hf();
                azt2.brO = true;
                azt2.brQ = true;
                this.c(azt2);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                if (this.isServerObject()) break;
                switch (ikp2.aOE) {
                    case 1: {
                        this.hwS.atF().xI(1);
                        break;
                    }
                    case 4: {
                        this.hwS.atF().xI(1);
                        break;
                    }
                    case 7: {
                        this.hwS.atF().xI(1);
                    }
                }
                break;
            }
            case 7: {
                if (this.isServerObject()) break;
                this.hwS.atF().xI(3);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerStateManager", "handlePostureModeChanged() Invalid posturemode provided: '" + bwm.jQ(ikp2.JL) + "'");
                assert (false);
                return;
            }
        }
        this.hwS.eQ().cF(ikp2.JL);
        if (!this.isServerObject()) {
            this.y(ikp2.JK, ikp2.aOE, ikp2.JL);
            if (ikp2.aOE == 1 || ikp2.aOE == 4) {
                this.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
            }
        }
    }

    private void c(ikp ikp2) {
        assert (ikp2.JK == 7);
        switch (ikp2.JL) {
            case 2: 
            case 3: 
            case 4: {
                this.lBP.bdy();
                break;
            }
            case 1: {
                switch (ikp2.aOE) {
                    case 2: 
                    case 3: 
                    case 4: {
                        this.lBP.bdx();
                    }
                }
            }
        }
    }

    private void d(ikp ikp2) {
        assert (ikp2.JK == 1);
        keb keb2 = this.cpp.LI();
        if (!keb2.isAlive()) {
            return;
        }
        if (!this.isServerObject() && this.hwS.atI()) {
            if (ikp2.JL == 3) {
                this.hwS.atK();
            }
            return;
        }
        switch (ikp2.JL) {
            case 1: {
                if (keb2.bXY()) break;
                this.lBP.BJ(589905);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (ikp2.aOE) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (keb2.bXY()) break;
                        this.lBP.BJ(590123);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                if (keb2.bXY()) {
                    this.lBP.BJ(262383);
                    break;
                }
                this.lBP.BJ(590134);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerStateManager", "startFlyingAnimation() Invalid flyingmode found: " + ikp2.JL);
                return;
            }
        }
    }

    private void e(ikp ikp2) {
        assert (!this.isServerObject());
        switch (ikp2.JL) {
            case 3: 
            case 6: {
                this.hwS.atF().xI(1);
                break;
            }
            case 7: {
                this.hwS.atF().xI(3);
            }
        }
    }

    protected final void y(int n2, int n3, int n4) {
        assert (!this.isServerObject());
        assert (n2 > 0);
        assert (n3 > 0);
        assert (n4 > 0);
        dll dll2 = (dll)this.hwS;
        if (!dll2.eS()) {
            return;
        }
        assert (dll2.aqM() != null);
        switch (n2) {
            case 1: {
                dll2.aqM().H(n4);
                break;
            }
            case 5: {
                if (this.LI().Xa() || this.LI().bXY()) {
                    ltk ltk2 = (ltk)this.hwS.eQ();
                    dll2.aqM().a(n3, n4, ltk2.QD(), ltk2.bgQ());
                    break;
                }
                dll2.aqM().a(n3, n4, null, 0);
                break;
            }
            case 6: {
                dll2.aqM().c(n3, n4);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerStateManager", "notifyObjectStateListener() Invalid modetype provided: " + n2);
                assert (false);
                return;
            }
        }
    }

    private void p(int n2, int n3) {
        block0 : switch (n3) {
            case 1: {
                if (n2 == 2) {
                    if (this.hwS.bu() == null) {
                        return;
                    }
                    this.lBP.BJ(196686);
                    this.hwS.KH();
                } else if (n2 == 4) {
                    this.pi();
                    this.hwS.aqU();
                }
                this.hwS.eQ().w(n3);
                break;
            }
            case 2: {
                if (this.hwS.bu() == null) {
                    return;
                }
                this.lBP.BJ(1442063);
                this.hwS.KE();
                this.hwS.eQ().w(n3);
                if (this.cpp.LI().bXH() != 3) break;
                this.lBP.bOz();
                break;
            }
            case 3: {
                if (n2 == 1) {
                    this.lBP.BJ(1442110);
                    this.hwS.cn(true);
                    break;
                }
                this.lBP.BJ(1442189);
                this.hwS.cn(false);
                break;
            }
            case 4: {
                switch (n2) {
                    case 2: {
                        this.hwS.KD();
                        break;
                    }
                    case 3: {
                        this.hwS.KD();
                        if (!this.isServerObject()) break block0;
                        this.LM();
                        break;
                    }
                }
                break;
            }
            case 5: {
                this.cpp.LI().nz(false);
                this.hwS.KF();
                break;
            }
            case 6: {
                break;
            }
            default: {
                return;
            }
        }
    }

    private void cx(int n2) {
        if (n2 == arc.aRb) {
            n2 = arc.aQZ;
        }
        this.hwS.aty().a(n2, (aow)null);
    }

    private void f(ikp ikp2) {
        keb keb2 = this.LI();
        block0 : switch (keb2.aYH()) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                switch (ikp2.aOE) {
                    case 2: {
                        this.cx(arc.aQO);
                        break block0;
                    }
                    case 3: {
                        this.cx(arc.aQZ);
                        break block0;
                    }
                }
                return;
            }
            case 4: {
                switch (ikp2.aOE) {
                    case 2: {
                        this.cx(arc.aQY);
                        break block0;
                    }
                    case 3: {
                        this.cx(arc.aQW);
                        break block0;
                    }
                    case 4: {
                        this.cx(arc.aQW);
                        break block0;
                    }
                }
                return;
            }
            case 6: {
                switch (ikp2.aOE) {
                    case 2: {
                        this.cx(arc.aRe);
                        break block0;
                    }
                    case 3: {
                        this.cx(arc.aQZ);
                        break block0;
                    }
                    case 4: {
                        this.cx(arc.aRb);
                        break block0;
                    }
                }
                return;
            }
            case 7: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

