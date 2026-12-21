// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class ejj
extends ehj {
    private static final int ackq = 0;
    private static final int ackr = 1;
    private static final int acks = 0;
    private static final int ackt = 1;
    private static final int acku = 2;
    private static final int ackv = 3;
    private static final int ackw = 4;
    private static final int ackx = 5;
    private int[] abuu;
    private String[] acky;
    private int[] ackz = null;
    private Map acla = ner.rzk();

    public ejj(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int[] nArray = this.knv().kkp();
        if (nArray == null || nArray.length != 1) {
            nArray = new int[]{2};
        }
        switch (nArray[0]) {
            case 1: {
                this.abuu = this.knv().kkq();
                this.acky = this.knv().kko();
                if (this.abuu == null || this.abuu.length == 0 || this.acky == null || this.acky.length == 0 || this.acky.length != this.abuu.length) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
                esn esn2 = (esn)this.MessageDelegator.aap(12827, this.getGUID(), this.knu().abob.kle());
                esn2.afyn = new SFGUID[this.abuu.length];
                esn2.afym = new String[this.acky.length];
                esn2.aft = 1;
                for (int i = 0; i < this.abuu.length; ++i) {
                    SFGUID sFGUID;
                    esn2.afyn[i] = sFGUID = net.dwn(this.abuu[i]);
                    esn2.afym[i] = this.acky[i];
                }
                esn2.avf(true);
                this.MessageDelegator.abd(esn2);
                break;
            }
            default: {
                this.kol();
            }
        }
    }

    private void kol() {
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_ignore_list";
        String string2 = "login_characters";
        Object object = "";
        Object object2 = "";
        String string3 = " LIMIT " + this.lfq + ",20";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object = " Where  (LastName Like '%" + this.aayr + "%' || FirstName Like '%" + this.aayr + "%')";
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
        String string4 = " inner join " + string2 + " on  " + string2 + ".characterID = PlayerIgnoredList.TargetCharacterID And " + string2 + ".WorldID     = PlayerIgnoredList.WorldID And " + string2 + ".GameID      = PlayerIgnoredList.GameID";
        String string5 = "Select TargetCharacterID,LastName,FirstName,Race,Gender,(SELECT Count(TargetCharacterID) FROM  (Select WorldID,GameID,TargetCharacterID From " + string + " Where " + string + ".CharacterID=" + n2 + " And   " + string + ".GameID=" + abkw + " And   " + string + ".WorldID=" + abkx + ") As PlayerIgnoredList" + string4 + (String)object + ") From(Select WorldID,GameID,TargetCharacterID From " + string + " Where " + string + ".CharacterID=" + n2 + " And " + string + ".WorldID=" + abkx + " And " + string + ".GameID=" + abkw + ") As PlayerIgnoredList" + string4 + (String)object + (String)object2 + string3;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aac(nop[] nopArray, noh[] nohArray) {
        this.lfu = nopArray.length;
        if (this.lfu == 0) {
            this.kls();
            this.kjz();
            return;
        }
        ejl ejl2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ejl2 = new ejl(this);
            for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            int n;
                            ejl2.dfe = n = Integer.parseInt(nojArray[j].toString());
                            break;
                        }
                        case 1: {
                            ejl2.LastName = nojArray[j].toString();
                            break;
                        }
                        case 2: {
                            ejl2.FirstName = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            ejl2.jhw = SFDarkfallConstants.aal(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 4: {
                            ejl2.jgz = SFDarkfallConstants.aau(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) break;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.acla.put(ejl2.dfe, ejl2);
        }
        assert (!this.acla.isEmpty()) : "Corrupted or invalid data in db table";
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Element element;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.IgnoredPlayersHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.IgnoredPlayersHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Players", false);
        Object object2 = this.acla.keySet().iterator();
        while (object2.hasNext()) {
            int n = (Integer)object2.next();
            element = this.kka().aal("Player", false);
            object = (ejl)this.acla.get(n);
            String string = ((ejl)object).LastName + " " + ((ejl)object).FirstName;
            element.appendChild(this.kka().aax(n, false));
            element.appendChild(this.kka().aac(string, "FullName", false));
            element.appendChild(this.kka().aac(((ejl)object).jhw, "Race", false));
            element.appendChild(this.kka().aac(((ejl)object).jgz, "Gender", false));
            Element element3 = this.kka().aal("RemoveNode", false);
            Element element4 = this.kka().aal("Remove", false);
            element4.appendChild(this.kka().aac("Remove", "RemoveName", false));
            element4.appendChild(this.kka().aac(String.valueOf(1), "RemoveIndex", false));
            element3.appendChild(element4);
            element.appendChild(element3);
            element2.appendChild(element);
        }
        node.appendChild(element2);
        object2 = this.kka().aal("PostData", false);
        object2.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()), "PostSave", false));
        object2.appendChild(this.kka().aac(String.valueOf(1), "PostType", false));
        node.appendChild((Node)object2);
        Element element5 = this.kka().aal("BannedActions", false);
        element = this.kka().aal("BannedAction", false);
        element.appendChild(this.kka().aac("RemoveIgnore", "BannedActionName", false));
        element.appendChild(this.kka().aac(String.valueOf(0), "BannedActionCheck", false));
        element.appendChild(this.kka().aac(String.valueOf(1), "BannedActionIndex", false));
        element5.appendChild(element);
        object = this.kka().aal("BannedAction", false);
        object.appendChild(this.kka().aac("Ignore", "BannedActionName", false));
        object.appendChild(this.kka().aac(String.valueOf(1), "BannedActionCheck", false));
        object.appendChild(this.kka().aac(String.valueOf(0), "BannedActionIndex", false));
        element5.appendChild((Node)object);
        node.appendChild(element5);
    }

    private void aab(eso eso2) {
        StringBuffer stringBuffer = new StringBuffer();
        this.ackz = eso2.ackz;
        for (int i = 0; i < this.ackz.length; ++i) {
            if (this.ackz[i] != SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST.ordinal()) continue;
            if (stringBuffer.length() == 0) {
                stringBuffer.append(this.abuu[i]);
                continue;
            }
            stringBuffer.append("," + this.abuu[i]);
        }
        if (stringBuffer.length() > 0) {
            String string = "Delete From player_ignore_list Where GameID=" + abkw + " And WorldID=" + abkx + " And   CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID() + " And   TargetCharacterID In (" + stringBuffer.toString() + ")";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            mam2.dmf(0);
            this.MessageDelegator.aab(mam2);
            return;
        }
        this.kmz();
        this.kjz();
    }

    private void kmz() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (int i = 0; i < this.ackz.length; ++i) {
            int n = this.ackz[i];
            Element element2 = this.kka().aal("Result", false);
            element2.appendChild(this.kka().aax(this.abuu[i], false));
            element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.values()[n], new String[0]), "Message", false));
            element.appendChild(element2);
        }
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        int n = noo2.lrj();
        if (n != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n2 = man2.qqw();
        switch (n2) {
            case 0: {
                assert (n == 0) : "Database Error trying to delete players from player_ignore_list table";
                this.kmz();
                this.kjz();
                break;
            }
            case 1: {
                assert (n == 0) : "Database Error trying to get players from player_ignore_list table";
                this.aac(nopArray, nohArray);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 12828: {
                this.aab((eso)sFMessageBase);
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
        this.abuu = null;
        this.ackz = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

