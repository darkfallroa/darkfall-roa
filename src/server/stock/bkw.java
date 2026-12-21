// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bkw
extends jle
implements dhv {
    public static int cBe = 0x320000;
    public static boolean cBf = true;
    private final gop cBg;
    private int fw = 0;
    private SFGUID fv = null;
    private SFGUID cBh = null;
    private int cBi = 0;
    private int cBj = 0;
    private boolean cBk = false;
    private fpr cBl = null;
    private boolean cBm = false;
    private int cBn = -1;
    private mq clM;
    private double cBo = 0.0;

    public bkw(knc knc2) {
        super(knc2);
        this.cBg = new gop(knc2);
    }

    @Override
    public final gop QB() {
        return this.cBg;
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
        dkh.c(5, "SFControllerManagerPlayerServer", "getExternalObject() Should not be called on the server.");
        assert (false);
        return null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.cBg.doTick(sFGameTime);
        if (cBf && this.clM != null && this.aZn != null && this.aZn.iH().LI().bXW()) {
            this.clM = null;
            return;
        }
        if (!this.cBm) {
            return;
        }
        if (dgt.ab(this.MessageDelegator.yx().TotalTime) == this.cBn) {
            return;
        }
        this.QH();
    }

    private void QH() {
        if (this.aZn == null) {
            return;
        }
        if (this.aZn.bu() == null) {
            return;
        }
        mq mq2 = new mq(dgt.ab(this.MessageDelegator.yx().TotalTime), new eog(this.aZn.bu().getPosition()), this.aZn.bu().getRotation(), true);
        SFGUID sFGUID = this.aZn.bu().getGUID();
        this.cBn = mq2.vS;
        this.a(sFGUID, mq2);
    }

    public void KA() {
        if (this.aZn == null) {
            return;
        }
        if (this.aZn.bu() == null) {
            return;
        }
        this.cBm = true;
        this.cBn = dgt.ab(this.MessageDelegator.yx().TotalTime);
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (!this.aZn.KL()) {
            this.cBg.initialize();
        }
    }

    public final boolean QI() {
        return this.fw != 0;
    }

    @Override
    public final boolean QJ() {
        return this.fw == 1;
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
    public void w(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFControllerManagerPlayerServer", "notifyLifeModeChanged() LifeMode is invalid.");
            return;
        }
        this.cBg.w(n2);
    }

    @Override
    public final void cF(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFControllerManagerPlayerServer", "notifyPostureModeChanged() PostureMode is invalid.");
            return;
        }
        this.cBg.cF(n2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5121: {
                this.a((fpr)sFMessageBase);
                break;
            }
            case 5122: {
                this.a((bte)sFMessageBase);
                break;
            }
            case 20482: {
                this.a((gbk)sFMessageBase);
                break;
            }
            case 20484: {
                this.a((hsu)sFMessageBase);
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
    protected final void a(exx exx2) {
        if (exx2.aQa == null) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (!exx2.aQa.jI().aFo()) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() WorldPosition NOT in valid range: " + exx2.aQa.jI());
            return;
        }
        if (!exx2.aQa.jJ().bOY()) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() Rotation not unit: " + exx2.aQa.jJ());
            return;
        }
        if (this.cBm) {
            return;
        }
        keb keb2 = this.aZn.iH().LI();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (keb2.QI()) {
            return;
        }
        if (this.aZn.bu() == null) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        this.h(exx2.aQa);
        SFGUID sFGUID = this.aZn.bu().getGUID();
        this.a(sFGUID, exx2.aQa);
        SFVector3 sFVector3 = exx2.aQa.jH();
        jei jei2 = exx2.aQa.jJ();
        this.aZn.bu().k(sFVector3, jei2);
        ((beo)this.aZn).KC();
    }

    private void a(fpr fpr2) {
        this.clM = null;
        if (fpr2.cPO <= 0) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerUnlockMessage() ControllerType is invalid.");
            return;
        }
        if (this.cBk) {
            if (this.cBl == null) {
                this.cBl = fpr2;
            } else {
                assert (this.cBl.fv.equals(fpr2.fv));
                assert (this.cBl.cPO != fpr2.cPO);
                this.cBl = null;
            }
            return;
        }
        switch (fpr2.cPO) {
            case 1: {
                break;
            }
            case 8: {
                assert (this.fw == 0);
                assert (this.fv == null);
                if (fpr2.fv == null) {
                    dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalObjectGUID is null.");
                    return;
                }
                if (fpr2.cBh == null) {
                    dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalMeshObjectGUID is null.");
                    return;
                }
                if (fpr2.cBi <= 0) {
                    dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalObjectResourceType is invalid.");
                    return;
                }
                switch (fpr2.fw) {
                    case 1: 
                    case 3: 
                    case 4: 
                    case 5: {
                        break;
                    }
                    default: {
                        dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() Invalid externalobjecttype provided: " + fpr2.fw);
                        assert (false);
                        return;
                    }
                }
                this.fw = fpr2.fw;
                this.fv = fpr2.fv;
                this.cBh = fpr2.cBh;
                this.cBi = fpr2.cBi;
                this.cBj = fpr2.cBj;
                this.cBk = true;
                break;
            }
            case 9: {
                assert (this.fw != 0);
                assert (this.fv != null);
                this.fw = 0;
                this.fv = null;
                this.cBh = null;
                this.cBi = 0;
                this.cBj = 0;
                this.cBk = true;
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() Invalid controllertype provided: " + fpr2.cPO);
                return;
            }
        }
        SFGUID sFGUID = this.aZn.atU().boz();
        fpr2.l(this.GUID);
        fpr2.hD(sFGUID);
        this.MessageDelegator.d(fpr2);
    }

    private void a(bte bte2) {
        if (bte2.cPO <= 0) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeResultMessage() ControllerType is invalid.");
            return;
        }
        assert (this.cBk);
        switch (bte2.cPO) {
            case 8: {
                this.cBk = false;
                break;
            }
            case 9: {
                this.cBk = false;
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerPlayerServer", "handleControllerChangeResultMessage() Unhandled controllertype provided: " + bte2.cPO);
                return;
            }
        }
        if (this.cBl != null) {
            fpr fpr2 = this.cBl;
            this.cBl = null;
            this.a(fpr2);
        }
    }

    private void a(hsu hsu2) {
        if (this.fw == 0) {
            return;
        }
        keb keb2 = this.aZn.iH().LI();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (!keb2.QI()) {
            return;
        }
        if (this.aZn.bu() == null) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementAttachedObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        assert (this.fv != null);
        assert (this.cBh != null);
        assert (this.cBi > 0);
        this.a(this.bKm().bu().getGUID(), hsu2.aQa);
        if (this.aZn.atE()) {
            this.aZn.bu().setPosition(hsu2.aQa.jH());
            ((beo)this.aZn).KC();
        }
    }

    private void a(gbk gbk2) {
        if (gbk2.aQa == null) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() PositionalData is null.");
            return;
        }
        if (!gbk2.aQa.jI().aFo()) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() WorldPosition NOT in valid range: " + gbk2.aQa.jI());
            return;
        }
        if (!gbk2.aQa.jJ().bOY()) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() Rotation not unit: " + gbk2.aQa.jJ());
            return;
        }
        if (this.fw == 0) {
            return;
        }
        keb keb2 = this.aZn.iH().LI();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (!keb2.QI()) {
            return;
        }
        if (this.aZn.bu() == null) {
            dkh.c(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        assert (this.fv != null);
        assert (this.cBh != null);
        assert (this.cBi > 0);
        this.b(this.fv, gbk2.aQa);
        this.a(this.cBh, gbk2.aQa);
        this.h(gbk2.aQa);
        this.a(this.bKm().bu().getGUID(), gbk2.aQa);
        if (this.aZn.atE()) {
            this.aZn.bu().setPosition(gbk2.aQa.jH());
            ((beo)this.aZn).KC();
        }
    }

    private void b(SFGUID sFGUID, mq mq2) {
        gbk gbk2 = (gbk)this.MessageDelegator.a(20482, this.GUID, sFGUID);
        gbk2.aQa = mq2;
        this.MessageDelegator.d(gbk2);
    }

    private void h(mq mq2) {
        if (!cBf) {
            this.clM = null;
            return;
        }
        if (this.aZn.Kw() == null) {
            return;
        }
        if (mq2 != null && this.clM != null) {
            int n2 = this.clM.vU - mq2.vU;
            int n3 = this.clM.vW - mq2.vW;
            if (n2 < 0) {
                n2 = -n2;
            }
            if (n3 < 0) {
                n3 = -n3;
            }
            if (this.aZn != null && (n2 > cBe || n3 > cBe)) {
                dkh.c(4, "SFControllerManagerPlayerServer", "checkPositionDeltas(): [" + this.aZn.getGUID() + "] LastPS " + this.clM.vS + " CurPS " + mq2.vS + " Previous " + new eog(this.clM.vU, this.clM.vV, this.clM.vW).aFp() + " New " + new eog(mq2.vU, mq2.vV, mq2.vW).aFp());
                if (this.MessageDelegator != null && this.MessageDelegator.yx().TotalTime - this.cBo > 5.0 && this.aZn.Kw().bRw().ordinal() <= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    SFVector3 sFVector3 = this.clM.jH();
                    SFVector3 sFVector32 = mq2.jH();
                    String string = ((beo)this.aZn).Kw().kQ();
                    o o2 = hip.cd(sFVector3);
                    o o3 = hip.cd(sFVector32);
                    String string2 = hip.bY(sFVector3);
                    String string3 = hip.bY(sFVector32);
                    String string4 = o2.getX() < 0 ? "" + -o2.getX() / 60 + "'" + -o2.getX() % 60 + "W" : "" + o2.getX() / 60 + "'" + o2.getX() % 60 + "E";
                    string4 = o2.getY() < 0 ? string4 + " " + -o2.getY() / 60 + "'" + -o2.getY() % 60 + "N" : string4 + " " + o2.getY() / 60 + "'" + o2.getY() % 60 + "S";
                    String string5 = o3.getX() < 0 ? "" + -o3.getX() / 60 + "'" + -o3.getX() % 60 + "W" : "" + o3.getX() / 60 + "'" + o3.getX() % 60 + "E";
                    string5 = o3.getY() < 0 ? string5 + " " + -o3.getY() / 60 + "'" + -o3.getY() % 60 + "N" : string5 + " " + o3.getY() / 60 + "'" + o3.getY() % 60 + "S";
                    float f2 = SFVector3.distance(sFVector3, sFVector32);
                    hsg hsg2 = (hsg)this.MessageDelegator.a(2346, this.getGUID(), bvd.cWb);
                    hsg2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal();
                    hsg2.dNk = "Potential " + (int)f2 + "m teleport by '" + string + "'. Previous position " + string4 + " (" + string2 + "), New position " + string5 + " (" + string3 + ")";
                    this.MessageDelegator.d(hsg2);
                    this.cBo = this.MessageDelegator.yx().TotalTime;
                }
            }
        }
        this.clM = mq2;
    }
}

