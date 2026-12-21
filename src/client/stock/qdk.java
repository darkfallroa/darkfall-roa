// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class qdk {
    private static final String asqh = "SFPlayerJournalManager";
    private static final int ayqm = 0x4A000000;
    private static final int azyk = 65535;
    private static final int azyl = 0;
    private static final int azyu = 1;
    private static final int azza = 2;
    private static final int azzm = 3;
    private static final int azzo = 4;
    private static final int azzq = 5;
    private static final int cigg = 6;
    private static final int abkw = SFDarkfallConfig.abkw;
    private static final int abkx = SFDarkfallConfig.abkx;
    private final aiq azzu;
    private ekm MessageDelegator;
    private int azzy = 0;
    private final Map baaa = ner.rzk();

    public static boolean ehg(int n) {
        return n >= 0x4A000000 && n <= 1241579519;
    }

    public static int ehh(int n) {
        return n & 0xFFFF;
    }

    private int ehi(int n) {
        return 0x4A000000 | n & 0xFFFF;
    }

    public qdk(aiq aiq2) {
        this.azzu = aiq2;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    private int utg() {
        return this.azzu.getGUID().getObjectSpaceGUID();
    }

    private int wki() {
        return SFRaceAlliance.getRaceAllianceFromRaceType(this.azzu.axu()).ordinal();
    }

    private int uth() {
        int n = this.azzy & 0xFFFF;
        ++this.azzy;
        return n;
    }

    public void aaa(qec qec2) {
        String string;
        if (qec2 == null || this.MessageDelegator == null) {
            return;
        }
        int n = qec2.baad;
        if (!qeg.ehp(n)) {
            return;
        }
        if (n == 19 || n == 20) {
            this.azzu.vyj().aaa(qec2);
            return;
        }
        if (n == 12) {
            this.aab(qec2);
            return;
        }
        int n2 = qec2.atqs < 0 ? 0 : qec2.atqs;
        int n3 = n2 * 20;
        String string2 = string = riz.exk(n) ? riz.aaa(n, riz.act(qec2.abls, this.wki()), this.utg(), this.wki(), n3, 20, System.currentTimeMillis(), abkw, abkx) : this.aac(n, this.utg(), n3, qec2.abls);
        if (string == null) {
            return;
        }
        qdl qdl2 = new qdl();
        qdl2.lrz = 0;
        qdl2.baac = qec2.aej();
        qdl2.nhn = qec2.nhn;
        qdl2.baad = n;
        qdl2.atqs = n2;
        this.aaa(string, qdl2, "Darkfall_Read");
    }

    private void aab(qec qec2) {
        String[] stringArray;
        Map map2 = ner.rzk();
        asa asa2 = this.azzu.bai();
        if (asa2 != null) {
            stringArray = asa2.uti();
            for (int i = 0; i < stringArray.size(); ++i) {
                map2.put(((int[])stringArray.get(i))[0], ((int[])stringArray.get(i))[1]);
            }
        }
        stringArray = this.ehj(12);
        ArrayList arrayList = ner.rzj();
        int n = 0;
        Map map3 = SFGamelogicInfo.ses();
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                dre dre2 = (dre)entry.getValue();
                if (dre2 == null) continue;
                Integer n2 = (Integer)map2.get(entry.getKey());
                arrayList.add(qdk.cbm(dre2.jml()));
                arrayList.add(qdk.cbm(dre2.jmd()));
                arrayList.add(String.valueOf(n2 != null ? n2 : 0));
                ++n;
            }
        }
        qed qed2 = (qed)this.MessageDelegator.aap(35074, this.azzu.getGUID(), qec2.aej());
        qed2.nhn = qec2.nhn;
        qed2.baad = 12;
        qed2.ceas = stringArray;
        qed2.cecw = arrayList.toArray(new String[arrayList.size()]);
        qed2.cecx = stringArray.length;
        qed2.ceau = n;
        qed2.ceav = Math.max(n, 1);
        qed2.atqs = 0;
        this.MessageDelegator.abd(qed2);
    }

    private static String cbm(String string) {
        return string == null ? "" : string;
    }

    void aaa(SFGUID sFGUID, int n, int n2, String[] stringArray, List list, int n3) {
        if (this.MessageDelegator == null || sFGUID == null) {
            return;
        }
        qed qed2 = (qed)this.MessageDelegator.aap(35074, this.azzu.getGUID(), sFGUID);
        qed2.nhn = n;
        qed2.baad = n2;
        qed2.ceas = stringArray;
        qed2.cecw = list.toArray(new String[list.size()]);
        qed2.cecx = stringArray.length;
        qed2.ceau = n3;
        qed2.ceav = Math.max(n3, 1);
        qed2.atqs = 0;
        this.MessageDelegator.abd(qed2);
    }

    void wkj() {
        if (this.MessageDelegator == null) {
            this.azzu.vyj().abx(null);
            return;
        }
        qdl qdl2 = new qdl();
        qdl2.lrz = 6;
        this.aaa("SELECT ResourceName, Kills FROM player_pve_overview WHERE GameID=" + abkw + " AND WorldID=" + abkx + " AND CharacterID=" + this.utg(), qdl2, "Darkfall_Read");
    }

    private void aaj(noo noo2) {
        Map map2 = ner.rzk();
        nop[] nopArray = noo2.sql();
        for (int i = 0; nopArray != null && i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            if (nojArray == null || nojArray.length < 2 || nojArray[0] == null || nojArray[1] == null) continue;
            map2.put(nojArray[0].toString(), qdk.abz(nojArray[1].toString(), 0));
        }
        this.azzu.vyj().abx(map2);
    }

    public void aaa(qea qea2) {
        if (qea2 == null || this.MessageDelegator == null) {
            return;
        }
        if (qea2.baad != 8) {
            this.aaa(qea2.aej(), qea2.nhn, qea2.baad, qea2.agur, 3, -1, null, null);
            return;
        }
        switch (qea2.agur) {
            case 0: {
                this.aab(qea2);
                break;
            }
            case 1: {
                this.aac(qea2);
                break;
            }
            case 2: {
                this.aad(qea2);
                break;
            }
            case 3: {
                this.aae(qea2);
                break;
            }
            default: {
                this.aaa(qea2.aej(), qea2.nhn, qea2.baad, qea2.agur, 3, -1, null, null);
            }
        }
    }

    private void aab(qea qea2) {
        int n = qea2.cecn;
        if (n < 0) {
            this.aaa(qea2.aej(), qea2.nhn, 8, qea2.agur, 3, -1, null, null);
            return;
        }
        String string = "Select NoteID,Title,Text,TimeStamp FROM player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And NoteID=" + n + " And CharacterID=" + this.utg();
        qdl qdl2 = this.aaa(1, qea2);
        this.aaa(string, qdl2, "Darkfall_Read");
    }

    private void aac(qea qea2) {
        String string = qea2.ceco;
        String string2 = qea2.cecp;
        if (!this.aaa(qea2, string, string2)) {
            return;
        }
        qdl qdl2 = this.aaa(2, qea2);
        qdl2.baae = qdk.cbq(string);
        qdl2.cdxg = qdk.cbq(string2 == null ? "" : string2);
        String string3 = "Select count(CharacterID) From player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + this.utg();
        this.aaa(string3, qdl2, "Darkfall_Read");
    }

    private void aad(qea qea2) {
        int n = qea2.cecn;
        String string = qea2.ceco;
        String string2 = qea2.cecp;
        if (n < 0 || !this.aaa(qea2, string, string2)) {
            return;
        }
        String string3 = "Update player_journal_notes Set Text=" + qdk.cbq(string2 == null ? "" : string2) + ", Title=" + qdk.cbq(string) + " Where NoteID=" + n + " And CharacterID=" + this.utg() + " And GameID=" + abkw + " And WorldID=" + abkx;
        qdl qdl2 = this.aaa(4, qea2);
        this.aaa(string3, qdl2, "Darkfall");
    }

    private void aae(qea qea2) {
        int n = qea2.cecn;
        if (n < 0) {
            this.aaa(qea2.aej(), qea2.nhn, 8, qea2.agur, 3, -1, null, null);
            return;
        }
        String string = "Delete From player_journal_notes Where NoteID=" + n + " And CharacterID=" + this.utg() + " And GameID=" + abkw + " And WorldID=" + abkx;
        qdl qdl2 = this.aaa(5, qea2);
        this.aaa(string, qdl2, "Darkfall");
    }

    private boolean aaa(qea qea2, String string, String string2) {
        if (string == null || string.trim().length() == 0 || string.length() > 60 || string2 != null && string2.length() > 300) {
            this.aaa(qea2.aej(), qea2.nhn, 8, qea2.agur, 3, -1, null, null);
            return false;
        }
        return true;
    }

    private qdl aaa(int n, qea qea2) {
        qdl qdl2 = new qdl();
        qdl2.lrz = n;
        qdl2.baac = qea2.aej();
        qdl2.nhn = qea2.nhn;
        qdl2.baad = 8;
        qdl2.agur = qea2.agur;
        return qdl2;
    }

    public void aab(int n, man man2) {
        qdl qdl2 = (qdl)this.baaa.remove(n);
        if (qdl2 == null) {
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            this.aaa(qdl2);
            return;
        }
        switch (qdl2.lrz) {
            case 0: {
                this.aaa(qdl2, noo2);
                break;
            }
            case 1: {
                this.aab(qdl2, noo2);
                break;
            }
            case 2: {
                this.aac(qdl2, noo2);
                break;
            }
            case 3: {
                this.aab(qdl2);
                break;
            }
            case 4: {
                this.aab(qdl2);
                break;
            }
            case 5: {
                this.aab(qdl2);
                break;
            }
            case 6: {
                this.aaj(noo2);
                break;
            }
        }
    }

    private void aaa(qdl qdl2, noo noo2) {
        nop[] nopArray = noo2.sql();
        if (riz.exk(qdl2.baad)) {
            this.aaa(qdl2, nopArray);
            return;
        }
        String[] stringArray = this.ehj(qdl2.baad);
        int n = stringArray.length;
        ArrayList arrayList = ner.rzj();
        int n2 = 0;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            String[] stringArray2 = this.aaa(qdl2.baad, nojArray);
            if (stringArray2 == null) continue;
            for (int j = 0; j < n; ++j) {
                arrayList.add(j < stringArray2.length && stringArray2[j] != null ? stringArray2[j] : "");
            }
            if (n2 != 0 || nojArray.length <= 0) continue;
            n2 = qdk.abz(nojArray[nojArray.length - 1].toString(), 0);
        }
        if (n2 == 0) {
            n2 = nopArray.length;
        }
        qed qed2 = (qed)this.MessageDelegator.aap(35074, this.azzu.getGUID(), qdl2.baac);
        qed2.nhn = qdl2.nhn;
        qed2.baad = qdl2.baad;
        qed2.ceas = stringArray;
        qed2.cecw = arrayList.toArray(new String[arrayList.size()]);
        qed2.cecx = n;
        qed2.ceau = n2;
        qed2.ceav = 20;
        qed2.atqs = qdl2.atqs;
        this.MessageDelegator.abd(qed2);
    }

    private void aaa(qdl qdl2, nop[] nopArray) {
        noj[] nojArray;
        String[][] stringArray = new String[nopArray.length][];
        for (int i = 0; i < nopArray.length; ++i) {
            nojArray = nopArray[i].sqn();
            stringArray[i] = new String[nojArray.length];
            for (int j = 0; j < nojArray.length; ++j) {
                stringArray[i][j] = nojArray[j] == null ? "" : nojArray[j].toString();
            }
        }
        String[] stringArray2 = riz.exm(qdl2.baad);
        nojArray = qdl2.baad == 21 ? riz.aaa(stringArray, this.wki(), rjr.aac(SFGamelogicInfo.yrm())) : riz.aaa(qdl2.baad, stringArray, qdl2.atqs * 20);
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < nojArray.length; ++i) {
            for (int j = 0; j < stringArray2.length; ++j) {
                arrayList.add(j < ((noj)nojArray[i]).length && nojArray[i][j] != null ? nojArray[i][j] : "");
            }
        }
        qed qed2 = (qed)this.MessageDelegator.aap(35074, this.azzu.getGUID(), qdl2.baac);
        qed2.nhn = qdl2.nhn;
        qed2.baad = qdl2.baad;
        qed2.ceas = stringArray2;
        qed2.cecw = arrayList.toArray(new String[arrayList.size()]);
        qed2.cecx = stringArray2.length;
        qed2.ceau = qdl2.baad == 21 ? nojArray.length : riz.aaa(qdl2.baad, stringArray);
        qed2.ceav = 20;
        qed2.atqs = qdl2.atqs;
        this.MessageDelegator.abd(qed2);
    }

    private void aab(qdl qdl2, noo noo2) {
        nop[] nopArray = noo2.sql();
        if (nopArray.length != 1 || nopArray[0].sqn().length != 4) {
            this.aaa(qdl2.baac, qdl2.nhn, 8, qdl2.agur, 3, -1, null, null);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        int n = qdk.abz(nojArray[0].toString(), -1);
        this.aaa(qdl2.baac, qdl2.nhn, 8, qdl2.agur, 0, n, nojArray[1].toString(), nojArray[2].toString());
    }

    private void aac(qdl qdl2, noo noo2) {
        int n;
        nop[] nopArray = noo2.sql();
        if (nopArray.length > 0 && (n = qdk.abz(nopArray[0].sqn()[0].toString(), 0)) >= 40) {
            this.aaa(qdl2.baac, qdl2.nhn, 8, qdl2.agur, 2, -1, null, null);
            return;
        }
        String string = "'" + String.valueOf(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis())) + "'";
        String string2 = "Insert Into player_journal_notes(GameID,WorldID,CharacterID,TimeStamp,Title,Text) Values(" + abkw + "," + abkx + "," + this.utg() + "," + string + "," + qdl2.baae + "," + qdl2.cdxg + ")";
        qdl2.lrz = 3;
        this.aaa(string2, qdl2, "Darkfall");
    }

    private String[] ehj(int n) {
        switch (n) {
            case 7: {
                return new String[]{"@ICON@", "Source", "Enchant", "Result", "Location", "Time"};
            }
            case 8: {
                return new String[]{"Id", "Title", "Date"};
            }
            case 1: 
            case 9: {
                return new String[]{"@RACEICON@", "Name", "Clan", "Skill", "Location", "Time"};
            }
            case 2: {
                return new String[]{"Monster", "Skill", "Location", "Time"};
            }
            case 13: {
                return new String[]{"Monster", "Kills"};
            }
            case 14: {
                return new String[]{"Player", "Kills"};
            }
            case 15: {
                return new String[]{"Kills", "Deaths", "Ratio"};
            }
            case 3: 
            case 4: {
                return new String[]{"@RACEICON@", "Player", "Location", "Time"};
            }
            case 5: {
                return new String[]{"Target", "Skill", "Location", "Time"};
            }
            case 6: {
                return new String[]{"@ICON@", "Item", "Qty", "Location", "Time"};
            }
            case 10: {
                return new String[]{"Item", "Crafted"};
            }
            case 11: {
                return new String[]{"Skill", "Crafted"};
            }
            case 12: {
                return new String[]{"Trade Route", "Faction", "Runs"};
            }
        }
        return new String[]{""};
    }

    private String aac(int n, int n2, int n3, String string) {
        String string2 = " LIMIT " + n3 + ",20";
        switch (n) {
            case 7: {
                String string3 = "player_enchanting_history";
                String string4 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
                return "SELECT OriginalResource,ResourceName,ResultResource,TileName,TimeStamp, (SELECT COUNT(ResourceName) FROM (Select TileID,ResourceName From player_enchanting_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID) From  (Select WorldID,GameID,TimeStamp,OriginalResource,ResourceName,ResultResource,CharacterID,player_enchanting_history.TileID FROM player_enchanting_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID= " + n2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID Order By TimeStamp DESC" + string2;
            }
            case 8: {
                String string5 = "player_journal_notes";
                return "Select NoteID,TimeStamp,Title,(Select Count(NoteID) From player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + ") As TotalRows  FROM player_journal_notes Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + " Order By TimeStamp DESC" + string2;
            }
            case 1: {
                return this.aab(n2, n3, "Target", "", string);
            }
            case 9: {
                return this.aab(n2, n3, "", "Target", string);
            }
            case 2: {
                String string6 = "player_pve_history";
                String string7 = " Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID";
                String string8 = string != null && string.length() > 0 ? " AND ResourceName Like " + qdk.cbq("%" + string + "%") : "";
                return "SELECT TimeStamp,SkillName,ResourceName,TileName,(SELECT COUNT(ResourceName) FROM player_pve_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + string8 + ") AS `ROWS` FROM player_pve_history Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + string8 + " ORDER BY TimeStamp DESC" + string2;
            }
            case 13: {
                String string9 = "player_pve_history";
                return "SELECT ResourceName,COUNT(*) AS Total,(SELECT COUNT(DISTINCT ResourceName) FROM player_pve_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") AS TotalRows FROM player_pve_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + " GROUP BY ResourceName ORDER BY Total DESC" + string2;
            }
            case 14: {
                String string10 = "player_pvp_history";
                String string11 = "login_characters";
                String string12 = "historic_characters";
                int n4 = 10000000;
                String string13 = this.aae("player_pvp_history", "login_characters", "historic_characters", "Target");
                return "SELECT if(player_pvp_history.TargetCharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,COUNT(*) AS Total,(SELECT COUNT(DISTINCT player_pvp_history.TargetCharacterID) FROM player_pvp_history WHERE player_pvp_history.WorldID=" + abkx + " AND player_pvp_history.GameID=" + abkw + " AND player_pvp_history.CharacterID=" + n2 + ") AS TotalRows FROM player_pvp_history" + string13 + " WHERE player_pvp_history.WorldID=" + abkx + " AND player_pvp_history.GameID=" + abkw + " AND player_pvp_history.CharacterID=" + n2 + " GROUP BY player_pvp_history.TargetCharacterID ORDER BY Total DESC" + string2;
            }
            case 15: {
                String string14 = "player_pvp_history";
                return "SELECT (SELECT COUNT(*) FROM player_pvp_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") AS Kills,(SELECT COUNT(*) FROM player_pvp_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND TargetCharacterID=" + n2 + ") AS Deaths,1 AS TotalRows";
            }
            case 3: {
                return this.abk(n2, n3, 1);
            }
            case 4: {
                return this.abk(n2, n3, 0);
            }
            case 5: {
                String string15 = "player_destroyed_resource_history";
                String string16 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
                return "SELECT TimeStamp,SkillName,DisplayName,TileName,(SELECT COUNT(DisplayName) FROM (Select TileID,DisplayName From player_destroyed_resource_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") As TotalEntries) FROM (Select WorldID,GameID,TimeStamp,SkillName,CharacterID,DisplayName,player_destroyed_resource_history.TileID FROM player_destroyed_resource_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") As TotalEntries Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID ORDER BY TimeStamp DESC" + string2;
            }
            case 11: {
                String string17 = "player_crafting_overview";
                return "SELECT SkillName,Sum(Quantity) AS Total,(SELECT COUNT(DISTINCT SkillName) From player_crafting_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + ") AS TotalRows From player_crafting_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + " Group By SkillName Order By Total DESC" + string2;
            }
            case 10: {
                String string18 = "player_crafting_overview";
                String string19 = string != null && string.length() > 0 ? " And SkillName=" + qdk.cbq(string) : "";
                return "SELECT ResourceName,Sum(Quantity) AS Total,(SELECT COUNT(DISTINCT ResourceName) From player_crafting_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + string19 + ") AS TotalRows From player_crafting_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n2 + string19 + " Group By ResourceName Order By Total DESC" + string2;
            }
            case 6: {
                String string20 = "player_crafting_history";
                String string21 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
                return "SELECT ResourceName,Quantity,TileName,TimeStamp,(SELECT COUNT(ResourceName) FROM (Select TileID,ResourceName From player_crafting_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") As TotalEntries Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID) From (Select WorldID,GameID,TimeStamp,ResourceName,Quantity,CharacterID,player_crafting_history.TileID FROM player_crafting_history WHERE WorldID=" + abkx + " AND GameID=" + abkw + " AND CharacterID=" + n2 + ") As TotalEntries Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID ORDER BY TimeStamp DESC" + string2;
            }
        }
        return null;
    }

    private String aab(int n, int n2, String string, String string2, String string3) {
        String string4 = "player_pvp_history";
        String string5 = "login_characters";
        String string6 = "historic_characters";
        int n3 = 10000000;
        String string7 = " LIMIT " + n2 + ",20";
        String string8 = " Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID";
        String string9 = this.aae("player_pvp_history", "login_characters", "historic_characters", string);
        String string10 = string3 != null && string3.length() > 0 ? " AND (concat(login_characters.FirstName,' ',login_characters.LastName) Like " + qdk.cbq("%" + string3 + "%") + " OR concat(historic_characters.FirstName,' ',historic_characters.LastName) Like " + qdk.cbq("%" + string3 + "%") + ")" : "";
        return "SELECT TimeStamp,SkillName,player_pvp_history." + string + "CharacterID,if(player_pvp_history." + string + "CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(player_pvp_history." + string + "CharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(player_pvp_history." + string + "CharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender," + string + "ClanName,TileName,(SELECT COUNT(player_pvp_history." + string2 + "CharacterID) FROM player_pvp_history Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string9 + " WHERE player_pvp_history.WorldID=" + abkx + " AND player_pvp_history.GameID=" + abkw + " AND player_pvp_history." + string2 + "CharacterID=" + n + string10 + ") AS TOTAL_ENTRIES FROM player_pvp_history Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string9 + " WHERE player_pvp_history.WorldID=" + abkx + " AND player_pvp_history.GameID=" + abkw + " AND player_pvp_history." + string2 + "CharacterID=" + n + string10 + " ORDER BY TimeStamp DESC" + string7;
    }

    private String abk(int n, int n2, int n3) {
        String string = "player_gank_revive_history";
        String string2 = "login_characters";
        String string3 = "historic_characters";
        int n4 = 10000000;
        String string4 = "Target";
        String string5 = "";
        String string6 = " LIMIT " + n2 + ",20";
        String string7 = " Inner Join tileids_names On tileids_names.TileID=player_gank_revive_history.TileID";
        String string8 = this.aae("player_gank_revive_history", "login_characters", "historic_characters", "Target");
        return "SELECT TimeStamp,player_gank_revive_history.TargetCharacterID,if(player_gank_revive_history.TargetCharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(player_gank_revive_history.TargetCharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(player_gank_revive_history.TargetCharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender,TileName,(SELECT COUNT(player_gank_revive_history.TargetCharacterID) FROM player_gank_revive_history" + string8 + " Inner Join tileids_names On tileids_names.TileID=player_gank_revive_history.TileID WHERE player_gank_revive_history.WorldID=" + abkx + " AND player_gank_revive_history.GameID=" + abkw + " AND player_gank_revive_history.CharacterID=" + n + " AND IsGanked=" + n3 + ") AS `ROWS` FROM player_gank_revive_history" + string8 + " Inner Join tileids_names On tileids_names.TileID=player_gank_revive_history.TileID WHERE player_gank_revive_history.WorldID=" + abkx + " AND player_gank_revive_history.GameID=" + abkw + " AND player_gank_revive_history.CharacterID=" + n + " AND IsGanked=" + n3 + " ORDER BY TimeStamp DESC" + string6;
    }

    private String aae(String string, String string2, String string3, String string4) {
        return " Left Join " + string2 + " On " + string2 + ".CharacterID=" + string + "." + string4 + "CharacterID And " + string2 + ".GameID=" + string + ".GameID And " + string2 + ".WorldID=" + string + ".WorldID Left Join " + string3 + " On " + string3 + ".CharacterID=" + string + "." + string4 + "CharacterID And " + string3 + ".GameID=" + string + ".GameID And " + string3 + ".WorldID=" + string + ".WorldID";
    }

    private String[] aaa(int n, noj[] nojArray) {
        switch (n) {
            case 7: {
                if (nojArray.length < 5) {
                    return null;
                }
                return new String[]{nojArray[0].toString(), SFResourceConstants.aqc(nojArray[0].toString()), SFResourceConstants.aqc(nojArray[1].toString()), SFResourceConstants.aqc(nojArray[2].toString()), nojArray[3].toString(), nojArray[4].toString()};
            }
            case 8: {
                if (nojArray.length < 3) {
                    return null;
                }
                return new String[]{nojArray[0].toString(), nojArray[2].toString(), nojArray[1].toString()};
            }
            case 1: 
            case 9: {
                if (nojArray.length < 8) {
                    return null;
                }
                return new String[]{nojArray[4].toString() + "|" + nojArray[5].toString(), nojArray[3].toString(), nojArray[6].toString(), qdk.cbn(nojArray[1].toString()), nojArray[7].toString(), nojArray[0].toString()};
            }
            case 2: {
                if (nojArray.length < 4) {
                    return null;
                }
                return new String[]{SFResourceConstants.aqc(nojArray[2].toString()), qdk.cbn(nojArray[1].toString()), nojArray[3].toString(), nojArray[0].toString()};
            }
            case 13: {
                if (nojArray.length < 2) {
                    return null;
                }
                return new String[]{SFResourceConstants.aqc(nojArray[0].toString()), nojArray[1].toString()};
            }
            case 14: {
                if (nojArray.length < 2) {
                    return null;
                }
                return new String[]{nojArray[0].toString(), nojArray[1].toString()};
            }
            case 15: {
                if (nojArray.length < 2) {
                    return null;
                }
                int n2 = qdk.abz(nojArray[0].toString(), 0);
                int n3 = qdk.abz(nojArray[1].toString(), 0);
                String string = n3 > 0 ? String.format(Locale.US, "%.2f", (double)n2 / (double)n3) : (n2 > 0 ? "-" : "0.00");
                return new String[]{String.valueOf(n2), String.valueOf(n3), string};
            }
            case 3: 
            case 4: {
                if (nojArray.length < 6) {
                    return null;
                }
                return new String[]{nojArray[3].toString() + "|" + nojArray[4].toString(), nojArray[2].toString(), nojArray[5].toString(), nojArray[0].toString()};
            }
            case 5: {
                if (nojArray.length < 4) {
                    return null;
                }
                return new String[]{nojArray[2].toString(), qdk.cbn(nojArray[1].toString()), nojArray[3].toString(), nojArray[0].toString()};
            }
            case 6: {
                if (nojArray.length < 4) {
                    return null;
                }
                return new String[]{nojArray[0].toString(), SFResourceConstants.aqc(nojArray[0].toString()), nojArray[1].toString(), nojArray[2].toString(), nojArray[3].toString()};
            }
            case 10: 
            case 11: {
                if (nojArray.length < 2) {
                    return null;
                }
                return new String[]{nojArray[0].toString(), nojArray[1].toString()};
            }
        }
        return null;
    }

    private static String cbn(String string) {
        return string == null ? "" : string.replace("s_", "");
    }

    private static String cbo(String string) {
        String string2 = SFDarkfallConstants.aal(qdk.abz(string, -1));
        return string2 == null ? "" : string2;
    }

    private static String cbp(String string) {
        String string2 = SFDarkfallConstants.aau(qdk.abz(string, -1));
        return string2 == null ? "" : string2;
    }

    private void aaa(String string, qdl qdl2, String string2) {
        int n = this.uth();
        this.baaa.put(n, qdl2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.azzu.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(this.ehi(n));
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(qdl qdl2) {
        if (qdl2.lrz == 6) {
            this.azzu.vyj().abx(null);
            return;
        }
        if (qdl2.lrz == 0) {
            qed qed2 = (qed)this.MessageDelegator.aap(35074, this.azzu.getGUID(), qdl2.baac);
            qed2.nhn = qdl2.nhn;
            qed2.baad = qdl2.baad;
            qed2.ceas = this.ehj(qdl2.baad);
            qed2.cecw = new String[0];
            qed2.cecx = this.ehj(qdl2.baad).length;
            qed2.ceau = 0;
            qed2.ceav = 20;
            qed2.atqs = qdl2.atqs;
            this.MessageDelegator.abd(qed2);
        } else {
            this.aaa(qdl2.baac, qdl2.nhn, qdl2.baad, qdl2.agur, 1, -1, null, null);
        }
    }

    private void aab(qdl qdl2) {
        this.aaa(qdl2.baac, qdl2.nhn, qdl2.baad, qdl2.agur, 0, -1, null, null);
    }

    private void aaa(SFGUID sFGUID, int n, int n2, int n3, int n4, int n5, String string, String string2) {
        if (this.MessageDelegator == null || sFGUID == null) {
            return;
        }
        qeb qeb2 = (qeb)this.MessageDelegator.aap(35076, this.azzu.getGUID(), sFGUID);
        qeb2.nhn = n;
        qeb2.baad = n2;
        qeb2.agur = n3;
        qeb2.agn = n4;
        qeb2.ceao = n5;
        qeb2.ceap = string;
        qeb2.ceaq = string2;
        this.MessageDelegator.abd(qeb2);
    }

    private static String cbq(String string) {
        if (string == null) {
            return "''";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() + 2);
        stringBuilder.append('\'');
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '\'' || c == '\\') {
                stringBuilder.append('\\');
            }
            stringBuilder.append(c);
        }
        stringBuilder.append('\'');
        return stringBuilder.toString();
    }

    private static int abz(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }
}

