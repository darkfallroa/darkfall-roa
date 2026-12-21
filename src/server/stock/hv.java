// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class hv
extends afz {
    private static final int mQ = 0;
    private static final int mR = 1;
    private static final int gU = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int mS = 5;
    private int[] mT;
    private String[] mU;
    private int[] mV = null;
    private Map mW = kvs.cgz();

    public hv(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int[] nArray = this.bIe().bxN();
        if (nArray == null || nArray.length != 1) {
            nArray = new int[]{2};
        }
        switch (nArray[0]) {
            case 1: {
                this.mT = this.bIe().bxO();
                this.mU = this.bIe().bxM();
                if (this.mT == null || this.mT.length == 0 || this.mU == null || this.mU.length == 0 || this.mU.length != this.mT.length) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
                jmn jmn2 = (jmn)this.MessageDelegator.a(12826, this.getGUID(), this.bId().eNN.EC());
                jmn2.jKL = new SFGUID[this.mT.length];
                jmn2.jKK = new String[this.mU.length];
                jmn2.ia = 1;
                for (int i2 = 0; i2 < this.mT.length; ++i2) {
                    SFGUID sFGUID;
                    jmn2.jKL[i2] = sFGUID = bvd.jH(this.mT[i2]);
                    jmn2.jKK[i2] = this.mU[i2];
                }
                jmn2.mP(true);
                this.MessageDelegator.w(jmn2);
                break;
            }
            default: {
                this.fy();
            }
        }
    }

    private void fy() {
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "player_ignore_list";
        String string2 = "login_characters";
        String string3 = "";
        String string4 = "";
        String string5 = " LIMIT " + this.tK + "," + 20;
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string3 = " Where  (LastName Like '%" + this.tM + "%' || FirstName Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO)) && this.tN != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string4 = " Order By LastName " + this.tN;
                    break;
                }
                case GENDER: {
                    string4 = " Order By Gender " + this.tN;
                    break;
                }
                case RACE: {
                    string4 = " Order By Race " + this.tN;
                    break;
                }
            }
        }
        String string6 = " inner join " + string2 + " on  " + string2 + ".characterID = PlayerIgnoredList.TargetCharacterID" + " And " + string2 + ".WorldID     = PlayerIgnoredList.WorldID" + " And " + string2 + ".GameID      = PlayerIgnoredList.GameID";
        String string7 = "Select TargetCharacterID,LastName,FirstName,Race,Gender,(SELECT Count(TargetCharacterID) FROM  (Select WorldID,GameID,TargetCharacterID From " + string + " Where " + string + ".CharacterID=" + n3 + " And   " + string + ".GameID=" + bba + " And   " + string + ".WorldID=" + bbb + ") As PlayerIgnoredList" + string6 + string3 + ") From" + "(Select WorldID,GameID,TargetCharacterID From " + string + " Where " + string + ".CharacterID=" + n3 + " And " + string + ".WorldID=" + bbb + " And " + string + ".GameID=" + bba + ") As PlayerIgnoredList" + string6 + string3 + string4 + string5;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string7);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void a(hiu[] hiuArray, lps[] lpsArray) {
        this.tP = hiuArray.length;
        if (this.tP == 0) {
            this.d();
            this.Dt();
            return;
        }
        kpj kpj2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            kpj2 = new kpj(this, null);
            for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            int n2;
                            kpj2.M = n2 = Integer.parseInt(cznArray[i3].toString());
                            break;
                        }
                        case 1: {
                            kpj2.LastName = cznArray[i3].toString();
                            break;
                        }
                        case 2: {
                            kpj2.FirstName = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            kpj2.bhi = igs.Cq(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 4: {
                            kpj2.bhj = igs.Cy(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) break;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.mW.put(kpj2.M, kpj2);
        }
        assert (!this.mW.isEmpty()) : "Corrupted or invalid data in db table";
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.IgnoredPlayersHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.IgnoredPlayersHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Players", false);
        Object object2 = this.mW.keySet().iterator();
        while (object2.hasNext()) {
            int n2 = (Integer)object2.next();
            element = this.Dv().b("Player", false);
            object = (kpj)this.mW.get(n2);
            String string = ((kpj)object).LastName + " " + ((kpj)object).FirstName;
            element.appendChild(this.Dv().d(n2, false));
            element.appendChild(this.Dv().b(string, "FullName", false));
            element.appendChild(this.Dv().b(((kpj)object).bhi, "Race", false));
            element.appendChild(this.Dv().b(((kpj)object).bhj, "Gender", false));
            Element element3 = this.Dv().b("RemoveNode", false);
            Element element4 = this.Dv().b("Remove", false);
            element4.appendChild(this.Dv().b("Remove", "RemoveName", false));
            element4.appendChild(this.Dv().b(String.valueOf(1), "RemoveIndex", false));
            element3.appendChild(element4);
            element.appendChild(element3);
            element2.appendChild(element);
        }
        node.appendChild(element2);
        object2 = this.Dv().b("PostData", false);
        object2.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()), "PostSave", false));
        object2.appendChild(this.Dv().b(String.valueOf(1), "PostType", false));
        node.appendChild((Node)object2);
        Element element5 = this.Dv().b("BannedActions", false);
        element = this.Dv().b("BannedAction", false);
        element.appendChild(this.Dv().b("RemoveIgnore", "BannedActionName", false));
        element.appendChild(this.Dv().b(String.valueOf(0), "BannedActionCheck", false));
        element.appendChild(this.Dv().b(String.valueOf(1), "BannedActionIndex", false));
        element5.appendChild(element);
        object = this.Dv().b("BannedAction", false);
        object.appendChild(this.Dv().b("Ignore", "BannedActionName", false));
        object.appendChild(this.Dv().b(String.valueOf(1), "BannedActionCheck", false));
        object.appendChild(this.Dv().b(String.valueOf(0), "BannedActionIndex", false));
        element5.appendChild((Node)object);
        node.appendChild(element5);
    }

    private void a(dja dja2) {
        StringBuffer stringBuffer = new StringBuffer();
        this.mV = dja2.mV;
        for (int i2 = 0; i2 < this.mV.length; ++i2) {
            if (this.mV[i2] != SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST.ordinal()) continue;
            if (stringBuffer.length() == 0) {
                stringBuffer.append(this.mT[i2]);
                continue;
            }
            stringBuffer.append("," + this.mT[i2]);
        }
        if (stringBuffer.length() > 0) {
            String string = "Delete From player_ignore_list Where GameID=" + bba + " And WorldID=" + bbb + " And   CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID() + " And   TargetCharacterID In (" + stringBuffer.toString() + ")";
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx(string);
            bck2.setContext(0);
            this.MessageDelegator.b(bck2);
            return;
        }
        this.fz();
        this.Dt();
    }

    private void fz() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (int i2 = 0; i2 < this.mV.length; ++i2) {
            int n2 = this.mV[i2];
            Element element2 = this.Dv().b("Result", false);
            element2.appendChild(this.Dv().d(this.mT[i2], false));
            element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.values()[n2], new String[0]), "Message", false));
            element.appendChild(element2);
        }
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        int n2 = hsy2.getErrorCode();
        if (n2 != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        int n3 = ekn2.getContext();
        switch (n3) {
            case 0: {
                assert (n2 == 0) : "Database Error trying to delete players from player_ignore_list table";
                this.fz();
                this.Dt();
                break;
            }
            case 1: {
                assert (n2 == 0) : "Database Error trying to get players from player_ignore_list table";
                this.a(hiuArray, lpsArray);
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
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 12827: {
                this.a((dja)sFMessageBase);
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
        this.mT = null;
        this.mV = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

