// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ltk
extends igu
implements dhv {
    private static final int ltM = 5;
    private mu ltN = null;
    private fim ltO = null;
    private fei ltP = null;
    private final gop cBg;
    private int fw = 0;
    private SFGUID fv = null;
    private SFGUID cBh = null;
    private int cBi = 0;
    private int cBj = 0;
    private mp ltQ = null;

    public ltk(knc knc2) {
        super(knc2);
        this.cBg = new gop(knc2);
    }

    public final fim cqI() {
        return this.ltO;
    }

    @Override
    public final gop QB() {
        return this.cBg;
    }

    public final int bgQ() {
        return this.fw;
    }

    @Override
    public final SFGUID QC() {
        return this.fv;
    }

    @Override
    public final SFGUID QD() {
        return this.cBh;
    }

    public int QE() {
        return this.cBi;
    }

    public final int QF() {
        return this.cBj;
    }

    @Override
    public final mp QG() {
        return this.ltQ;
    }

    @Override
    public final void xI(int n2) {
        if (this.QI()) {
            if (!(this.ltQ instanceof gvv)) {
                return;
            }
            switch (n2) {
                case 2: 
                case 10: {
                    gvv gvv2 = (gvv)this.ltQ;
                    gvv2.xI(n2);
                    break;
                }
            }
            return;
        }
        switch (n2) {
            case 1: {
                this.iRX = this.ltP;
                break;
            }
            case 3: {
                this.iRX = this.ltO;
                break;
            }
            case 5: {
                this.iRX = this.ltN;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.cBg.doTick(sFGameTime);
        if (this.QI() && this.ltQ != null && this.ltQ.iL()) {
            int n2 = this.ltQ.iM();
            int n3 = 0;
            if (n2 > 5) {
                n3 = n2 - 5;
            }
            for (int i2 = n3; i2 < n2; ++i2) {
                mq mq2 = this.ltQ.aV(i2);
                assert (mq2 != null);
                gbk gbk2 = (gbk)this.MessageDelegator.a(20482, this.GUID, this.aZn.atH());
                gbk2.aQa = mq2;
                this.MessageDelegator.d(gbk2);
            }
            this.ltQ.iN();
        }
    }

    @Override
    public final boolean QJ() {
        return this.fw == 1;
    }

    @Override
    public final boolean QI() {
        return this.fw != 0;
    }

    @Override
    public final boolean QK() {
        return this.fw == 3;
    }

    @Override
    public final boolean QL() {
        return this.fw == 5;
    }

    @Override
    public final boolean QM() {
        return this.fw == 4;
    }

    @Override
    public final void n(SFVector3 sFVector3) {
        if (this.QI()) {
            if (this.ltQ == null) {
                return;
            }
            this.ltQ.n(sFVector3);
        } else {
            super.n(sFVector3);
        }
    }

    @Override
    public final void o(SFVector3 sFVector3) {
        if (this.QI()) {
            if (this.ltQ != null) {
                this.ltQ.o(sFVector3);
            }
        } else {
            super.o(sFVector3);
        }
    }

    @Override
    public final void jg() {
        if (this.QI()) {
            if (this.ltQ != null) {
                this.ltQ.jg();
            }
        } else {
            super.jg();
        }
    }

    @Override
    public void w(int n2) {
        if (n2 <= 0) {
            return;
        }
        this.cBg.w(n2);
    }

    @Override
    public final void bIP() {
        if (((dll)this.aZn).eS()) {
            this.iRX = this.ltP;
        }
    }

    @Override
    public final void m(mq mq2) {
        if (this.QI()) {
            return;
        }
        exx exx2 = (exx)this.MessageDelegator.a(20483, this.GUID, this.aZn.atH());
        exx2.aQa = mq2;
        this.MessageDelegator.d(exx2);
    }

    @Override
    public final void cF(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.iRW == null) {
            return;
        }
        this.cBg.cF(n2);
    }

    @Override
    public final void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        assert (sFVector33 != null);
        if (this.QI() && this.ltQ != null) {
            this.ltQ.a(sFVector3, sFVector32, sFVector33);
        } else {
            super.a(sFVector3, sFVector32, sFVector33);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5121: {
                this.a((fpr)sFMessageBase);
                break;
            }
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 12294: {
                this.handleObserverObserveStatusMessage((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5385: {
                this.cBg.a((oc)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void bEB() {
        assert (this.iRW == null);
        assert (this.ltN == null);
        assert (this.ltO == null);
        assert (this.ltP == null);
        this.ltN = new mu(this.aZn);
        this.ltN.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.ltN);
        this.ltO = new fim(this.aZn);
        this.ltO.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.ltO);
        this.ltP = new fei(this.aZn);
        this.ltP.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.ltP);
        this.iRX = this.ltP;
        this.ltN.jL();
        this.ltO.jL();
        this.ltP.jL();
    }

    @Override
    protected final void bEC() {
        if (this.ltN.bKo()) {
            this.ltN.jM();
        }
        if (this.ltO.bKo()) {
            this.ltO.jM();
        }
        if (this.ltP.bKo()) {
            this.ltP.jM();
        }
        this.MessageDelegator.bv(this.ltN.getGUID());
        this.MessageDelegator.bv(this.ltO.getGUID());
        this.MessageDelegator.bv(this.ltP.getGUID());
    }

    private void a(fpr fpr2) {
        assert (this.aZn.bu() != null);
        if (fpr2.cPO <= 0) {
            dkh.c(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() ControllerType is invalid.");
            return;
        }
        switch (fpr2.cPO) {
            case 3: {
                this.iRX = this.ltO;
                break;
            }
            case 8: {
                assert (this.fw == 0);
                assert (this.fv == null);
                if (fpr2.fv == null) {
                    dkh.c(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() ExternalObjectGUID is null.");
                    return;
                }
                switch (fpr2.fw) {
                    case 1: 
                    case 3: 
                    case 4: {
                        break;
                    }
                    case 5: {
                        if (this.aZn.iH().pg().brO) break;
                        this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
                        break;
                    }
                    default: {
                        dkh.c(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() Invalid externalobjecttype provided: " + fpr2.fw);
                        assert (false);
                        return;
                    }
                }
                this.fw = fpr2.fw;
                this.fv = bvd.i(fpr2.fv, this.GUID.getNodeID());
                igg igg2 = (igg)this.aZn.bu();
                igg2.nV().Rx();
                if (this.iRW != null) {
                    this.iRW.bKr();
                    this.iRW = null;
                }
                this.dY(this.fv);
                break;
            }
            case 9: {
                assert (this.fw != 0);
                assert (this.fv != null);
                assert (this.ltQ != null);
                this.ltQ.jf();
                SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes = null;
                azt azt2 = null;
                boolean bl2 = false;
                switch (this.fw) {
                    case 1: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        azt2 = ((lqy)((grm)this.ltQ).Tb()).pg();
                        azt2.brS = 0;
                        bl2 = true;
                        break;
                    }
                    case 3: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        break;
                    }
                    case 5: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        azt2 = ((dgj)((fth)this.ltQ).bSy()).pg();
                        break;
                    }
                    case 4: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_UNMOUNTED;
                        azt2 = ((brb)((gvv)this.ltQ).KN()).pg();
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.fw = 0;
                igg igg3 = (igg)this.aZn.bu();
                igg3.nV().Rw();
                this.ng(true);
                this.cqJ();
                this.fv = null;
                this.cBh = null;
                this.ltQ = null;
                this.cBi = 0;
                this.cBj = 0;
                if (azt2 != null) {
                    kui kui2 = (kui)this.aZn.iH();
                    kui2.b(azt2);
                    ((dll)this.aZn).aqK().eL(true);
                }
                this.aZn.iH().a(sFObjectStateConstants$EventTypes);
                this.LN(fpr2.cPO);
                if (!bl2) break;
                this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() Invalid controllertype provided: " + fpr2.cPO);
                return;
            }
        }
    }

    private void b(apm apm2) {
        assert (this.QI());
        assert (this.fv != null);
        assert (this.ltQ == null);
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.fv);
        if (kof2 == null) {
            dkh.c(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() ExternalObject " + this.fv + " was not found.");
            assert (false);
            return;
        }
        if (!(kof2 instanceof mp)) {
            dkh.c(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() ExternalObject not a SFOwnedPhysicalObject: " + kof2.getClass().getName());
            assert (false);
            return;
        }
        this.ltQ = (mp)kof2;
        this.ltQ.N(this.aZn.getGUID());
        this.ltQ.je();
        assert (this.ltQ.bu() != null);
        this.cBh = this.ltQ.bu().getGUID();
        this.cBi = this.ltQ.br();
        switch (this.fw) {
            case 1: {
                this.cBj = 0;
                this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 3: {
                this.cBj = this.cBi;
                this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 5: {
                if (kof2 instanceof fth) {
                    fth fth2 = (fth)kof2;
                    this.cBj = fth2.aWs() != null ? fth2.aWs().br() : 0;
                }
                this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 4: {
                this.aZn.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_MOUNTED);
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() Invalid externalobjecttype provided: " + this.fw);
                return;
            }
        }
        this.ng(false);
        this.cqJ();
        this.LN(8);
    }

    private void handleObserverObserveStatusMessage(kae kae2) {
        this.fk(this.fv);
    }

    private void po(boolean bl2) {
        assert (this.aZn.getGUID() != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.ey(false);
        igp2.mP(false);
        igp2.i(this.getGUID());
        igp2.c(this.aZn.cp());
        igp2.Cn(1);
        igp2.setCollider(bl2);
        this.MessageDelegator.a(igp2);
    }

    private void cqJ() {
        dll dll2 = (dll)this.aZn;
        assert (dll2.eS());
        assert (dll2.aqM() != null);
        switch (this.fw) {
            case 0: {
                this.po(true);
                break;
            }
            case 1: 
            case 3: 
            case 5: {
                assert (this.fv != null);
                ltp ltp2 = ltp.cqN();
                ltp2.df(this.ltQ.jl());
                ltp2.Y(this.ltQ.jn());
                ltp2.kl(this.ltQ.jm());
                ltp2.hZ(this.ltQ.getGUID());
                ltp2.mW(this.ltQ.bu().Jr());
                switch (this.fw) {
                    case 1: {
                        ltp2.wK(1);
                        break;
                    }
                    case 3: {
                        ltp2.wK(2);
                        break;
                    }
                    case 5: {
                        ltp2.wK(4);
                        break;
                    }
                    default: {
                        dkh.c(5, "SFControllerManagerPlayerClient", "sendCharacterInfoMessage() ");
                        assert (false);
                        return;
                    }
                }
                this.po(false);
                break;
            }
            case 4: {
                assert (this.fv != null);
                ltp ltp3 = ltp.cqN();
                ltp3.df(this.ltQ.jl());
                ltp3.Y(this.ltQ.jn());
                ltp3.kl(this.ltQ.jm());
                ltp3.hZ(this.ltQ.getGUID());
                ltp3.mW(this.ltQ.bu().Jr());
                this.po(false);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void LN(int n2) {
        SFGUID sFGUID = this.aZn.atH();
        bte bte2 = (bte)this.MessageDelegator.a(5122, this.GUID, sFGUID);
        bte2.cPN = true;
        bte2.cPO = n2;
        this.MessageDelegator.w(bte2);
    }

    private void fk(SFGUID sFGUID) {
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.aNN = 2;
        ggn2.hkm = true;
        this.MessageDelegator.w(ggn2);
    }

    private void dY(SFGUID sFGUID) {
        assert (sFGUID != null);
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
    }

    private void ng(boolean bl2) {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(1);
        igp2.i(this.GUID);
        igp2.c(this.aZn.bu().Jr());
        igp2.setCollider(bl2);
        this.MessageDelegator.a(igp2);
    }
}

