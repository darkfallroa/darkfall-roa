// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class ef
extends afz {
    private static final int gU = 0;
    private static final int gV = 1;
    private static final int gW = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int n = 5;
    private List gZ = kvs.cgy();

    public ef(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        if (this.tM == null || this.tM.length() < 3) {
            this.d();
            this.Dt();
            return;
        }
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "login_characters";
        String string2 = "";
        String string3 = "";
        String string4 = " LIMIT " + this.tK + "," + 20;
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string2 = " And  FirstName='" + this.tM + "'";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO)) && this.tN != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string3 = " Order By LastName " + this.tN;
                    break;
                }
                case GENDER: {
                    string3 = " Order By Gender " + this.tN;
                    break;
                }
                case RACE: {
                    string3 = " Order By Race " + this.tN;
                    break;
                }
            }
        }
        String string5 = "SELECT CharacterID,FirstName,LastName,Race,Gender,(SELECT COUNT(*) FROM " + string + " WHERE WorldID=" + bbb + " AND GameID=" + bba + " AND CharacterID Not In (" + n3 + ")" + " AND Enabled=" + 1 + string2 + ")" + " AS ROWS FROM " + string + " WHERE WorldID=" + bbb + " AND GameID=" + bba + " AND CharacterID Not In (" + n3 + ")" + " AND Enabled=" + 1 + string2 + string3 + string4;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        gmg gmg2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            gmg2 = new gmg(this);
            block12: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            gmg2.kT = bvd.jH(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 2: {
                            String string;
                            gmg2.LastName = string = cznArray[i3].toString();
                            break;
                        }
                        case 1: {
                            String string;
                            gmg2.FirstName = string = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            String string;
                            int n2 = Integer.valueOf(cznArray[i3].toString());
                            gmg2.bhi = string = igs.Cq(n2);
                            break;
                        }
                        case 4: {
                            String string;
                            int n3 = Integer.valueOf(cznArray[i3].toString());
                            gmg2.bhj = string = igs.Cy(n3);
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block12;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + cznArray[i3].toString();
                            continue block12;
                        }
                    }
                    continue;
                }
                catch (NullPointerException nullPointerException) {
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.gZ.add(gmg2);
        }
        assert (this.gZ.size() == this.tP) : "Corrupted data in db table";
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.GetAllPlayersInGame.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.GetAllPlayersInGame.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.gZ.size(); ++i2) {
            gmg gmg2 = (gmg)this.gZ.get(i2);
            String string = gmg2.LastName;
            String string2 = gmg2.FirstName;
            String string3 = gmg2.bhi;
            String string4 = gmg2.bhj;
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(gmg2.kT.getObjectSpaceGUID(), false));
            element2.appendChild(this.Dv().b(string2 + " " + string, "FullName", false));
            element2.appendChild(this.Dv().b(string3, "Race", false));
            element2.appendChild(this.Dv().b(string4, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("PostData", false);
        element3.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostSave", false));
        element3.appendChild(this.Dv().b(String.valueOf(SFFriendActions.SEND_A_REQUEST.ordinal()), "PostOperation", false));
        node.appendChild(element3);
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

    @Override
    protected void e() {
        this.gZ = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

