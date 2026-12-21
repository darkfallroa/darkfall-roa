// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class amm
extends mh {
    private int aIR = 0;
    private List aIS = kvs.cgy();

    public amm(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeeKillOnSight()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        fgz fgz2 = (fgz)this.MessageDelegator.a(13863, this.getGUID(), this.bMN().eKK);
        fgz2.as(this.bMN().eNN.EC());
        fgz2.SU = this.tK;
        fgz2.SV = 20;
        this.MessageDelegator.w(fgz2);
    }

    private void a(bx bx2) {
        int n2 = bx2.cW;
        if (n2 == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if (n2 == SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
            this.Dt();
            return;
        }
        SFGUID[] sFGUIDArray = bx2.cX;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = bx2.cX.length;
        this.tQ = bx2.cY;
        for (SFGUID sFGUID : sFGUIDArray) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
            gmi2.jse = true;
            gmi2.bu = this.aIR++;
            this.MessageDelegator.d(gmi2);
        }
    }

    private void c(aem aem2) {
        this.aIS.add(aem2);
        --this.aIR;
        if (this.aIR <= 0) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Object object22;
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        boolean bl2 = sFClanAccessLevelType.canPerformKillOnSightOperation();
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.KillOnSightHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.KillOnSightHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFClanKOSOperationType.AddPlayer.ordinal()), "PostType", false));
        if (bl2) {
            element2.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.GetAllPlayersInGame.ordinal()), "PostGetPlayer", false));
            element2.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.KillOnSightManagementAction.ordinal()), "PostAdd", false));
            element2.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.KillOnSightManagementAction.ordinal()), "PostSave", false));
        }
        node.appendChild(element2);
        Element element3 = this.Dv().b("Players", false);
        if (this.aIS != null) {
            for (Object object22 : this.aIS) {
                element = this.Dv().b("Player", false);
                String string = igs.Cq(((aem)object22).uw());
                String string2 = igs.Cy(((aem)object22).uy());
                String string3 = ((aem)object22).oP();
                String string4 = ((aem)object22).us();
                String string5 = ((aem)object22).ut();
                int n3 = ((SFMessageBase)object22).cC().getObjectSpaceGUID();
                String string6 = SFClanAccessLevelType.getValueByOrdinal(((aem)object22).uB()).getAccessLevelName();
                Element element4 = this.Dv().d(n3, false);
                element.appendChild(element4);
                element4 = this.Dv().b(string, "Race", false);
                element.appendChild(element4);
                element4 = this.Dv().b(string2, "Gender", false);
                element.appendChild(element4);
                element4 = this.Dv().b(string3, "Clan", false);
                element.appendChild(element4);
                element4 = this.Dv().b(string6, "RankName", false);
                element.appendChild(element4);
                if (((aem)object22).nu() != null) {
                    element4 = this.Dv().b(((aem)object22).nu(), false);
                    element.appendChild(element4);
                }
                element4 = this.Dv().b(string4 + " " + string5, "FullName", false);
                element.appendChild(element4);
                if (bl2) {
                    Element element5 = this.Dv().b("RemoveNode", false);
                    Element element6 = this.Dv().b("Remove", false);
                    element6.appendChild(this.Dv().b("Remove", "RemoveName", false));
                    element6.appendChild(this.Dv().b(String.valueOf(SFClanKOSOperationType.RemovePlayer.ordinal()), "RemoveIndex", false));
                    element5.appendChild(element6);
                    element.appendChild(element5);
                }
                element3.appendChild(element);
            }
        }
        node.appendChild(element3);
        if (bl2) {
            object = this.Dv().b("RemoveNode", false);
            object22 = this.Dv().b("Remove", false);
            object22.appendChild(this.Dv().b("Remove", "RemoveName", false));
            object22.appendChild(this.Dv().b(String.valueOf(SFClanKOSOperationType.RemovePlayer.ordinal()), "RemoveIndex", false));
            object.appendChild((Node)object22);
            node.appendChild((Node)object);
        } else {
            object = this.Dv().b("GridHiddenColumns", false);
            object22 = this.Dv().b("", "GridHiddenColumn", false);
            object22.setAttribute("Index".toLowerCase(), "RemoveName");
            object.appendChild((Node)object22);
            node.appendChild((Node)object);
            element = this.Dv().b("GridHiddenButtons", false);
            node.appendChild(element);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.lqO;
                switch (n2) {
                    case 13863: {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                        this.Dt();
                        break;
                    }
                    case 12811: {
                        --this.aIR;
                        if (this.aIR > 0) break block0;
                        this.d();
                        this.Dt();
                        break;
                    }
                    default: {
                        assert (false);
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                        this.Dt();
                        break;
                    }
                }
                break;
            }
            case 13864: {
                this.a((bx)sFMessageBase);
                break;
            }
            case 12812: {
                this.c((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.aIS = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

