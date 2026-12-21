// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class dil
extends kob {
    private boolean esn = false;
    private int[] mp = null;
    private boolean mq = false;
    private boolean mr = false;

    public dil(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMO().nu();
        SFGUID sFGUID2 = this.bMN().eKK;
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canChangeConfiguration()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dt();
            return;
        }
        this.esn = this.bMO().bKb();
        String string = this.esn ? String.valueOf(1) : String.valueOf(2);
        String string2 = this.bMO().bKc();
        String string3 = this.bMO().bKe();
        if (string2 == null || string3 == null || string2.trim().equals("''") || string3.trim().equals("''")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.mp = this.bMO().bKd();
        if (this.bMO().bKf() != null && this.bMO().bKf().length > 0) {
            if (this.bMO().bKf().length > 1) {
                this.mr = true;
                this.mq = true;
            } else {
                int n2 = this.bMO().bKf()[0];
                this.mq = igs.pU(n2);
                this.mr = !igs.pU(n2);
            }
        } else {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        string2 = "'" + string2 + "'";
        string3 = "'" + string3 + "'";
        String string4 = "Update clan_info Set AcceptMembers=" + string + ",AllowedAlignments=" + string3 + ",AllowedRaces=" + string2 + " Where WorldID=" + hip.bbb + " And GameID=" + hip.bba + " And ClanGUID=" + this.bMN().eKK.getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string4);
        this.MessageDelegator.b(bck2);
    }

    private void b(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        int n2 = ekn2.aDP().getErrorCode();
        if (n2 == 0) {
            hn hn2 = (hn)this.MessageDelegator.a(13915, this.getGUID(), this.bMN().eKK);
            hn2.ms = this.esn;
            hn2.mp = this.mp;
            hn2.mq = this.mq;
            hn2.mr = this.mr;
            hn2.mo = this.bMN().eNN.EC();
            this.MessageDelegator.w(hn2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGES_SAVED, new String[0]));
            this.Dt();
            return;
        }
        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTION_FAILED, new String[0]));
        this.Dt();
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
        this.mp = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

