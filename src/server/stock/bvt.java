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
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class bvt
extends afz {
    private static final int dab = 0;
    private static final int dac = 1;
    private static final int dad = 2;
    private static final int n = 3;
    private List dae = kvs.cgy();

    public bvt(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "";
        String string2 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case TEXT: {
                    string = " And Text Like '%" + this.tM + "%'";
                    break;
                }
                case TITLE: {
                    string = " And Title Like '%" + this.tM + "%'";
                    break;
                }
                case TITLETEXT: {
                    string = " And (Text Like '%" + this.tM + "%' || Title Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO)) && this.tN != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case TEXT: {
                    string2 = " Order By Text " + this.tN;
                    break;
                }
                case TITLE: {
                    string2 = " Order By Title " + this.tN;
                    break;
                }
                case TIMEDATA: {
                    string2 = " Order By TimeStamp " + this.tN;
                    break;
                }
            }
        }
        String string3 = " LIMIT " + this.tK + "," + 20;
        String string4 = "Select NoteID,TimeStamp,Title,(Select Count(NoteID) From player_journal_notes Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n3 + string + ") As TotalRows " + " FROM " + "player_journal_notes" + " Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n3 + string + string2 + string3;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string4);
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
        eza eza2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            eza2 = new eza(this);
            block7: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        eza2.ID = cznArray[i3].toString();
                        continue block7;
                    }
                    case 1: {
                        eza2.fJl = cznArray[i3].toString();
                        continue block7;
                    }
                    case 2: {
                        eza2.Title = cznArray[i3].toString();
                        continue block7;
                    }
                    case 3: {
                        if (this.tQ != 0) continue block7;
                        this.tQ = Integer.parseInt(cznArray[i3].toString());
                        continue block7;
                    }
                    default: {
                        assert (false) : "Check mysql query";
                        continue block7;
                    }
                }
            }
            this.dae.add(eza2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.NotesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.NotesHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.NotesManagementAction.ordinal()), "PostSave", false));
        element.appendChild(this.Dv().b(String.valueOf(2), "PostOverview", false));
        element.appendChild(this.Dv().b(String.valueOf(3), "PostAdd", false));
        element.appendChild(this.Dv().b(String.valueOf(0), "PostEdit", false));
        element.appendChild(this.Dv().b(String.valueOf(1), "PostRemove", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Notes", false);
        for (int i2 = 0; i2 < this.dae.size(); ++i2) {
            Element element3 = this.Dv().b("Note", false);
            eza eza2 = (eza)this.dae.get(i2);
            element3.appendChild(this.Dv().b(eza2.Title, "Title", false));
            element3.appendChild(this.Dv().b(eza2.ID, "ID", false));
            element3.appendChild(this.Dv().b(eza2.fJl, "TimeData", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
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
        this.dae = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

