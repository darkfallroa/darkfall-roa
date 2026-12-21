// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.apache.commons.collections.MultiMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$GankReviveFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class lhd
extends afz {
    public static final int TIMESTAMP = 0;
    public static final int liQ = 1;
    public static final int bBq = 2;
    public static final int liR = 3;
    public static final int liS = 4;
    public static final int aeT = 5;
    public static final int frX = 6;
    private boolean liT = false;
    private MultiMap liU = kvs.cgE();
    private int hUF = Filters$GankReviveFilters.FromMe.ordinal();

    public lhd(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        int n4 = this.liT ? 1 : 0;
        String string = "login_characters";
        String string2 = "historic_characters";
        String string3 = "player_gank_revive_history";
        String string4 = "tileids_names";
        this.hUF = this.bIe().boP();
        if (!Filters$GankReviveFilters.isValidOrdinal(this.hUF)) {
            this.hUF = Filters$GankReviveFilters.FromMe.ordinal();
        }
        String string5 = this.hUF == Filters$GankReviveFilters.FromMe.ordinal() ? "Target" : "";
        String string6 = this.hUF == Filters$GankReviveFilters.FromMe.ordinal() ? "" : "Target";
        String string7 = " Left Join login_characters On  login_characters.CharacterID=player_gank_revive_history." + string5 + "CharacterID" + " And " + "login_characters" + ".GameID=" + "player_gank_revive_history" + ".GameID" + " And " + "login_characters" + ".WorldID=" + "player_gank_revive_history" + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + "player_gank_revive_history" + "." + string5 + "CharacterID" + " And " + "historic_characters" + ".GameID=" + "player_gank_revive_history" + ".GameID" + " And " + "historic_characters" + ".WorldID=" + "player_gank_revive_history" + ".WorldID";
        String string8 = " LIMIT " + this.tK + "," + 20;
        String string9 = " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID";
        String string10 = "";
        String string11 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string10 = " AND (if(player_gank_revive_history.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.tM + "%')";
                    break;
                }
                case RACE: {
                    int n5 = igs.ny(this.tM);
                    if (n5 == 0) break;
                    string10 = " And Race=" + n5;
                    break;
                }
                case GENDER: {
                    int n6 = igs.nA(this.tM);
                    if (n6 == 0) break;
                    string10 = " And Gender=" + n6;
                    break;
                }
                case TILE_NAME: {
                    string10 = " And tileids_names.TileName Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string11 = " Order By if(player_gank_revive_history.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.tN;
                    break;
                }
                case RACE: 
                case GENDER: 
                case TILE_NAME: {
                    String string12 = hip.lF(this.tO);
                    if (string12 == null) break;
                    string11 = " Order By " + string12 + " " + this.tN;
                    break;
                }
                case TIMEDATA: {
                    string11 = " Order By TimeStamp " + this.tN;
                    break;
                }
            }
        }
        String string13 = "SELECT TimeStamp,player_gank_revive_history." + string5 + "CharacterID," + " if(" + "player_gank_revive_history" + "." + string5 + "CharacterID<" + 10000000 + "," + " concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + "." + "LastName)," + " concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + "." + "LastName)) As PlayerName," + "if(" + "player_gank_revive_history" + "." + string5 + "CharacterID<" + 10000000 + "," + "login_characters" + ".Race," + "historic_characters" + "." + "Race) As Race," + "if(" + "player_gank_revive_history" + "." + string5 + "CharacterID<" + 10000000 + "," + "login_characters" + ".Gender," + "historic_characters" + "." + "Gender) As Gender," + "TileName," + "(SELECT COUNT(" + "player_gank_revive_history" + "." + string5 + "CharacterID) FROM " + "player_gank_revive_history" + string7 + " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID" + " WHERE " + "player_gank_revive_history" + ".WorldID=" + bbb + " AND " + "player_gank_revive_history" + ".GameID=" + bba + " AND " + "player_gank_revive_history" + "." + string6 + "CharacterID=" + n3 + " AND     IsGanked=" + n4 + string10 + ") AS ROWS FROM " + "player_gank_revive_history" + string7 + " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID" + " WHERE " + "player_gank_revive_history" + ".WorldID=" + bbb + " AND " + "player_gank_revive_history" + ".GameID=" + bba + " AND " + "player_gank_revive_history" + "." + string6 + "CharacterID=" + n3 + " AND     IsGanked=" + n4 + string10 + string11 + string8;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string13);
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
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            lcr lcr2 = new lcr(this, null);
            try {
                block12: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            lcr2.foe = cznArray[i3].toString();
                            continue block12;
                        }
                        case 1: {
                            lcr2.aaC = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
                            continue block12;
                        }
                        case 2: {
                            lcr2.aLD = cznArray[i3].toString();
                            continue block12;
                        }
                        case 3: {
                            lcr2.jXQ = igs.Cq(Integer.valueOf(cznArray[i3].toString()));
                            continue block12;
                        }
                        case 4: {
                            lcr2.jXR = igs.Cy(Integer.valueOf(cznArray[i3].toString()));
                            continue block12;
                        }
                        case 5: {
                            lcr2.aCn = cznArray[i3].toString();
                            continue block12;
                        }
                        case 6: {
                            if (this.tQ != 0) continue block12;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                            continue block12;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.liU.put(lcr2.aaC, lcr2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Document document = this.liT ? (Document)fin.gdy.get(SFWebGateJournalRequest.GanksHarvester.getName()) : (Document)fin.gdy.get(SFWebGateJournalRequest.RevivesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester " + SFWebGateJournalRequest.GanksHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Players", false);
        Iterator iterator = this.liU.values().iterator();
        while (iterator.hasNext()) {
            element = this.Dv().b("Player", false);
            object = (lcr)iterator.next();
            element.appendChild(this.Dv().b(String.valueOf(((lcr)object).aaC.getObjectSpaceGUID()), "CharacterID", false));
            element.appendChild(this.Dv().b(((lcr)object).aLD, "FullName", false));
            element.appendChild(this.Dv().b(((lcr)object).jXQ, "Race", false));
            element.appendChild(this.Dv().b(((lcr)object).jXR, "Gender", false));
            element.appendChild(this.Dv().b(((lcr)object).foe, "TimeData", false));
            element.appendChild(this.Dv().b(((lcr)object).aCn, "TileName", false));
            element2.appendChild(element);
        }
        node.appendChild(element2);
        if (this.tR) {
            element = this.Dv().b("StatsGridLiveFilters", false);
            object = this.Dv().b("StatsGridLiveFilter", false);
            for (int i2 = 0; i2 < Filters$GankReviveFilters.values().length; ++i2) {
                Element element3 = this.Dv().b("GankReviveFilter", false);
                element3.appendChild(this.Dv().b(String.valueOf(Filters$GankReviveFilters.values()[i2].ordinal()), "Index", false));
                element3.appendChild(this.Dv().b(Filters$GankReviveFilters.values()[i2].getName(), "Name", false));
                if (i2 == this.hUF) {
                    element3.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element3);
            }
            element.appendChild((Node)object);
            node.appendChild(element);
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

    public void oK(boolean bl2) {
        this.liT = bl2;
    }

    @Override
    protected void e() {
        this.liU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

