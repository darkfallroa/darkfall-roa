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
import spenefett.util.SFDarkfallConfig;

public class ejw
extends ehj {
    public static final int acmg = 0;
    public static final int acmh = 1;
    public static final int acmi = 2;
    public static final int acmj = 3;
    public static final int acmk = 4;
    private int rjq = -1;
    private String fws = null;
    private String Title = null;
    private String gnq = null;
    private int acml = -1;
    private int dfe = -1;
    private noj[] acmm = null;

    public ejw(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.rjq = this.knv().kkn();
        if (this.rjq > 3 || this.rjq < 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.dfe = this.knu().abob.kle().getObjectSpaceGUID();
        switch (this.rjq) {
            case 2: {
                this.kom();
                break;
            }
            case 0: {
                this.koo();
                break;
            }
            case 1: {
                this.kon();
                break;
            }
            case 3: {
                this.kop();
            }
        }
    }

    public void kom() {
        this.acml = this.knv().eld();
        if (this.acml == -1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.fws = "Select NoteID,Title,Text,TimeStamp FROM  player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And NoteID=" + this.acml + " AND CharacterID=" + this.dfe;
        this.aas(2, "Darkfall_Read");
    }

    public void kon() {
        this.acml = this.knv().eld();
        if (this.acml == -1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.fws = "Delete  From player_journal_notes Where NoteID=" + this.acml + " AND   CharacterID=" + this.dfe + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   WorldID=" + SFDarkfallConfig.abkx;
        this.aas(1, "Darkfall");
    }

    public void koo() {
        this.acml = this.knv().eld();
        if (this.acml == -1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.Title = this.knv().getTitle();
        this.gnq = this.knv().getText();
        if (this.Title == null || this.Title.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.Title.length() > 60) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.kjz();
            return;
        }
        if (this.gnq != null && this.gnq.length() > 300) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.kjz();
            return;
        }
        this.Title = "'" + this.Title + "'";
        this.gnq = this.gnq != null ? "'" + this.gnq + "'" : "''";
        this.fws = "Update player_journal_notes Set Text=" + this.gnq + ", Title=" + this.Title + " Where NoteID=" + this.acml + " AND CharacterID=" + this.dfe + " AND GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx;
        this.aas(0, "Darkfall");
    }

    public void kop() {
        this.Title = this.knv().getTitle();
        this.gnq = this.knv().getText();
        if (this.Title == null || this.Title.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.Title.length() > 60) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.kjz();
            return;
        }
        if (this.gnq != null && this.gnq.length() > 300) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED, new String[0]));
            this.kjz();
            return;
        }
        this.Title = "'" + this.Title + "'";
        this.gnq = this.gnq != null ? "'" + this.gnq + "'" : "''";
        this.fws = "Select count(CharacterID) From player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + this.dfe;
        this.aas(4, "Darkfall_Read");
    }

    private void koq() {
        String string = "'" + String.valueOf(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis())) + "'";
        this.fws = "Insert Into player_journal_notes(GameID,WorldID,CharacterID,TimeStamp,Title,Text) Values(" + abkw + "," + abkx + "," + this.dfe + "," + string + "," + this.Title + "," + this.gnq + ")";
        this.aas(3, "Darkfall");
    }

    private void aas(int n, String string) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string);
        mam2.blh(this.fws);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_UPDATED, new String[0]));
                this.kjz();
                return;
            }
            case 3: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_ADDED, new String[0]));
                this.kjz();
                return;
            }
            case 1: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOTE_DELETED, new String[0]));
                this.kjz();
                return;
            }
            case 2: {
                if (nopArray.length != 1) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.kjz();
                    return;
                }
                this.acmm = nopArray[0].sqn();
                if (this.acmm.length != 4) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.kjz();
                    return;
                }
                this.kls();
                this.kjz();
                return;
            }
            case 4: {
                int n2;
                if (nopArray.length != 0 && (n2 = Integer.parseInt(nopArray[0].sqn()[0].toString())) >= 40) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES, new String[0]));
                    this.kjz();
                    return;
                }
                this.koq();
                return;
            }
        }
        assert (false);
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.NotesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.NotesHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("Notes", false);
        Element element2 = this.kka().aal("Note", false);
        element2.appendChild(this.kka().aac(this.acmm[1].toString(), "Title", false));
        element2.appendChild(this.kka().aac(this.acmm[2].toString(), "Text", false));
        element2.appendChild(this.kka().aac(this.acmm[0].toString(), "ID", false));
        element2.appendChild(this.kka().aac(this.acmm[3].toString(), "TimeData", false));
        element.appendChild(element2);
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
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
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.Title = null;
        this.gnq = null;
        this.fws = null;
        this.acmm = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

