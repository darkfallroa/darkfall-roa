// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eej
extends ecb {
    private int oei = 0;
    private List abvw = ner.rzj();

    public eej(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canSeeKillOnSight()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        fal fal2 = (fal)this.MessageDelegator.aap(13863, this.getGUID(), this.klx().abny);
        fal2.aru(this.klx().abob.kle());
        fal2.afxe = this.lfq;
        fal2.afxf = 20;
        this.MessageDelegator.abd(fal2);
    }

    private void aaa(fam fam2) {
        int n = fam2.agn;
        if (n == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        if (n == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
            this.kjz();
            return;
        }
        SFGUID[] sFGUIDArray = fam2.agos;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = fam2.agos.length;
        this.lfv = fam2.agot;
        for (SFGUID sFGUID : sFGUIDArray) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
            ery2.acom = true;
            ery2.nhn = this.oei++;
            this.MessageDelegator.abc(ery2);
        }
    }

    private void aad(erz erz2) {
        this.abvw.add(erz2);
        --this.oei;
        if (this.oei <= 0) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Element element;
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        boolean bl = sFClanAccessLevelType.canPerformKillOnSightOperation();
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.KillOnSightHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.KillOnSightHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("PostData", false);
        element2.appendChild(this.kka().aac(String.valueOf(SFClanKOSOperationType.AddPlayer.ordinal()), "PostType", false));
        if (bl) {
            element2.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.GetAllPlayersInGame.ordinal()), "PostGetPlayer", false));
            element2.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.KillOnSightManagementAction.ordinal()), "PostAdd", false));
            element2.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.KillOnSightManagementAction.ordinal()), "PostSave", false));
        }
        node.appendChild(element2);
        Element element3 = this.kka().aal("Players", false);
        if (this.abvw != null) {
            for (Object object : this.abvw) {
                element = this.kka().aal("Player", false);
                String string = SFDarkfallConstants.aal(((erz)object).axu());
                String string2 = SFDarkfallConstants.aau(((erz)object).axw());
                String string3 = ((erz)object).awc();
                String string4 = ((erz)object).avw();
                String string5 = ((erz)object).avy();
                int n2 = ((SFMessageBase)object).aej().getObjectSpaceGUID();
                String string6 = SFClanAccessLevelType.getValueByOrdinal(((erz)object).ava()).getAccessLevelName();
                Element element4 = this.kka().aax(n2, false);
                element.appendChild(element4);
                element4 = this.kka().aac(string, "Race", false);
                element.appendChild(element4);
                element4 = this.kka().aac(string2, "Gender", false);
                element.appendChild(element4);
                element4 = this.kka().aac(string3, "Clan", false);
                element.appendChild(element4);
                element4 = this.kka().aac(string6, "RankName", false);
                element.appendChild(element4);
                if (((erz)object).auz() != null) {
                    element4 = this.kka().abj(((erz)object).auz(), false);
                    element.appendChild(element4);
                }
                element4 = this.kka().aac(string4 + " " + string5, "FullName", false);
                element.appendChild(element4);
                if (bl) {
                    Element element5 = this.kka().aal("RemoveNode", false);
                    Element element6 = this.kka().aal("Remove", false);
                    element6.appendChild(this.kka().aac("Remove", "RemoveName", false));
                    element6.appendChild(this.kka().aac(String.valueOf(SFClanKOSOperationType.RemovePlayer.ordinal()), "RemoveIndex", false));
                    element5.appendChild(element6);
                    element.appendChild(element5);
                }
                element3.appendChild(element);
            }
        }
        node.appendChild(element3);
        if (bl) {
            var8_8 = this.kka().aal("RemoveNode", false);
            object = this.kka().aal("Remove", false);
            object.appendChild(this.kka().aac("Remove", "RemoveName", false));
            object.appendChild(this.kka().aac(String.valueOf(SFClanKOSOperationType.RemovePlayer.ordinal()), "RemoveIndex", false));
            var8_8.appendChild((Node)object);
            node.appendChild((Node)var8_8);
        } else {
            var8_8 = this.kka().aal("GridHiddenColumns", false);
            object = this.kka().aac("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "RemoveName");
            var8_8.appendChild((Node)object);
            node.appendChild((Node)var8_8);
            element = this.kka().aal("GridHiddenButtons", false);
            node.appendChild(element);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n = gxy2.akci;
                switch (n) {
                    case 13863: {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                        this.kjz();
                        break;
                    }
                    case 12812: {
                        --this.oei;
                        if (this.oei > 0) break block0;
                        this.kls();
                        this.kjz();
                        break;
                    }
                    default: {
                        assert (false);
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                        this.kjz();
                        break;
                    }
                }
                break;
            }
            case 13864: {
                this.aaa((fam)sFMessageBase);
                break;
            }
            case 12813: {
                this.aad((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abvw = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

