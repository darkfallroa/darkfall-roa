// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class egw
extends kob {
    private static final int kR = 2;
    private static final int flB = 3;
    private SFGUID abE = null;
    private int M = -1;
    private int Race = 0;
    private int kS = 0;
    private String K = null;

    public egw(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        this.abE = this.bMO().nu();
        this.M = this.bMN().eNN.EC().getObjectSpaceGUID();
        if (this.bMN().eKK != null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if (this.abE == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        lgk lgk2 = (lgk)this.MessageDelegator.a(13897, this.getGUID(), this.abE);
        lgk2.abb = this.bMN().eNN.EC();
        this.MessageDelegator.w(lgk2);
    }

    private void a(gkz gkz2) {
        boolean bl2 = gkz2.hrQ;
        if (bl2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_BANNED, new String[0]));
            this.Dt();
            return;
        }
        boolean bl3 = gkz2.hrP;
        if (bl3) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_KOS_LIST, new String[0]));
            this.Dt();
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bMN().eNN.EC());
        gmi2.mP(true);
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        this.Race = aem2.uw();
        this.kS = aem2.getAlignment();
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments,ClanName FROM clan_info WHERE ClanGUID=" + this.abE.getGUID() + " AND   WorldID=" + hip.bbb + " AND   GameID=" + hip.bba;
        this.d(string, 2, "Darkfall_Read");
    }

    private void e(hiu[] hiuArray) {
        Object object;
        if (hiuArray.length == 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            this.Dt();
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 4) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        int n2 = -1;
        try {
            n2 = cznArray[0] != null ? Integer.parseInt(cznArray[0].toString()) : 2;
        }
        catch (NumberFormatException numberFormatException) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        boolean bl2 = cznArray[1] != null ? cznArray[1].toString().contains(String.valueOf(this.Race)) : false;
        boolean bl3 = false;
        if (cznArray[2] != null) {
            object = cznArray[2].toString().split(":");
            bl3 = ((String[])object).length > 1 ? true : (this.kS > 0 ? object[0].equals(String.valueOf(igs.nC("Good"))) : object[0].equals(String.valueOf(igs.nC("Evil"))));
        }
        this.K = cznArray[3] != null ? cznArray[3].toString() : null;
        switch (n2) {
            case 1: {
                if (!bl2) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE, this.K));
                    this.Dt();
                    return;
                }
                if (!bl3) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT, this.K));
                    this.Dt();
                    return;
                }
                object = "Call insertPlayerApplication(" + hip.bba + "," + hip.bbb + "," + this.abE.getGUID() + "," + this.M + ")";
                this.d((String)object, 3, "Darkfall");
                break;
            }
            case 2: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS, this.K));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
            }
        }
    }

    private void b(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0 || hiuArray == null || lpsArray == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        int n2 = ekn2.getContext();
        switch (n2) {
            case 2: {
                this.e(hiuArray);
                break;
            }
            case 3: {
                this.f(hiuArray);
            }
        }
    }

    private void f(hiu[] hiuArray) {
        if (hiuArray.length != 1 || hiuArray[0].bqM() == null || hiuArray[0].bqM().length != 2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        try {
            int n2 = Integer.parseInt(hiuArray[0].bqM()[0].toString());
            if (n2 == 1) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN, new String[0]));
                this.Dt();
                return;
            }
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN, this.K));
            this.Dt();
            return;
        }
        catch (NumberFormatException numberFormatException) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
    }

    private void d(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13898: {
                this.a((gkz)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.abE = null;
        this.K = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

