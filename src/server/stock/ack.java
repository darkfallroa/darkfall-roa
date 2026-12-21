// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class ack
extends afz {
    public static final int aeJ = 0;
    public static final int aeK = 1;
    public static final int aeL = 2;
    public static final int aeM = 3;
    public static final int aeN = 4;
    private int FO = -1;
    private String aeO = null;
    private String Title = null;
    private String bD = null;
    private int aeP = -1;
    private int M = -1;
    private czn[] aeQ = null;

    public ack(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.FO = this.bIe().VA();
        if (this.FO > 3 || this.FO < 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.M = this.bId().eNN.EC().getObjectSpaceGUID();
        switch (this.FO) {
            case 2: {
                this.sh();
                break;
            }
            case 0: {
                this.sj();
                break;
            }
            case 1: {
                this.si();
                break;
            }
            case 3: {
                this.sk();
            }
        }
    }

    public void sh() {
        this.aeP = this.bIe().getID();
        if (this.aeP == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.aeO = "Select NoteID,Title,Text,TimeStamp FROM  player_journal_notes Where GameID=" + bba + " And WorldID=" + bbb + " And NoteID=" + this.aeP + " AND CharacterID=" + this.M;
        this.i(2, "Darkfall_Read");
    }

    public void si() {
        this.aeP = this.bIe().getID();
        if (this.aeP == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.aeO = "Delete  From player_journal_notes Where NoteID=" + this.aeP + " AND   CharacterID=" + this.M + " AND   GameID=" + hip.bba + " AND   WorldID=" + hip.bbb;
        this.i(1, "Darkfall");
    }

    public void sj() {
        this.aeP = this.bIe().getID();
        if (this.aeP == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.Title = this.bIe().getTitle();
        this.bD = this.bIe().getText();
        if (this.Title == null || this.Title.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.Title.length() > 60) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.Dt();
            return;
        }
        if (this.bD != null && this.bD.length() > 300) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.Dt();
            return;
        }
        this.Title = "'" + this.Title + "'";
        this.bD = this.bD != null ? "'" + this.bD + "'" : "''";
        this.aeO = "Update player_journal_notes Set Text=" + this.bD + "," + " Title=" + this.Title + " Where NoteID=" + this.aeP + " AND CharacterID=" + this.M + " AND GameID=" + hip.bba + " AND WorldID=" + hip.bbb;
        this.i(0, "Darkfall");
    }

    public void sk() {
        this.Title = this.bIe().getTitle();
        this.bD = this.bIe().getText();
        if (this.Title == null || this.Title.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.Title.length() > 60) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.Dt();
            return;
        }
        if (this.bD != null && this.bD.length() > 300) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.Dt();
            return;
        }
        this.Title = "'" + this.Title + "'";
        this.bD = this.bD != null ? "'" + this.bD + "'" : "''";
        this.aeO = "Select count(CharacterID) From player_journal_notes Where GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + this.M;
        this.i(4, "Darkfall_Read");
    }

    private void sl() {
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        this.aeO = "Insert Into player_journal_notes(GameID,WorldID,CharacterID,TimeStamp,Title,Text) Values(" + bba + "," + bbb + "," + this.M + "," + string + "," + this.Title + "," + this.bD + ")";
        this.i(3, "Darkfall");
    }

    private void i(int n2, String string) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string);
        bck2.dx(this.aeO);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_UPDATED, new String[0]));
                this.Dt();
                return;
            }
            case 3: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_ADDED, new String[0]));
                this.Dt();
                return;
            }
            case 1: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_DELETED, new String[0]));
                this.Dt();
                return;
            }
            case 2: {
                if (hiuArray.length != 1) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.Dt();
                    return;
                }
                this.aeQ = hiuArray[0].bqM();
                if (this.aeQ.length != 4) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.Dt();
                    return;
                }
                this.d();
                this.Dt();
                return;
            }
            case 4: {
                int n3;
                if (hiuArray.length != 0 && (n3 = Integer.parseInt(hiuArray[0].bqM()[0].toString())) >= 40) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES, new String[0]));
                    this.Dt();
                    return;
                }
                this.sl();
                return;
            }
        }
        assert (false);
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
        Element element = this.Dv().b("Notes", false);
        Element element2 = this.Dv().b("Note", false);
        element2.appendChild(this.Dv().b(this.aeQ[1].toString(), "Title", false));
        element2.appendChild(this.Dv().b(this.aeQ[2].toString(), "Text", false));
        element2.appendChild(this.Dv().b(this.aeQ[0].toString(), "ID", false));
        element2.appendChild(this.Dv().b(this.aeQ[3].toString(), "TimeData", false));
        element.appendChild(element2);
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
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
        this.Title = null;
        this.bD = null;
        this.aeO = null;
        this.aeQ = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

