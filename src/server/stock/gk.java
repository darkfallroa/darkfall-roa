// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class gk
extends mh {
    private static final int kQ = 1;
    private static final int kR = 2;
    private String K = null;
    private int M = -1;
    private int kS = 0;
    private int Race = 0;

    public gk(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        this.M = this.bMN().eNN.EC().getObjectSpaceGUID();
        if (this.bMN().eKK != null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        lgk lgk2 = (lgk)this.MessageDelegator.a(13897, this.getGUID(), this.L);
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
        String string = "SELECT CharacterID FROM clan_application_list WHERE CharacterID=" + this.M + " AND ClanGUID=" + this.L.getGUID() + " AND WorldID=" + hip.bbb + " AND GameID=" + hip.bba;
        this.a(string, 1);
    }

    private void a(hiu[] hiuArray) {
        if (hiuArray.length == 0) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bMN().eNN.EC());
            gmi2.mP(true);
            this.MessageDelegator.w(gmi2);
            return;
        }
        this.d();
        this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN, new String[0]), "TriggerDeny");
        this.Dt();
    }

    private void b(aem aem2) {
        this.Race = aem2.uw();
        this.kS = aem2.getAlignment();
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments,ClanName FROM clan_info WHERE ClanGUID=" + this.L.getGUID() + " AND   WorldID=" + hip.bbb + " AND   GameID=" + hip.bba;
        this.a(string, 2);
    }

    private void b(hiu[] hiuArray) {
        if (hiuArray == null || hiuArray.length == 0) {
            dkh.c(5, "SFPlayerClanRecruitmentHarvester", "acceptMembersAndRestrictions(): No rows for player " + this.bMN().eNN.EC());
            dkh.c(5, "SFPlayerClanRecruitmentHarvester", "acceptMembersAndRestrictions(): Inconsistent data for clan " + this.L.getGUID());
            this.Dv().a(this.Dw(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 4) {
            this.Dv().a(this.Dw(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        int n2 = cznArray[0] != null ? Integer.parseInt(cznArray[0].toString()) : 2;
        boolean bl2 = cznArray[1] != null ? cznArray[1].toString().contains(String.valueOf(this.Race)) : false;
        boolean bl3 = false;
        if (cznArray[2] != null) {
            String[] stringArray = cznArray[2].toString().split(":");
            bl3 = stringArray.length > 1 ? true : (this.kS > 0 ? stringArray[0].equals(String.valueOf(igs.nC("Good"))) : stringArray[0].equals(String.valueOf(igs.nC("Evil"))));
        }
        this.K = cznArray[3] != null ? cznArray[3].toString() : null;
        switch (n2) {
            case 1: {
                if (!bl2) {
                    this.d();
                    this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE, this.K), "TriggerDeny");
                    this.Dt();
                    return;
                }
                if (!bl3) {
                    this.d();
                    this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT, this.K), "TriggerDeny");
                    this.Dt();
                    return;
                }
                this.d();
                this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_ACCEPT_APPLICATIONS, this.K), "TriggerAdd");
                this.eP();
                this.Dt();
                break;
            }
            case 2: {
                this.d();
                this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS, this.K), "TriggerDeny");
                this.Dt();
                break;
            }
            default: {
                this.d();
                this.b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]), "TriggerDeny");
                this.Dt();
            }
        }
    }

    private void b(String string, String string2) {
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Recruitment", false);
        element.appendChild(this.Dv().b(string, "Text", false));
        Element element2 = this.Dv().b(string2, "PluginCase", false);
        node.appendChild(element);
        node.appendChild(element2);
    }

    private void eP() {
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        node.appendChild(element);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ApplyToClanAction.ordinal()), "PostRecruit", false));
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RecruitmentHarvester.getName());
        assert (document != null);
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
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
            case 1: {
                this.a(hiuArray);
                break;
            }
            case 2: {
                this.b(hiuArray);
            }
        }
    }

    private void a(String string, int n2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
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
            case 12812: {
                this.b((aem)sFMessageBase);
                break;
            }
            case 13898: {
                this.a((gkz)sFMessageBase);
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
        this.L = null;
        this.K = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

