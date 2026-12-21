// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class aab
extends afz {
    private static final int abG = 0;
    private static final int abH = 1;
    private static final int abI = 0;
    private static final int abJ = 1;
    private static final int abK = 2;
    private static final int mS = 3;
    private int abL = -1;
    private int abM = -1;
    private List abN = kvs.cgy();

    public aab(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        String string = "Select cast(sum(Kills) As Unsigned) as Kills,cast(sum(Deaths) As Unsigned) as Deaths From player_pve_overview Where GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID();
        this.b(string, 0, "Darkfall_Read");
    }

    private void b(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void c(hiu[] hiuArray) {
        String string;
        int n2;
        if (hiuArray != null && hiuArray.length == 1 && hiuArray[0] != null && hiuArray[0].bqM().length == 2) {
            try {
                this.abM = Integer.parseInt(hiuArray[0].bqM()[0].toString());
                this.abL = Integer.parseInt(hiuArray[0].bqM()[1].toString());
            }
            catch (NumberFormatException numberFormatException) {
                this.abM = 0;
                this.abL = 0;
            }
        } else {
            this.abM = 0;
            this.abL = 0;
        }
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string2 = "player_pve_overview";
        String string3 = "";
        String string4 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string3 = " And ResourceName Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: 
                case MONSTER_KILLS: 
                case DEATHS: {
                    string = hip.lF(this.tO);
                    if (string == null) break;
                    string4 = " Order By " + string + " " + this.tN;
                    break;
                }
                case RATIO: {
                    string4 = " Order By Kills / Greatest(Deaths,1) " + this.tN;
                    break;
                }
            }
        }
        String string5 = " LIMIT " + this.tK + "," + 20;
        string = "SELECT  ResourceName,Kills,Deaths,(Select Count(ResourceName) From player_pve_overview Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n3 + string3 + ") As Rows From " + "player_pve_overview" + " Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n3 + string3 + string4 + string5;
        this.b(string, 1, "Darkfall_Read");
    }

    private void d(hiu[] hiuArray) {
        this.tP = hiuArray.length;
        String string = null;
        int n2 = 0;
        int n3 = 0;
        Float f2 = Float.valueOf(0.0f);
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            try {
                block9: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            string = objectArray[i3].toString();
                            continue block9;
                        }
                        case 1: {
                            n2 = Integer.valueOf(objectArray[i3].toString());
                            continue block9;
                        }
                        case 2: {
                            n3 = Integer.valueOf(objectArray[i3].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.tQ != 0) continue block9;
                            this.tQ = Integer.valueOf(objectArray[i3].toString());
                        }
                    }
                }
                f2 = n3 == 0 ? Float.valueOf(n2) : Float.valueOf((float)n2 / (float)n3);
                this.abN.add(new gms(string, new hir(n2, n3, f2)));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerJournalPveOverviewHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
            }
        }
        this.d();
        this.Dt();
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.c(hiuArray);
                break;
            }
            case 1: {
                this.d(hiuArray);
            }
        }
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.PveOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.PveOverviewHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Entries", true);
        int n2 = 0;
        for (gms gms2 : this.abN) {
            int n3 = gms2.fGJ != null ? (Integer)((hir)gms2.fGJ).fGI : 0;
            int n4 = gms2.fGJ != null ? (Integer)((hir)gms2.fGJ).fGJ : 0;
            object2 = gms2.fGJ != null ? (Float)((hir)gms2.fGJ).fGK : Float.valueOf(0.0f);
            object = lft.rx((String)gms2.fGI);
            Element element2 = this.Dv().b("Entry", false);
            element2.appendChild(this.Dv().b(String.valueOf(n2), "ID", false));
            element2.appendChild(this.Dv().b((String)object, "ResourceName", false));
            element2.appendChild(this.Dv().b(String.valueOf(n3), "MonsterKills", false));
            element2.appendChild(this.Dv().b(String.valueOf(n4), "Deaths", false));
            element2.appendChild(this.Dv().b(String.valueOf(object2), "Ratio", false));
            element.appendChild(element2);
            ++n2;
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("Fights", false);
        float f2 = this.abL != 0 ? (float)this.abM / (float)this.abL : (float)this.abM;
        Element element4 = this.Dv().b(String.valueOf(this.abL), "Loses", false);
        Element element5 = this.Dv().b(String.valueOf(this.abM), "Wins", false);
        object2 = this.Dv().b(String.valueOf(this.abL + this.abM), "TotalFights", false);
        object = this.Dv().b(String.valueOf(f2), "Ratio", false);
        element3.appendChild(element4);
        element3.appendChild(element5);
        element3.appendChild((Node)object2);
        element3.appendChild((Node)object);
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
        this.abN = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

