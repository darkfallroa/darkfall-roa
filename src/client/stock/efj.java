// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;

public class efj
extends ecb {
    private static final int abyl = 1;
    private static final int abym = 2;
    private String fjk = null;
    private int dfe = -1;
    private int dak = 0;
    private int Race = 0;

    public efj(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        this.dfe = this.klx().abob.kle().getObjectSpaceGUID();
        if (this.klx().abny != null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        ezy ezy2 = (ezy)this.MessageDelegator.aap(13897, this.getGUID(), this.esz);
        ezy2.abpj = this.klx().abob.kle();
        this.MessageDelegator.abd(ezy2);
    }

    private void aab(ezz ezz2) {
        boolean bl = ezz2.agnm;
        if (bl) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_BANNED, new String[0]));
            this.kjz();
            return;
        }
        boolean bl2 = ezz2.agnl;
        if (bl2) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_KOS_LIST, new String[0]));
            this.kjz();
            return;
        }
        String string = "SELECT CharacterID FROM clan_application_list WHERE CharacterID=" + this.dfe + " AND ClanGUID=" + this.esz.getGUID() + " AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        this.aab(string, 1);
    }

    private void aad(nop[] nopArray) {
        if (nopArray.length == 0) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.klx().abob.kle());
            ery2.avf(true);
            this.MessageDelegator.abd(ery2);
            return;
        }
        this.kls();
        this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN, new String[0]), "TriggerDeny");
        this.kjz();
    }

    private void aah(erz erz2) {
        this.Race = erz2.axu();
        this.dak = erz2.aqf();
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments,ClanName FROM clan_info WHERE ClanGUID=" + this.esz.getGUID() + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw;
        this.aab(string, 2);
    }

    private void aae(nop[] nopArray) {
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(5, "SFPlayerClanRecruitmentHarvester", "acceptMembersAndRestrictions(): No rows for player " + String.valueOf(this.klx().abob.kle()));
            nhv.aav(5, "SFPlayerClanRecruitmentHarvester", "acceptMembersAndRestrictions(): Inconsistent data for clan " + this.esz.getGUID());
            this.kka().aab(this.kkb(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 4) {
            this.kka().aab(this.kkb(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n = nojArray[0] != null ? Integer.parseInt(nojArray[0].toString()) : 2;
        boolean bl = nojArray[1] != null ? nojArray[1].toString().contains(String.valueOf(this.Race)) : false;
        boolean bl2 = false;
        if (nojArray[2] != null) {
            String[] stringArray = nojArray[2].toString().split(":");
            bl2 = stringArray.length > 1 ? true : (this.dak > 0 ? stringArray[0].equals(String.valueOf(SFDarkfallConstants.aat("Good"))) : stringArray[0].equals(String.valueOf(SFDarkfallConstants.aat("Evil"))));
        }
        this.fjk = nojArray[3] != null ? nojArray[3].toString() : null;
        switch (n) {
            case 1: {
                if (!bl) {
                    this.kls();
                    this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE, this.fjk), "TriggerDeny");
                    this.kjz();
                    return;
                }
                if (!bl2) {
                    this.kls();
                    this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT, this.fjk), "TriggerDeny");
                    this.kjz();
                    return;
                }
                this.kls();
                this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_ACCEPT_APPLICATIONS, this.fjk), "TriggerAdd");
                this.knm();
                this.kjz();
                break;
            }
            case 2: {
                this.kls();
                this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS, this.fjk), "TriggerDeny");
                this.kjz();
                break;
            }
            default: {
                this.kls();
                this.abf(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]), "TriggerDeny");
                this.kjz();
            }
        }
    }

    private void abf(String string, String string2) {
        Node node = this.kka().klo();
        Element element = this.kka().aal("Recruitment", false);
        element.appendChild(this.kka().aac(string, "Text", false));
        Element element2 = this.kka().aac(string2, "PluginCase", false);
        node.appendChild(element);
        node.appendChild(element2);
    }

    private void knm() {
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        node.appendChild(element);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ApplyToClanAction.ordinal()), "PostRecruit", false));
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RecruitmentHarvester.getName());
        assert (document != null);
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0 || nopArray == null || nohArray == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n = man2.qqw();
        switch (n) {
            case 1: {
                this.aad(nopArray);
                break;
            }
            case 2: {
                this.aae(nopArray);
            }
        }
    }

    private void aab(String string, int n) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 12813: {
                this.aah((erz)sFMessageBase);
                break;
            }
            case 13898: {
                this.aab((ezz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.esz = null;
        this.fjk = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

