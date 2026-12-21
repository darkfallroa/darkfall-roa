// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kui
extends lyl {
    private static final boolean Xi = false;
    private aay[] kKS = null;
    private boolean kKT = false;
    private azt WI = null;
    private azt WJ = null;
    private float WK = 0.0f;
    private float kKU = 0.5f;
    private int kKV = 0;

    public kui(dll dll2) {
        super(dll2);
        this.cpt = new iod(this);
    }

    public final aay[] cgq() {
        return this.kKS;
    }

    public final void a(aay[] aayArray) {
        this.kKS = aayArray;
    }

    @Override
    public final azt pg() {
        return this.WI;
    }

    public final void b(azt azt2) {
        this.WI = azt2;
        this.WJ = azt2;
    }

    public final void P(int n2, boolean bl2) {
        if (this.kKS == null || this.kKS.length == 0) {
            return;
        }
        switch (n2) {
            case 1: {
                if (this.kKS[0] == null) break;
                this.kKS[0].aw(bl2);
                break;
            }
            case 2: {
                if (this.kKS[1] == null) break;
                this.kKS[1].aw(bl2);
                break;
            }
            case 3: {
                if (this.kKS.length <= 2 || this.kKS[2] == null) break;
                this.kKS[2].aw(bl2);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public void ph() {
        assert (!this.isServerObject());
        float f2 = this.LG();
        if (this.WK == f2) {
            return;
        }
        this.WK = f2;
        boolean bl2 = this.cpp.LI().bXZ();
        this.hwS.atF().b(this.WK, bl2);
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].aC(this.WK);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.kKS != null && this.kKT) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.MessageDelegator.bv(this.kKS[i2].getGUID());
            }
        }
    }

    @Override
    public void b(bga bga2) {
        super.b(bga2);
        if (this.kKS != null) {
            aay[] aayArray = new aay[this.kKS.length];
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                aayArray[i2] = this.kKS[i2].bF();
            }
            ((kui)bga2).a(aayArray);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cpt.LJ()) {
            assert (this.hwS.bu() != null);
            assert (this.cpt != null);
            this.cpt.bHS();
        }
        if (this.kKS != null) {
            if (this.kKT) {
                int n2 = this.kKS.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (!this.kKS[i2].rq()) continue;
                    this.kKS[i2].doTick(sFGameTime);
                }
            } else if (this.hwS.eR() != null && this.hwS.eR().rK() != null && this.hwS.bu() != null) {
                this.kKT = true;
                int n3 = this.kKS.length;
                for (int i3 = 0; i3 < n3; ++i3) {
                    this.kKS[i3].setGUID(this.MessageDelegator.DT());
                    this.kKS[i3].a(this);
                    this.MessageDelegator.a(this.kKS[i3]);
                }
            }
        }
        this.cgs();
    }

    public yg cgr() {
        if (this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!(this.kKS[i2] instanceof yg)) continue;
                return (yg)this.kKS[i2];
            }
        }
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    public final void a(exf exf2) {
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].a(exf2);
            }
        }
    }

    public final void b(efr efr2, float f2) {
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].b(efr2, f2);
            }
        }
    }

    public final void a(biu biu2, int n2) {
        if (this.kKT && this.kKS != null) {
            int n3 = this.kKS.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].a(biu2, n2);
            }
        }
    }

    public final void ql() {
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].ql();
            }
        }
    }

    public final void d(SFGUID sFGUID, int n2) {
        if (this.kKT && this.kKS != null) {
            int n3 = this.kKS.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].d(sFGUID, n2);
            }
        }
    }

    @Override
    public final void jg() {
        super.jg();
        if (this.LI().bXY() && !this.isServerObject()) {
            ber ber2 = (ber)this.hwS.cde().QG();
            ber2.KN().jg();
        }
    }

    public void bEA() {
        assert (!this.isServerObject());
        assert (this.cpt != null);
        if (this.cpt.LJ()) {
            this.cpt.resetProperties();
        }
    }

    public void di(float f2) {
        assert (!this.isServerObject());
        assert (this.cpt != null);
        this.cpt.di(f2);
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        super.a(keb2, bl2);
        this.hwS.aty().a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        if (this.LI().bXY() && this.WI.Hh()) {
            this.hx(0);
        }
    }

    @Override
    public final void c(azt azt2) {
        assert (azt2 != null);
        if (this.LI().Xa()) {
            if (this.WI.brQ != this.WJ.brQ && !this.WJ.brQ) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
            }
            return;
        }
        if (this.WI.equals(azt2)) {
            return;
        }
        this.WJ = this.WI;
        this.WI = azt2;
        if (this.WJ.brS != this.WI.brS) {
            switch (this.WI.brS) {
                case 0: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
                default: {
                    dkh.c(5, "SFPlayerStateManagerClient", "notifyPhysicsStateChanged() Invalid watercontactstate provided: " + this.WI.brS);
                    assert (false);
                    return;
                }
            }
        }
        boolean bl2 = this.WI.Hh();
        boolean bl3 = this.WJ.Hh();
        if (bl3 != bl2) {
            this.hx(this.WI.brT);
        }
        if (this.WI.brO != this.WJ.brO) {
            if (this.WI.brO) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.WI.brP != this.WJ.brP) {
            if (this.WI.brP) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_CLIMBING);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_CLIMBING);
            }
        }
        if (this.WI.brQ != this.WJ.brQ && !this.WJ.brQ) {
            this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    public final void aq(boolean bl2) {
        assert (this.hwS != null);
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].aq(bl2);
            }
        }
    }

    @Override
    public void pi() {
        super.pi();
        this.WI = new azt();
    }

    public final void jz(float f2) {
        SFGUID sFGUID = this.hwS.atT().cjD();
        if (sFGUID == null) {
            return;
        }
        jjk jjk2 = (jjk)this.MessageDelegator.a(12821, this.GUID, sFGUID);
        jjk2.cm = f2;
        this.MessageDelegator.w(jjk2);
    }

    @Override
    public final void b(boolean[] blArray) {
        assert (this.aYJ != null);
        assert (blArray != null);
        super.b(blArray);
        if (this.LI().bXY() && !this.isServerObject()) {
            ber ber2 = (ber)this.hwS.cde().QG();
            ber2.KN().b(blArray);
        }
    }

    @Override
    public final void a(cyu cyu2, float f2) {
        assert (this.hwS != null);
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].a(cyu2, f2);
            }
        }
    }

    @Override
    public final void b(cyu cyu2) {
        assert (this.hwS != null);
        if (this.kKT && this.kKS != null) {
            int n2 = this.kKS.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kKS[i2].rq()) continue;
                this.kKS[i2].b(cyu2);
            }
        }
    }

    private void cgs() {
        igg igg2 = (igg)this.hwS.bu();
        if (igg2 == null) {
            return;
        }
        if (!igg2.bEm()) {
            return;
        }
        if (this.kKV == this.MessageDelegator.yx().getCurrentPhysicsStep()) {
            return;
        }
        this.kKV = this.MessageDelegator.yx().getCurrentPhysicsStep();
        if (igg2.bEl() == this.kKU) {
            return;
        }
        this.kKU = igg2.bEl();
        if (((dll)this.hwS).eS()) {
            this.jz(this.kKU);
        }
    }

    @Override
    protected void a(ikp ikp2) {
        assert (this.cpt != null);
        if (!this.LI().isAlive()) {
            return;
        }
        this.cpt.bI(ikp2.aOE, ikp2.JL);
        this.y(ikp2.JK, ikp2.aOE, ikp2.JL);
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_LIFEMODE_CHANGED: {
                bxn bxn2;
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
                if (ikp2.aOE == 1 && (bxn2 = ((dll)this.hwS).aqJ()).YB() != null) {
                    bxn2.YE();
                }
                if (!this.kKT || this.kKS == null) break;
                int n2 = this.kKS.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (!this.kKS[i2].rq()) continue;
                    this.kKS[i2].w(ikp2.JL);
                }
                break;
            }
            case HANDLE_WATERCONTACTMODE_CHANGED: {
                this.y(ikp2.JK, ikp2.aOE, ikp2.JL);
                break;
            }
            case NOTIFY_BOBBERMANAGER: {
                if (!this.kKT || this.kKS == null) break;
                this.i(ikp2);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    @Override
    protected void c(int n2, String string, String string2) {
    }

    private void i(ikp ikp2) {
        switch (ikp2.JK) {
            case 4: {
                int n2 = this.kKS.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (!this.kKS[i2].rq()) continue;
                    this.kKS[i2].cE(ikp2.JL);
                }
                break;
            }
            case 5: {
                int n3 = this.kKS.length;
                for (int i3 = 0; i3 < n3; ++i3) {
                    if (!this.kKS[i3].rq()) continue;
                    this.kKS[i3].cF(ikp2.JL);
                }
                break;
            }
            default: {
                return;
            }
        }
    }
}

