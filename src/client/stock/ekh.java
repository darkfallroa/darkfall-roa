// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class ekh
extends ehj {
    private static final int acnw = 0;
    private static final int acnx = 1;
    private static final int acny = 0;
    private static final int acnz = 1;
    private static final int acoa = 2;
    private static final int acob = 3;
    private int acoc = -1;
    private int acod = -1;
    private List acoe = ner.rzj();

    public ekh(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        String string = "Select cast(sum(Kills) As Unsigned) as Kills,cast(sum(Deaths) As Unsigned) as Deaths From player_pve_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID();
        this.aah(string, 0, "Darkfall_Read");
    }

    private void aah(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aaf(nop[] nopArray) {
        Object object;
        int n;
        if (nopArray != null && nopArray.length == 1 && nopArray[0] != null && nopArray[0].sqn().length == 2) {
            try {
                this.acod = Integer.parseInt(nopArray[0].sqn()[0].toString());
                this.acoc = Integer.parseInt(nopArray[0].sqn()[1].toString());
            }
            catch (NumberFormatException numberFormatException) {
                this.acod = 0;
                this.acoc = 0;
            }
        } else {
            this.acod = 0;
            this.acoc = 0;
        }
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_pve_overview";
        Object object2 = "";
        Object object3 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object2 = " And ResourceName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: 
                case MONSTER_KILLS: 
                case DEATHS: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object3 = " Order By " + (String)object + " " + this.lfs;
                    break;
                }
                case RATIO: {
                    object3 = " Order By Kills / Greatest(Deaths,1) " + this.lfs;
                    break;
                }
            }
        }
        String string2 = " LIMIT " + this.lfq + ",20";
        object = "SELECT  ResourceName,Kills,Deaths,(Select Count(ResourceName) From player_pve_overview Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n2 + (String)object2 + ") As `Rows` From player_pve_overview Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n2 + (String)object2 + (String)object3 + string2;
        this.aah((String)object, 1, "Darkfall_Read");
    }

    private void aah(nop[] nopArray) {
        this.lfu = nopArray.length;
        String string = null;
        int n = 0;
        int n2 = 0;
        Float f = Float.valueOf(0.0f);
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            try {
                block9: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            string = objectArray[j].toString();
                            continue block9;
                        }
                        case 1: {
                            n = Integer.valueOf(objectArray[j].toString());
                            continue block9;
                        }
                        case 2: {
                            n2 = Integer.valueOf(objectArray[j].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.lfv != 0) continue block9;
                            this.lfv = Integer.valueOf(objectArray[j].toString());
                        }
                    }
                }
                f = n2 == 0 ? Float.valueOf(n) : Float.valueOf((float)n / (float)n2);
                this.acoe.add(new nhz(string, new nlc(n, n2, f)));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerJournalPveOverviewHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
            }
        }
        this.kls();
        this.kjz();
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.aaf(nopArray);
                break;
            }
            case 1: {
                this.aah(nopArray);
            }
        }
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.PveOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.PveOverviewHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Entries", true);
        int n = 0;
        for (nhz nhz2 : this.acoe) {
            int n2 = nhz2.bszw != null ? (Integer)((nlc)nhz2.bszw).bszv : 0;
            int n3 = nhz2.bszw != null ? (Integer)((nlc)nhz2.bszw).bszw : 0;
            object2 = nhz2.bszw != null ? (Float)((nlc)nhz2.bszw).bszx : Float.valueOf(0.0f);
            object = SFResourceConstants.aqc((String)nhz2.bszv);
            Element element2 = this.kka().aal("Entry", false);
            element2.appendChild(this.kka().aac(String.valueOf(n), "ID", false));
            element2.appendChild(this.kka().aac((String)object, "ResourceName", false));
            element2.appendChild(this.kka().aac(String.valueOf(n2), "MonsterKills", false));
            element2.appendChild(this.kka().aac(String.valueOf(n3), "Deaths", false));
            element2.appendChild(this.kka().aac(String.valueOf(object2), "Ratio", false));
            element.appendChild(element2);
            ++n;
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("Fights", false);
        float f = this.acoc != 0 ? (float)this.acod / (float)this.acoc : (float)this.acod;
        Element element4 = this.kka().aac(String.valueOf(this.acoc), "Loses", false);
        Element element5 = this.kka().aac(String.valueOf(this.acod), "Wins", false);
        object2 = this.kka().aac(String.valueOf(this.acoc + this.acod), "TotalFights", false);
        object = this.kka().aac(String.valueOf(f), "Ratio", false);
        element3.appendChild(element4);
        element3.appendChild(element5);
        element3.appendChild((Node)object2);
        element3.appendChild((Node)object);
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
        this.acoe = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

