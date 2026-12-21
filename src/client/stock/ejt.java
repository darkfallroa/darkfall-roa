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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class ejt
extends ehj {
    private static final int aclx = 0;
    private static final int acly = 1;
    private static final int aclz = 2;
    private static final int acma = 3;
    private List acmb = ner.rzj();

    public ejt(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        Object object = "";
        Object object2 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case TEXT: {
                    object = " And Text Like '%" + this.aayr + "%'";
                    break;
                }
                case TITLE: {
                    object = " And Title Like '%" + this.aayr + "%'";
                    break;
                }
                case TITLETEXT: {
                    object = " And (Text Like '%" + this.aayr + "%' || Title Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft)) && this.lfs != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case TEXT: {
                    object2 = " Order By Text " + this.lfs;
                    break;
                }
                case TITLE: {
                    object2 = " Order By Title " + this.lfs;
                    break;
                }
                case TIMEDATA: {
                    object2 = " Order By TimeStamp " + this.lfs;
                    break;
                }
            }
        }
        String string = " LIMIT " + this.lfq + ",20";
        String string2 = "Select NoteID,TimeStamp,Title,(Select Count(NoteID) From player_journal_notes Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n2 + (String)object + ") As TotalRows  FROM player_journal_notes Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n2 + (String)object + (String)object2 + string;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        ejv ejv2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ejv2 = new ejv(this);
            block7: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        ejv2.acme = nojArray[j].toString();
                        continue block7;
                    }
                    case 1: {
                        ejv2.acmf = nojArray[j].toString();
                        continue block7;
                    }
                    case 2: {
                        ejv2.Title = nojArray[j].toString();
                        continue block7;
                    }
                    case 3: {
                        if (this.lfv != 0) continue block7;
                        this.lfv = Integer.parseInt(nojArray[j].toString());
                        continue block7;
                    }
                    default: {
                        assert (false) : "Check mysql query";
                        continue block7;
                    }
                }
            }
            this.acmb.add(ejv2);
        }
        this.kls();
        this.kjz();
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
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.NotesManagementAction.ordinal()), "PostSave", false));
        element.appendChild(this.kka().aac(String.valueOf(2), "PostOverview", false));
        element.appendChild(this.kka().aac(String.valueOf(3), "PostAdd", false));
        element.appendChild(this.kka().aac(String.valueOf(0), "PostEdit", false));
        element.appendChild(this.kka().aac(String.valueOf(1), "PostRemove", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Notes", false);
        for (int i = 0; i < this.acmb.size(); ++i) {
            Element element3 = this.kka().aal("Note", false);
            ejv ejv2 = (ejv)this.acmb.get(i);
            element3.appendChild(this.kka().aac(ejv2.Title, "Title", false));
            element3.appendChild(this.kka().aac(ejv2.acme, "ID", false));
            element3.appendChild(this.kka().aac(ejv2.acmf, "TimeData", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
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
        this.acmb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

