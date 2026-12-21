// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class mar
extends ixs {
    private static final int lFe = 0;
    private static final int lFf = 1;
    private lug aCz = null;
    private aoy aCw = new aoy(this);
    private cuf gWa = null;
    private static final double lFg = 43200.0;
    private static final double lFh = 3600.0;
    private static final double lFi = 61200.0;
    private static final double lFj = 60.0;
    private static final double lFk = 3600.0;
    private static final double lFl = 1800.0;
    private double lFm = 0.0;
    private boolean lFn = false;
    private static final int lFo = 55;
    private static final float aiB = 10.0f;
    private double lFp = 0.0;
    private double aiy = 0.0;
    private SFGUID iBG = null;
    private String iCV = "";
    private boolean gki = true;
    private SFGUID aiz = null;
    private fsm aiA = null;
    private SFGUID lFq = null;
    private lwp dph;

    public mar() {
        super(true);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void a(bur bur2) {
        assert (bur2 != null);
        this.iBG = bur2.abX;
        if (this.iBG != null) {
            this.lFp = this.MessageDelegator.yx().TotalTime;
            double d2 = bur2.cRF;
            double d3 = 1800.0;
            if (d3 >= 43200.0) {
                d3 = 0.0;
            }
            d2 = izc.d(d2, d3, 43200.0);
            this.aiy = this.MessageDelegator.yx().TotalTime + d2 - 43200.0;
            this.aG(true);
            this.aJ(d2);
        } else {
            this.aJ(1.0);
        }
        this.cvz();
    }

    private void cvv() {
        if (this.iBG != null) {
            ipn ipn2 = (ipn)this.MessageDelegator.a(24068, this.getGUID(), this.iBG);
            ipn2.dHC = this.lFq;
            ipn2.RZ = this.getGUID();
            ipn2.iHj = this.dph.bzN();
            ipn2.iHi = this.dph.xv();
            ipn2.RY = this.dph.xx();
            ipn2.iHh = this.bu().getPosition();
            ipn2.LZ = 3;
            this.MessageDelegator.w(ipn2);
            aul aul2 = (aul)this.MessageDelegator.a(13825, this.getGUID(), this.iBG);
            this.MessageDelegator.w(aul2);
        }
    }

    public void b(bur bur2) {
        double d2 = this.aiy + 43200.0 - this.MessageDelegator.yx().TotalTime;
        if (this.gki || d2 <= 0.0) {
            bur2.abX = null;
            bur2.cRF = 0L;
            bur2.cRG = 0L;
        } else {
            bur2.abX = this.iBG;
            bur2.cRF = (long)d2;
            bur2.cRG = 0L;
        }
        this.cvy();
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        if (this.iBG != null) {
            this.tB();
            this.cvx();
            if (!this.gki) {
                double d2 = this.aiy + 43200.0 - this.MessageDelegator.yx().TotalTime;
                if (d2 >= 0.0 && d2 < 3600.0 && this.lFm + 60.0 < this.MessageDelegator.yx().TotalTime) {
                    this.lFm = this.MessageDelegator.yx().TotalTime;
                    if (d2 == 0.0) {
                        d2 = 1.0;
                    }
                    int n2 = (int)d2 / 60;
                    this.kg("[" + Integer.toString(n2) + "]Control Point Controlled by " + this.iCV);
                }
                if (d2 >= 0.0 && d2 < 1800.0 && !this.lFn) {
                    this.f(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_VULNERABLE_SOON_GLOBAL, new fsj(this.dph.bzN()), new fsj(Integer.toString(30)));
                    this.lFn = true;
                }
            }
        }
        this.cvw();
    }

    private void tB() {
        if (this.gki) {
            return;
        }
        if (this.aiy + 43200.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        uh uh2 = (uh)this.MessageDelegator.a(24069, this.getGUID(), this.iBG);
        uh2.RV = 3;
        uh2.RZ = this.getGUID();
        this.MessageDelegator.w(uh2);
        this.aG(false);
        this.ty();
        this.kg("Vulnerable Control Point Controlled by " + this.iCV);
        this.lFn = false;
    }

    private void cvw() {
        if (this.lFp + 3600.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.lFp = this.MessageDelegator.yx().TotalTime;
        if (this.iBG == null) {
            return;
        }
        int n2 = this.dph.xx();
        int n3 = n2 * 55;
        uh uh2 = (uh)this.MessageDelegator.a(24069, this.getGUID(), this.iBG);
        uh2.RV = 1;
        uh2.RX = n2;
        uh2.RW = n3;
        uh2.RZ = this.getGUID();
        this.MessageDelegator.w(uh2);
    }

    private void cvx() {
        if (this.aiy + 61200.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        if (this.iBG == null) {
            return;
        }
        got got2 = (got)this.MessageDelegator.a(24070, this.getGUID(), this.iBG);
        got2.aDY = null;
        got2.aDX = 1;
        got2.RZ = this.getGUID();
        this.MessageDelegator.w(got2);
        this.t(null, "");
        this.kg("Free Village Control Point");
    }

    private void t(SFGUID sFGUID, String string) {
        this.iBG = sFGUID;
        this.iCV = string;
        this.aJ(43200.0);
    }

    private void aJ(double d2) {
        btz btz2 = (btz)this.MessageDelegator.a(11099, this.getGUID(), bvd.cZv);
        btz2.Position = this.bu().getPosition();
        btz2.Duration = d2;
        btz2.amg = this.MessageDelegator.yx().TotalTime;
        btz2.bxp = 0;
        btz2.cQS = this.getGUID();
        btz2.DisplayName = this.dph.bzN();
        btz2.ResourceType = lft.lbU;
        this.MessageDelegator.w(btz2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                case 12812: {
                    this.a((aem)sFMessageBase);
                    break;
                }
                case 13826: {
                    this.a((iiy)sFMessageBase);
                    break;
                }
                case 24074: {
                    this.a((fwb)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    private void cvy() {
        long l2 = this.lFq != null ? this.lFq.getGUID() : 0L;
        String string = "Insert Into village_lastcapturer Values(" + hip.bba + "," + hip.bbb + "," + this.dph.Zw().getGUID() + "," + l2 + ")" + " On duplicate Key Update LastCapturerPSOGUID=" + l2;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(0);
        this.MessageDelegator.b(bck2);
    }

    private void cvz() {
        String string = "Select LastCapturerPSOGUID From village_lastcapturer  Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   ControlPointGUID=" + this.dph.Zw().getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            if (ekn2.getContext() == 1) {
                this.cvv();
            }
            dkh.c(5, "SFControlPointServer", "handleSqlResultMessage() SQL Result NULL.");
            assert (false);
            return;
        }
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                if (hsy2.getErrorCode() == 0) break;
                dkh.c(5, "SFControlPointServer", "handleSqlResultMessage() SQL error storing last capturer.");
                assert (false);
                break;
            }
            case 1: {
                czn[] cznArray;
                if (hsy2.getErrorCode() != 0) {
                    dkh.c(5, "SFControlPointServer", "handleSqlResultMessage() SQL error fetching last capturer.");
                    assert (false);
                    break;
                }
                hiu[] hiuArray = hsy2.bxb();
                if (hiuArray == null || hiuArray.length != 1 || hiuArray[0] == null || (cznArray = hiuArray[0].bqM()) == null || cznArray.length != 1 || cznArray[0] == null) break;
                try {
                    long l2 = Long.parseLong(cznArray[0].toString());
                    SFGUID sFGUID = SFGUID.fromLong(l2);
                    if (!bvd.jD(sFGUID.getObjectSpaceGUID())) break;
                    this.lFq = sFGUID;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFControlPointServer", "handleSqlResultMessage() Number format exception for " + cznArray[0].toString());
                    assert (false);
                    break;
                }
            }
        }
        if (n2 == 1) {
            this.cvv();
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public lug aXa() {
        return this.aCz;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    @Override
    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 == null) {
                dkh.c(5, "SFControlPointServer", "handleFloatAttributeBelowMin() LastEventOccured is null.");
                dkh.c(5, "SFControlPointServer", "handleFloatAttributeBelowMin() Either a bug or someone changed the health through a chatcommand.");
                return;
            }
            assert (fsm2.IW != null);
            if (this.aiz != null) {
                return;
            }
            if (fsm2.IW == null) {
                this.tz();
                efr2.cL(10.0f);
                return;
            }
            this.aiA = fsm2;
            if (hsj.bvJ().isDescendant(fsm2.NG, lft.kYd)) {
                this.tz();
                efr2.cL(10.0f);
                return;
            }
            this.aiz = bvd.dO(fsm2.IW);
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.aiz);
            this.MessageDelegator.w(gmi2);
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
    }

    private void a(iiy iiy2) {
        if (this.iBG != null && this.iBG.equals(iiy2.nu())) {
            this.kg("Control Point Controlled by " + iiy2.oP());
        }
    }

    private void a(aem aem2) {
        acn acn2;
        if (aem2.nu() == null || SFGUID.RESERVED_GUID.equals(aem2.nu())) {
            this.a(this.aiz, SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAN_NOT_CONQUER_BECAUSE_OF_CLAN, new hbe[]{null});
            this.aiz = null;
            this.aiA = null;
            efr efr2 = (efr)this.aup().js(352);
            this.tz();
            efr2.cL(10.0f);
            return;
        }
        if (aem2.IM()) {
            this.a(this.aiz, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CONTROL_POINT_CONQUEST_NOT_PERMITTED, new hbe[0]);
            this.aiz = null;
            this.aiA = null;
            efr efr3 = (efr)this.aup().js(352);
            this.tz();
            efr3.cL(10.0f);
            return;
        }
        if (this.aiA != null) {
            this.aCw.a(5, this.aiA);
        }
        this.ty();
        this.aG(true);
        if (this.iBG != null && !this.iBG.equals(aem2.nu())) {
            acn2 = (got)this.MessageDelegator.a(24070, this.getGUID(), this.iBG);
            ((got)acn2).aDY = aem2.oP();
            ((got)acn2).aDX = 2;
            ((got)acn2).RZ = this.getGUID();
            this.MessageDelegator.w(acn2);
        }
        this.lFq = this.aiz;
        acn2 = (ipn)this.MessageDelegator.a(24068, this.getGUID(), aem2.nu());
        acn2.dHC = this.lFq;
        acn2.RZ = this.getGUID();
        acn2.iHj = this.dph.bzN();
        acn2.iHi = this.dph.xv();
        acn2.RY = this.dph.xx();
        acn2.iHh = this.bu().getPosition();
        if (this.iBG != null && this.iBG.equals(aem2.nu())) {
            acn2.LZ = 1;
            this.kg("Control Point Controlled by " + aem2.oP());
        } else {
            this.kg("Control Point Controlled by " + aem2.oP());
            acn2.LZ = 2;
        }
        this.MessageDelegator.w(acn2);
        this.aiz = null;
        this.aiy = this.MessageDelegator.yx().TotalTime;
        this.t(aem2.nu(), aem2.oP());
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }

    @Override
    protected void q() {
        super.q();
    }

    public void jo() {
        this.q();
        this.aJ(1.0);
    }

    public cuf aXc() {
        return this.gWa;
    }

    public void c(cuf cuf2) {
        this.gWa = cuf2;
    }

    private void aG(boolean bl2) {
        this.gki = !bl2;
        bka bka2 = (bka)this.aup().js(352);
        assert (bka2 != null);
        if (bl2) {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void ty() {
        this.tz();
        ((bka)this.baZ().jt(352)).abq();
    }

    protected void tz() {
        dsy dsy2 = this.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFControlPointServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFControlPointServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    public final lwp cvA() {
        return this.dph;
    }

    public final void a(lwp lwp2) {
        this.dph = lwp2;
    }

    private void a(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void f(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(sFChatConstants$ChatNotificationType);
        anq2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(anq2);
    }

    private void a(fwb fwb2) {
        if (this.iBG == null) {
            return;
        }
        if (!this.iBG.equals(fwb2.L)) {
            return;
        }
        this.t(null, "");
        this.iBG = null;
        this.iCV = null;
        this.kg("Free Village Control Point");
        this.aG(false);
        this.ty();
        this.aJ(1.0);
    }
}

