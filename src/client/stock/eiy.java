// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class eiy
extends ehj {
    private static final int acjl = 0;
    private static final int acjm = 1;
    private static final int acjn = 2;
    private static final int acjo = 3;
    private static final int acjp = 4;
    private static final int acjq = 5;
    private List lfn = ner.rzj();

    public eiy(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        if (this.aayr == null || this.aayr.length() < 3) {
            this.kls();
            this.kjz();
            return;
        }
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "login_characters";
        Object object = "";
        Object object2 = "";
        String string2 = " LIMIT " + this.lfq + ",20";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object = " And  FirstName='" + this.aayr + "'";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft)) && this.lfs != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object2 = " Order By LastName " + this.lfs;
                    break;
                }
                case GENDER: {
                    object2 = " Order By Gender " + this.lfs;
                    break;
                }
                case RACE: {
                    object2 = " Order By Race " + this.lfs;
                    break;
                }
            }
        }
        String string3 = "SELECT CharacterID,FirstName,LastName,Race,Gender,(SELECT COUNT(*) FROM " + string + " WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID Not In (" + n2 + ") AND Enabled=1" + (String)object + ") AS `ROWS` FROM " + string + " WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID Not In (" + n2 + ") AND Enabled=1" + (String)object + (String)object2 + string2;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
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
        eja eja2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eja2 = new eja(this);
            block12: for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            eja2.dbz = net.dwn(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 2: {
                            String string;
                            eja2.LastName = string = nojArray[j].toString();
                            break;
                        }
                        case 1: {
                            String string;
                            eja2.FirstName = string = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            String string;
                            int n = Integer.valueOf(nojArray[j].toString());
                            eja2.jhw = string = SFDarkfallConstants.aal(n);
                            break;
                        }
                        case 4: {
                            String string;
                            int n = Integer.valueOf(nojArray[j].toString());
                            eja2.jgz = string = SFDarkfallConstants.aau(n);
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block12;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + nojArray[j].toString();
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
            this.lfn.add(eja2);
        }
        assert (this.lfn.size() == this.lfu) : "Corrupted data in db table";
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.GetAllPlayersInGame.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.GetAllPlayersInGame.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (int i = 0; i < this.lfn.size(); ++i) {
            eja eja2 = (eja)this.lfn.get(i);
            String string = eja2.LastName;
            String string2 = eja2.FirstName;
            String string3 = eja2.jhw;
            String string4 = eja2.jgz;
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(eja2.dbz.getObjectSpaceGUID(), false));
            element2.appendChild(this.kka().aac(string2 + " " + string, "FullName", false));
            element2.appendChild(this.kka().aac(string3, "Race", false));
            element2.appendChild(this.kka().aac(string4, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("PostData", false);
        element3.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostSave", false));
        element3.appendChild(this.kka().aac(String.valueOf(SFFriendActions.SEND_A_REQUEST.ordinal()), "PostOperation", false));
        node.appendChild(element3);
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
        this.lfn = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

