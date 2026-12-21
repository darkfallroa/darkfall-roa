// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bson.BsonArray;
import org.bson.BsonBoolean;
import org.bson.BsonDocument;
import org.bson.BsonDouble;
import org.bson.BsonInt32;
import org.bson.BsonInt64;
import org.bson.BsonString;
import org.bson.BsonValue;
import org.bson.Document;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ntm {
    public List abl(Map map2) {
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(this.aab(entry));
        }
        return arrayList;
    }

    private BsonDocument aab(Map.Entry entry) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("task_id", (BsonValue)new BsonInt32(((Integer)entry.getKey()).intValue()));
        bsonDocument.append("current_stage", (BsonValue)new BsonInt32(((mcx)entry.getValue()).flb()));
        bsonDocument.append("completed", (BsonValue)new BsonBoolean(((mcx)entry.getValue()).qsz()));
        return bsonDocument;
    }

    public Map adc(Object object) {
        ArrayList arrayList = (ArrayList)object;
        Map map2 = ner.rzk();
        for (Object e : arrayList) {
            Document document = (Document)e;
            mcx mcx2 = new mcx();
            mcx2.bbh(((Number)document.get((Object)"task_id")).intValue());
            mcx2.dmn(((Number)document.get((Object)"current_stage")).intValue());
            mcx2.akk(document.getBoolean((Object)"completed"));
            map2.put(mcx2.fla(), mcx2);
        }
        return map2;
    }

    public List abm(Map map2) {
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(this.aac(entry));
        }
        return arrayList;
    }

    private BsonDocument aac(Map.Entry entry) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(((Integer)entry.getKey()).intValue()));
        bsonDocument.append("kill_count", (BsonValue)new BsonInt32(((Integer)entry.getValue()).intValue()));
        return bsonDocument;
    }

    public Map ade(Object object) {
        ArrayList arrayList = (ArrayList)object;
        Map map2 = ner.rzk();
        for (Object e : arrayList) {
            Document document = (Document)e;
            int n = ((Number)document.get((Object)"resource_type")).intValue();
            int n2 = ((Number)document.get((Object)"kill_count")).intValue();
            map2.put(n, n2);
        }
        return map2;
    }

    public List abn(Map map2) {
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(this.aad(entry));
        }
        return arrayList;
    }

    private BsonDocument aad(Map.Entry entry) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(((Integer)entry.getKey()).intValue()));
        for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
            bsonDocument.append("skill", (BsonValue)new BsonDocument().append("type", (BsonValue)new BsonInt32(((Integer)entry2.getKey()).intValue())).append("amount", (BsonValue)new BsonInt32(((Integer)entry2.getValue()).intValue())));
        }
        return bsonDocument;
    }

    public Map adf(Object object) {
        ArrayList arrayList = (ArrayList)object;
        Map map2 = ner.rzk();
        for (Object e : arrayList) {
            Document document = (Document)e;
            int n = ((Number)document.get((Object)"resource_type")).intValue();
            Map map3 = ner.rzk();
            Document document2 = (Document)document.get((Object)"skill");
            int n2 = ((Number)document2.get((Object)"type")).intValue();
            int n3 = ((Number)document2.get((Object)"amount")).intValue();
            map3.put(n2, n3);
            map2.put(n, map3);
        }
        return map2;
    }

    public List aad(mcg[] mcgArray) {
        if (mcgArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mcg mcg2 : mcgArray) {
            arrayList.add(this.aaa(mcg2));
        }
        return arrayList;
    }

    private BsonDocument aaa(mcg mcg2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("quest_id", (BsonValue)new BsonInt32(mcg2.ajkl));
        bsonDocument.append("part_id", (BsonValue)new BsonInt32(mcg2.bjdc));
        return bsonDocument;
    }

    public mcg[] adg(Object object) {
        ArrayList arrayList = (ArrayList)object;
        mcg[] mcgArray = new mcg[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mcgArray[i] = this.aaq((Document)arrayList.get(i));
        }
        return mcgArray;
    }

    private mcg aaq(Document document) {
        mcg mcg2 = new mcg();
        mcg2.ajkl = ((Number)document.get((Object)"quest_id")).intValue();
        mcg2.bjdc = ((Number)document.get((Object)"part_id")).intValue();
        return mcg2;
    }

    public List aac(mbc[] mbcArray) {
        if (mbcArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mbc mbc2 : mbcArray) {
            arrayList.add(this.aaa(mbc2));
        }
        return arrayList;
    }

    private BsonDocument aaa(mbc mbc2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("quest_id", (BsonValue)new BsonInt32(mbc2.ajkl));
        bsonDocument.append("npc_name", (BsonValue)new BsonString(mbc2.kww));
        bsonDocument.append("sub_quest_part", (BsonValue)new BsonInt32(mbc2.bjar));
        bsonDocument.append("killed_resource_types", (BsonValue)new BsonArray(this.adh(mbc2.bjas)));
        bsonDocument.append("killed_counters", (BsonValue)new BsonArray(this.adh(mbc2.bjat)));
        bsonDocument.append("current_timer", (BsonValue)new BsonArray(this.adh(mbc2.ajlg)));
        return bsonDocument;
    }

    public mbc[] adh(Object object) {
        ArrayList arrayList = (ArrayList)object;
        mbc[] mbcArray = new mbc[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mbcArray[i] = this.aar((Document)arrayList.get(i));
        }
        return mbcArray;
    }

    private mbc aar(Document document) {
        mbc mbc2 = new mbc();
        mbc2.ajkl = ((Number)document.get((Object)"quest_id")).intValue();
        mbc2.kww = document.getString((Object)"npc_name");
        mbc2.bjar = ((Number)document.get((Object)"sub_quest_part")).intValue();
        mbc2.bjas = this.ado(document.get((Object)"killed_resource_types"));
        mbc2.bjat = this.ado(document.get((Object)"killed_counters"));
        mbc2.ajlg = this.ado(document.get((Object)"current_timer"));
        mbc2.ajlg = this.ado(document.get((Object)"current_timer"));
        return mbc2;
    }

    public List aad(bgw[] bgwArray) {
        if (bgwArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (bgw bgw2 : bgwArray) {
            arrayList.add(this.aaf(bgw2));
        }
        return arrayList;
    }

    public bgw[] adi(Object object) {
        ArrayList arrayList = (ArrayList)object;
        bgw[] bgwArray = new bgw[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            bgwArray[i] = this.aas((Document)arrayList.get(i));
        }
        return bgwArray;
    }

    private BsonDocument aaf(bgw bgw2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("id", (BsonValue)new BsonInt32(bgw2.ID));
        bsonDocument.append("text", (BsonValue)new BsonString(bgw2.gnq));
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(bgw2.ResourceType));
        if (bgw2.Position != null) {
            bsonDocument.append("position", (BsonValue)this.akt(bgw2.Position));
        }
        bsonDocument.append("user_notation", (BsonValue)new BsonBoolean(bgw2.gnr));
        return bsonDocument;
    }

    private bgw aas(Document document) {
        bgw bgw2 = new bgw();
        bgw2.ID = ((Number)document.get((Object)"id")).intValue();
        bgw2.gnq = document.getString((Object)"text");
        bgw2.ResourceType = ((Number)document.get((Object)"resource_type")).intValue();
        bgw2.Position = this.adl(document.get((Object)"position"));
        bgw2.gnr = document.getBoolean((Object)"user_notation");
        return bgw2;
    }

    public List aab(bil[] bilArray) {
        if (bilArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (bil bil2 : bilArray) {
            if (bil2 == null || bil2.dbz == null) continue;
            arrayList.add(this.aaa(bil2));
        }
        return arrayList;
    }

    public bil[] adj(Object object) {
        ArrayList arrayList = (ArrayList)object;
        bil[] bilArray = new bil[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            bilArray[i] = this.aat((Document)arrayList.get(i));
        }
        return bilArray;
    }

    private BsonDocument aaa(bil bil2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("nick", (BsonValue)new BsonString(bil2.deo == null ? "" : bil2.deo));
        bsonDocument.append("psoguid", (BsonValue)new BsonString(bil2.dbz.toString()));
        bsonDocument.append("types", (BsonValue)new BsonInt32(bil2.jrc));
        bsonDocument.append("reason", (BsonValue)new BsonString(bil2.fnw == null ? "" : bil2.fnw));
        return bsonDocument;
    }

    private bil aat(Document document) {
        bil bil2 = new bil();
        bil2.deo = document.getString((Object)"nick");
        bil2.dbz = SFGUID.fromString(document.getString((Object)"psoguid"));
        bil2.jrc = ((Number)document.get((Object)"types")).intValue();
        bil2.fnw = document.getString((Object)"reason");
        return bil2;
    }

    public List abc(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonString> arrayList = new ArrayList<BsonString>();
        for (SFGUID sFGUID : sFGUIDArray) {
            arrayList.add(new BsonString(sFGUID.toString()));
        }
        return arrayList;
    }

    public bpn[] adk(Object object) {
        ArrayList arrayList = (ArrayList)object;
        bpn[] bpnArray = new bpn[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            bpnArray[i] = this.aau((Document)arrayList.get(i));
        }
        return bpnArray;
    }

    public List aaa(bpn[] bpnArray) {
        if (bpnArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (bpn bpn2 : bpnArray) {
            arrayList.add(this.aaa(bpn2));
        }
        return arrayList;
    }

    private BsonDocument aaa(bpn bpn2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("clan_politics_types", (BsonValue)new BsonInt32(bpn2.max));
        bsonDocument.append("timestamp", (BsonValue)new BsonDouble(bpn2.azy));
        return bsonDocument;
    }

    private bpn aau(Document document) {
        bpn bpn2 = new bpn();
        bpn2.max = ((Number)document.get((Object)"clan_politics_types")).intValue();
        bpn2.azy = ((Number)document.get((Object)"timestamp")).doubleValue();
        return bpn2;
    }

    public List aaa(mbt[] mbtArray) {
        if (mbtArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mbt mbt2 : mbtArray) {
            arrayList.add(this.aac(mbt2));
        }
        return arrayList;
    }

    private BsonDocument aac(mbt mbt2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("challenge_type", (BsonValue)new BsonDouble((double)mbt2.bjcd));
        bsonDocument.append("challenge_id", (BsonValue)new BsonInt32(mbt2.lnp));
        bsonDocument.append("current_phase", (BsonValue)new BsonInt32(mbt2.bjce));
        bsonDocument.append("wager", (BsonValue)new BsonInt32(mbt2.loa));
        bsonDocument.append("additional_cost", (BsonValue)new BsonInt32(mbt2.lob));
        bsonDocument.append("number_of_attackers", (BsonValue)new BsonInt32(mbt2.ahhq));
        bsonDocument.append("power_points_gathered", (BsonValue)new BsonInt32(mbt2.lsd));
        if (mbt2.lso != null) {
            bsonDocument.append("siege_stone_resource_types", (BsonValue)new BsonArray(this.adh(mbt2.lso)));
        }
        bsonDocument.append("challenge_start_time_delta", (BsonValue)new BsonDouble(mbt2.lns));
        bsonDocument.append("challenge_phase_timer", (BsonValue)new BsonDouble(mbt2.lnu));
        bsonDocument.append("challenge_phase_additional_time", (BsonValue)new BsonDouble(mbt2.lnv));
        bsonDocument.append("siege_stone_placement_timer", (BsonValue)new BsonDouble(mbt2.lnw));
        bsonDocument.append("siege_stone_placement_additional_time", (BsonValue)new BsonDouble(mbt2.lnx));
        if (mbt2.lod != null) {
            bsonDocument.append("initiator_first_name", (BsonValue)new BsonString(mbt2.lod));
        }
        if (mbt2.loe != null) {
            bsonDocument.append("initiator_last_name", (BsonValue)new BsonString(mbt2.loe));
        }
        if (mbt2.loc != null) {
            bsonDocument.append("initiator_pso_guid", (BsonValue)new BsonString(mbt2.loc.toString()));
        }
        if (mbt2.lsq != null) {
            bsonDocument.append("siege_stone_names", (BsonValue)new BsonArray(this.acd(mbt2.lsq)));
        }
        if (mbt2.lof != null) {
            bsonDocument.append("defender_clan_guid", (BsonValue)new BsonString(mbt2.lof.toString()));
        }
        if (mbt2.lms != null) {
            bsonDocument.append("city_guid", (BsonValue)new BsonString(mbt2.lms.toString()));
        }
        if (mbt2.bjcf != null) {
            bsonDocument.append("removed_attackers", (BsonValue)new BsonArray(this.abc(mbt2.bjcf)));
        }
        if (mbt2.bjcg != null) {
            bsonDocument.append("removed_attacker_names", (BsonValue)new BsonArray(this.acd(mbt2.bjcg)));
        }
        if (mbt2.lsp != null) {
            bsonDocument.append("siege_stone_positions", (BsonValue)new BsonArray(this.aam(mbt2.lsp)));
        }
        bsonDocument.append("counter_challenge", (BsonValue)new BsonBoolean(mbt2.loy));
        bsonDocument.append("wager_lost", (BsonValue)new BsonInt32(mbt2.loz));
        bsonDocument.append("siege_stones_max_count", (BsonValue)new BsonInt32(mbt2.ahfb));
        if (mbt2.ahkf != null) {
            bsonDocument.append("siege_stone_placer_pso_guids", (BsonValue)new BsonArray(this.abc(mbt2.ahkf)));
        }
        if (mbt2.ahkg != null) {
            bsonDocument.append("siege_stone_placer_names", (BsonValue)new BsonArray(this.acd(mbt2.ahkg)));
        }
        bsonDocument.append("gold_cost", (BsonValue)new BsonInt32(mbt2.lpa));
        bsonDocument.append("city_walls_current_max", (BsonValue)new BsonInt32(mbt2.lom));
        return bsonDocument;
    }

    private List aam(SFVector3[] sFVector3Array) {
        if (sFVector3Array == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (SFVector3 sFVector3 : sFVector3Array) {
            arrayList.add(this.akt(sFVector3));
        }
        return arrayList;
    }

    private BsonDocument akt(SFVector3 sFVector3) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("x", (BsonValue)new BsonDouble((double)sFVector3.x));
        bsonDocument.append("y", (BsonValue)new BsonDouble((double)sFVector3.y));
        bsonDocument.append("z", (BsonValue)new BsonDouble((double)sFVector3.z));
        return bsonDocument;
    }

    private SFVector3 adl(Object object) {
        if (object == null) {
            return null;
        }
        Document document = (Document)object;
        SFVector3 sFVector3 = new SFVector3();
        double d = ((Number)document.get((Object)"x")).doubleValue();
        double d2 = ((Number)document.get((Object)"y")).doubleValue();
        double d3 = ((Number)document.get((Object)"z")).doubleValue();
        sFVector3.setX((float)d);
        sFVector3.setY((float)d2);
        sFVector3.setZ((float)d3);
        return sFVector3;
    }

    public List acd(String[] stringArray) {
        if (stringArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonString> arrayList = new ArrayList<BsonString>();
        for (String string : stringArray) {
            arrayList.add(new BsonString(string));
        }
        return arrayList;
    }

    public List adh(int[] nArray) {
        if (nArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonInt32> arrayList = new ArrayList<BsonInt32>();
        for (int n : nArray) {
            arrayList.add(new BsonInt32(n));
        }
        return arrayList;
    }

    public List aaa(double[] dArray) {
        if (dArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDouble> arrayList = new ArrayList<BsonDouble>();
        for (double d : dArray) {
            arrayList.add(new BsonDouble(d));
        }
        return arrayList;
    }

    public List aan(boolean[] blArray) {
        if (blArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonBoolean> arrayList = new ArrayList<BsonBoolean>();
        for (boolean bl : blArray) {
            arrayList.add(new BsonBoolean(bl));
        }
        return arrayList;
    }

    public double[] adm(Object object) {
        if (object == null) {
            return new double[0];
        }
        ArrayList arrayList = (ArrayList)object;
        double[] dArray = new double[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            dArray[i] = (Double)arrayList.get(i);
        }
        return dArray;
    }

    private List aan(float[] fArray) {
        if (fArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDouble> arrayList = new ArrayList<BsonDouble>();
        for (float f : fArray) {
            arrayList.add(new BsonDouble((double)f));
        }
        return arrayList;
    }

    private float[] adn(Object object) {
        if (object == null) {
            return new float[0];
        }
        ArrayList arrayList = (ArrayList)object;
        float[] fArray = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            double d = (Double)arrayList.get(i);
            fArray[i] = (float)d;
        }
        return fArray;
    }

    public int[] ado(Object object) {
        if (object == null) {
            return new int[0];
        }
        ArrayList arrayList = (ArrayList)object;
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            nArray[i] = (Integer)arrayList.get(i);
        }
        return nArray;
    }

    public boolean[] adp(Object object) {
        if (object == null) {
            return new boolean[0];
        }
        ArrayList arrayList = (ArrayList)object;
        boolean[] blArray = new boolean[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            blArray[i] = (Boolean)arrayList.get(i);
        }
        return blArray;
    }

    public SFGUID[] adq(Object object) {
        if (object == null) {
            return new SFGUID[0];
        }
        ArrayList arrayList = (ArrayList)object;
        SFGUID[] sFGUIDArray = new SFGUID[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            sFGUIDArray[i] = SFGUID.fromString((String)arrayList.get(i));
        }
        return sFGUIDArray;
    }

    public mbt[] adr(Object object) {
        if (object == null) {
            return new mbt[0];
        }
        ArrayList arrayList = (ArrayList)object;
        mbt[] mbtArray = new mbt[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mbtArray[i] = this.aav((Document)arrayList.get(i));
        }
        return mbtArray;
    }

    private mbt aav(Document document) {
        mbt mbt2 = new mbt();
        mbt2.bjcd = ((Number)document.get((Object)"challenge_type")).intValue();
        mbt2.lnp = ((Number)document.get((Object)"challenge_id")).intValue();
        mbt2.bjce = ((Number)document.get((Object)"current_phase")).intValue();
        mbt2.loa = ((Number)document.get((Object)"wager")).intValue();
        mbt2.lob = ((Number)document.get((Object)"additional_cost")).intValue();
        mbt2.ahhq = ((Number)document.get((Object)"number_of_attackers")).intValue();
        mbt2.lsd = ((Number)document.get((Object)"power_points_gathered")).intValue();
        if (document.containsKey((Object)"siege_stone_resource_types")) {
            mbt2.lso = this.ado(document.get((Object)"siege_stone_resource_types"));
        }
        mbt2.lns = ((Number)document.get((Object)"challenge_start_time_delta")).doubleValue();
        mbt2.lnu = ((Number)document.get((Object)"challenge_phase_timer")).doubleValue();
        mbt2.lnv = ((Number)document.get((Object)"challenge_phase_additional_time")).doubleValue();
        mbt2.lnw = ((Number)document.get((Object)"siege_stone_placement_timer")).doubleValue();
        if (document.containsKey((Object)"siege_stone_placement_additional_timer")) {
            mbt2.lnx = ((Number)document.get((Object)"siege_stone_placement_additional_timer")).doubleValue();
        }
        mbt2.lod = document.getString((Object)"initiator_first_name");
        mbt2.loe = document.getString((Object)"initiator_last_name");
        if (document.containsKey((Object)"siege_stone_names")) {
            mbt2.lsq = this.adt(document.get((Object)"siege_stone_names"));
        }
        if (document.containsKey((Object)"initiator_pso_guid")) {
            mbt2.loc = this.buo(document.getString((Object)"initiator_pso_guid"));
        }
        if (document.containsKey((Object)"defender_clan_guid")) {
            mbt2.lof = this.buo(document.getString((Object)"defender_clan_guid"));
        }
        if (document.containsKey((Object)"city_guid")) {
            mbt2.lms = this.buo(document.getString((Object)"city_guid"));
        }
        if (document.containsKey((Object)"removed_attackers")) {
            mbt2.bjcf = this.adq(document.get((Object)"removed_attackers"));
        }
        if (document.containsKey((Object)"removed_attacker_names")) {
            mbt2.bjcg = this.adt(document.get((Object)"removed_attacker_names"));
        }
        if (document.containsKey((Object)"siege_stone_positions")) {
            mbt2.lsp = this.ads(document.get((Object)"siege_stone_positions"));
        }
        mbt2.loy = document.getBoolean((Object)"counter_challenge");
        mbt2.loz = ((Number)document.get((Object)"wager_lost")).intValue();
        mbt2.ahfb = ((Number)document.get((Object)"siege_stones_max_count")).intValue();
        if (document.containsKey((Object)"siege_stone_placer_pso_guids")) {
            mbt2.ahkf = this.adq(document.get((Object)"siege_stone_placer_pso_guids"));
        }
        if (document.containsKey((Object)"siege_stone_placer_names")) {
            mbt2.ahkg = this.adt(document.get((Object)"siege_stone_placer_names"));
        }
        mbt2.lpa = ((Number)document.get((Object)"gold_cost")).intValue();
        mbt2.lom = ((Number)document.get((Object)"city_walls_current_max")).intValue();
        return mbt2;
    }

    private SFVector3[] ads(Object object) {
        if (object == null) {
            return new SFVector3[0];
        }
        ArrayList arrayList = (ArrayList)object;
        SFVector3[] sFVector3Array = new SFVector3[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            sFVector3Array[i] = this.adl(arrayList.get(i));
        }
        return sFVector3Array;
    }

    public String[] adt(Object object) {
        if (object == null) {
            return new String[0];
        }
        ArrayList arrayList = (ArrayList)object;
        String[] stringArray = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            stringArray[i] = (String)arrayList.get(i);
        }
        return stringArray;
    }

    public SFGUID buo(String string) {
        return SFGUID.fromString(string);
    }

    public BsonDocument aaa(mcc mcc2, Map map2) {
        if (mcc2 == null) {
            return null;
        }
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_type", (BsonValue)new BsonString(mcc2.bjcx));
        bsonDocument.append("item_grade", (BsonValue)new BsonInt32(mcc2.hij));
        bsonDocument.append("durability", (BsonValue)new BsonDouble((double)mcc2.hik));
        if (mcc2.ont != null && !mcc2.ont.equals("")) {
            bsonDocument.append("maker", (BsonValue)new BsonString(mcc2.ont));
        }
        if (mcc2.onu != null) {
            bsonDocument.append("container_label_name", (BsonValue)new BsonString(mcc2.onu));
        }
        bsonDocument.append("persistent_id", (BsonValue)new BsonInt32(mcc2.gpd));
        bsonDocument.append("quantity", (BsonValue)new BsonInt32(mcc2.gjm));
        if (mcc2.gpe >= 0) {
            bsonDocument.append("layer_slot_number", (BsonValue)new BsonInt32(mcc2.gpe));
        }
        if (mcc2.bjcy >= 0) {
            bsonDocument.append("rune_book_slot_position", (BsonValue)new BsonInt32(mcc2.bjcy));
        }
        bsonDocument.append("sheathed", (BsonValue)new BsonBoolean(mcc2.gph));
        bsonDocument.append("item_guid", (BsonValue)new BsonString(mcc2.ili.toString()));
        if (map2 != null && !mcc2.bjcx.contains("container")) {
            int n = mcc2.gjm;
            Integer n2 = (Integer)map2.get(mcc2.bjcx);
            if (n2 != null) {
                n += n2.intValue();
            }
            map2.put(mcc2.bjcx, n);
        }
        if (mcc2.bjda != null) {
            ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
            for (mcc object : mcc2.bjda) {
                arrayList.add(this.aaa(object, map2));
            }
            bsonDocument.append("child_items", (BsonValue)new BsonArray(arrayList));
        }
        if (mcc2.caq != null) {
            ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
            for (afm afm2 : mcc2.caq) {
                arrayList.add(this.aam(afm2));
            }
            bsonDocument.append("attributes", (BsonValue)new BsonArray(arrayList));
        }
        return bsonDocument;
    }

    public mcc aaw(Document document) {
        int n;
        afm[] afmArray;
        afm[] afmArray2;
        Object object;
        if (document == null) {
            return null;
        }
        mcc mcc2 = new mcc();
        mcc2.bjcx = document.getString((Object)"resource_type");
        if (document.containsKey((Object)"item_grade")) {
            mcc2.hij = ((Number)document.get((Object)"item_grade")).intValue();
        }
        if (document.containsKey((Object)"maker")) {
            mcc2.ont = document.getString((Object)"maker");
        }
        if (document.containsKey((Object)"container_label_name")) {
            mcc2.onu = document.getString((Object)"container_label_name");
        }
        boolean bl = false;
        if (document.containsKey((Object)"durability")) {
            bl = true;
            mcc2.hik = ((Number)document.get((Object)"durability")).floatValue();
        }
        mcc2.gpd = ((Number)document.get((Object)"persistent_id")).intValue();
        mcc2.gjm = ((Number)document.get((Object)"quantity")).intValue();
        int n2 = -1;
        if (document.containsKey((Object)"layer_slot_number")) {
            n2 = ((Number)document.get((Object)"layer_slot_number")).intValue();
        }
        mcc2.gpe = n2;
        mcc2.gph = document.getBoolean((Object)"sheathed");
        mcc2.ili = SFGUID.fromString(document.getString((Object)"item_guid"));
        if (document.containsKey((Object)"child_items")) {
            object = (ArrayList)document.get((Object)"child_items");
            mcc[] mccArray = new mcc[((ArrayList)object).size()];
            for (int i = 0; i < ((ArrayList)object).size(); ++i) {
                mccArray[i] = this.aaw((Document)((ArrayList)object).get(i));
            }
            mcc2.bjda = mccArray;
        }
        object = ner.rzk();
        int n3 = SFResourceConstants.aql(mcc2.bjcx);
        Integer n4 = (Integer)SFGamelogicInfo.scg().get(n3);
        boolean bl2 = n4 != null;
        boolean bl3 = false;
        if (document.containsKey((Object)"attributes")) {
            afmArray2 = (afm[])document.get((Object)"attributes");
            afmArray = new afm[afmArray2.size()];
            for (n = 0; n < afmArray2.size(); ++n) {
                afmArray[n] = this.aax((Document)afmArray2.get(n));
                if (afmArray[n] == null) {
                    this.aah((Document)afmArray2.get(n), "inventory item");
                    continue;
                }
                object.put(afmArray[n].getType(), afmArray[n]);
                afm afm2 = afmArray[n];
                if (afm2.getType() == 1232) {
                    bl = true;
                    mcc2.hik = ((afu)afmArray[n]).aom();
                    continue;
                }
                if (afm2.getType() == 1360) {
                    bl3 = true;
                    mcc2.ont = ((agi)afmArray[n]).aqc();
                    continue;
                }
                if (afm2.getType() != 10368) continue;
                mcc2.onu = ((agi)afm2).aqc();
            }
        }
        if (document.containsKey((Object)"enchant_attributes")) {
            afmArray2 = (ArrayList)document.get((Object)"enchant_attributes");
            afmArray = new afm[afmArray2.size()];
            for (n = 0; n < afmArray2.size(); ++n) {
                afmArray[n] = this.aax((Document)afmArray2.get(n));
                if (afmArray[n] == null) {
                    this.aah((Document)afmArray2.get(n), "enchant");
                    continue;
                }
                if (object.containsKey(afmArray[n].getType())) continue;
                object.put(afmArray[n].getType(), afmArray[n]);
            }
        }
        if (!bl && SFResourceConstants.brj(n3)) {
            mcc2.hik = 1000.0f;
        }
        if (!object.isEmpty()) {
            afmArray2 = new afm[object.size()];
            afmArray2 = object.values().toArray(afmArray2);
            mcc2.caq = afmArray2;
        }
        return mcc2;
    }

    public List aab(mcc[] mccArray) {
        if (mccArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mcc mcc2 : mccArray) {
            arrayList.add(this.aaa(mcc2, null));
        }
        return arrayList;
    }

    public mcc[] adu(Object object) {
        if (object == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList)object;
        mcc[] mccArray = new mcc[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mccArray[i] = this.aaw((Document)arrayList.get(i));
        }
        return mccArray;
    }

    private void aah(Document document, String string) {
        Object object = document == null ? null : document.get((Object)"type");
        nhv.aav(5, "SFMongoHelper", "dropping a saved " + string + " attribute of unknown type " + String.valueOf(object) + " - the attribute id is no longer registered in SFAttributeTypes, so nothing could read it anyway");
    }

    private afm aax(Document document) {
        afm afm2 = null;
        int n = ((Number)document.get((Object)"type")).intValue();
        switch (SFAttributeTypes.adw(n)) {
            case 0: {
                afm2 = new afs();
                break;
            }
            case 1: {
                afm2 = new aft();
                break;
            }
            case 2: {
                afm2 = new afu();
                break;
            }
            case 3: {
                afm2 = new afx();
                break;
            }
            case 4: {
                afm2 = new afw();
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                afm2 = new agj();
                break;
            }
            case 7: {
                afm2 = new agi();
                break;
            }
            case 8: {
                afm2 = new SFRuneBookPositions();
            }
        }
        String string = document.getString((Object)"value");
        if (afm2 == null) {
            return null;
        }
        afm2.setType(n);
        if (!afm2.acd(string)) {
            nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Data attribute '" + string + "' is invalid for attribute type " + n + " Class " + afm2.getClass().getSimpleName());
            return null;
        }
        return afm2;
    }

    private BsonDocument aam(afm afm2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("type", (BsonValue)new BsonInt32(afm2.getType()));
        bsonDocument.append("value", (BsonValue)new BsonString(afm2.ang()));
        return bsonDocument;
    }

    public List aac(mbf[] mbfArray) {
        if (mbfArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonString> arrayList = new ArrayList<BsonString>();
        for (mbf mbf2 : mbfArray) {
            if (mbf2.bjbm == null) continue;
            arrayList.add(new BsonString(mbf2.bjbm));
        }
        return arrayList;
    }

    public mbf[] adv(Object object) {
        ArrayList arrayList = (ArrayList)object;
        mbf[] mbfArray = new mbf[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mbfArray[i] = new mbf((String)arrayList.get(i));
        }
        return mbfArray;
    }

    public List aal(afm[] afmArray) {
        if (afmArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (afm afm2 : afmArray) {
            arrayList.add(this.aam(afm2));
        }
        return arrayList;
    }

    public afm[] adw(Object object) {
        if (object == null) {
            return new afm[0];
        }
        ArrayList arrayList = (ArrayList)object;
        ArrayList<afm> arrayList2 = new ArrayList<afm>(arrayList.size());
        for (int i = 0; i < arrayList.size(); ++i) {
            afm afm2 = this.aax((Document)arrayList.get(i));
            if (afm2 == null) {
                this.aah((Document)arrayList.get(i), "object");
                continue;
            }
            arrayList2.add(afm2);
        }
        return arrayList2.toArray(new afm[arrayList2.size()]);
    }

    public List aab(mbh[] mbhArray) {
        if (mbhArray == null || mbhArray.length == 0) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mbh mbh2 : mbhArray) {
            arrayList.add(this.aaa(mbh2));
        }
        return arrayList;
    }

    private BsonDocument aaa(mbh mbh2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("skill_type", (BsonValue)new BsonInt32(mbh2.wxh));
        bsonDocument.append("crafting_tier", (BsonValue)new BsonInt32(mbh2.wxi));
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(mbh2.ggx));
        bsonDocument.append("durability", (BsonValue)new BsonDouble((double)mbh2.wxk));
        bsonDocument.append("xp_per_dura", (BsonValue)new BsonDouble((double)mbh2.wxj));
        return bsonDocument;
    }

    private mbh aay(Document document) {
        mbh mbh2 = new mbh();
        if (document.containsKey((Object)"durability")) {
            mbh2.wxk = ((Number)document.get((Object)"durability")).floatValue();
        }
        if (document.containsKey((Object)"xp_per_dura")) {
            mbh2.wxj = ((Number)document.get((Object)"xp_per_dura")).floatValue();
        }
        if (document.containsKey((Object)"crafting_tier")) {
            mbh2.wxi = ((Number)document.get((Object)"crafting_tier")).intValue();
        }
        if (document.containsKey((Object)"resource_type")) {
            mbh2.ggx = ((Number)document.get((Object)"resource_type")).intValue();
        }
        if (document.containsKey((Object)"skill_type")) {
            mbh2.wxh = ((Number)document.get((Object)"skill_type")).intValue();
        }
        return mbh2;
    }

    public BsonDocument aac(mbi mbi2) {
        BsonDocument bsonDocument = new BsonDocument();
        if (mbi2 == null) {
            bsonDocument.append("skill_types", (BsonValue)new BsonArray(this.adh(new int[0])));
            bsonDocument.append("skill_levels", (BsonValue)new BsonArray(this.aan(new float[0])));
            return bsonDocument;
        }
        bsonDocument.append("skill_types", (BsonValue)new BsonArray(this.adh(mbi2.xqc)));
        bsonDocument.append("skill_levels", (BsonValue)new BsonArray(this.aan(mbi2.bjbo)));
        return bsonDocument;
    }

    public mbh[] adx(Object object) {
        if (object == null) {
            return new mbh[0];
        }
        ArrayList arrayList = (ArrayList)object;
        mbh[] mbhArray = new mbh[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mbhArray[i] = this.aay((Document)arrayList.get(i));
        }
        return mbhArray;
    }

    public mbi aaz(Document document) {
        mbi mbi2 = new mbi();
        if (document == null) {
            mbi2.bjbo = new float[0];
            mbi2.xqc = new int[0];
            return mbi2;
        }
        if (document.containsKey((Object)"skill_types")) {
            mbi2.xqc = this.ado(document.get((Object)"skill_types"));
        }
        if (document.containsKey((Object)"skill_levels")) {
            mbi2.bjbo = this.adn(document.get((Object)"skill_levels"));
        }
        return mbi2;
    }

    public String acp(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA.toString();
    }

    public SFColorRGBA bup(String string) {
        return SFColorRGBA.fromString(string);
    }

    public czy aba(Document document) {
        czy czy2 = new czy();
        czy2.fid = SFGUID.fromString(document.getString((Object)"persistence_guid"));
        czy2.FileName = document.getString((Object)"filename");
        if (document.containsKey((Object)"house_persistence")) {
            czy2.tad = this.ady(document.get((Object)"house_persistence"));
        }
        if (document.containsKey((Object)"control_point_persistence")) {
            czy2.tac = this.abb((Document)document.get((Object)"control_point_persistence"));
        }
        return czy2;
    }

    public BsonDocument aad(czy czy2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("persistence_guid", (BsonValue)new BsonString(czy2.fid.toString()));
        bsonDocument.append("filename", (BsonValue)new BsonString(czy2.FileName));
        if (czy2.tad != null) {
            bsonDocument.append("house_persistence", (BsonValue)new BsonArray(this.aaa(czy2.tad)));
        }
        if (czy2.tac != null) {
            bsonDocument.append("control_point_persistence", (BsonValue)this.aad(czy2.tac));
        }
        return bsonDocument;
    }

    private csi abb(Document document) {
        csi csi2 = new csi();
        if (document.containsKey((Object)"clan_owner_guid")) {
            csi2.ngk = SFGUID.fromString(document.getString((Object)"clan_owner_guid"));
        }
        if (document.containsKey((Object)"conquer_time_ms")) {
            csi2.qzy = ((Number)document.get((Object)"conquer_time_ms")).longValue();
        }
        if (document.containsKey((Object)"last_tax_payment_ms")) {
            csi2.qzz = ((Number)document.get((Object)"last_tax_payment_ms")).longValue();
        }
        if (document.containsKey((Object)"owning_pso_guids")) {
            csi2.raa = this.adq(document.get((Object)"owning_pso_guids"));
        }
        if (document.containsKey((Object)"owning_player_names")) {
            csi2.rab = this.adt(document.get((Object)"owning_player_names"));
        }
        return csi2;
    }

    private BsonDocument aad(csi csi2) {
        BsonDocument bsonDocument = new BsonDocument();
        if (csi2.ngk != null) {
            bsonDocument.append("clan_owner_guid", (BsonValue)new BsonString(csi2.ngk.toString()));
        }
        if (csi2.qzy > -1L) {
            bsonDocument.append("conquer_time_ms", (BsonValue)new BsonInt64(csi2.qzy));
        }
        if (csi2.qzz > -1L) {
            bsonDocument.append("last_tax_payment_ms", (BsonValue)new BsonInt64(csi2.qzz));
        }
        if (csi2.raa != null) {
            bsonDocument.append("owning_pso_guids", (BsonValue)new BsonArray(this.abc(csi2.raa)));
        }
        if (csi2.rab != null) {
            bsonDocument.append("owning_player_names", (BsonValue)new BsonArray(this.acd(csi2.rab)));
        }
        return bsonDocument;
    }

    private cvt[] ady(Object object) {
        ArrayList arrayList = (ArrayList)object;
        cvt[] cvtArray = new cvt[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            cvtArray[i] = this.abc((Document)arrayList.get(i));
        }
        return cvtArray;
    }

    private List aaa(cvt[] cvtArray) {
        if (cvtArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (cvt cvt2 : cvtArray) {
            arrayList.add(this.aac(cvt2));
        }
        return arrayList;
    }

    private cvt abc(Document document) {
        cvt cvt2 = new cvt();
        if (document.containsKey((Object)"house_owner_guid")) {
            cvt2.rwx = SFGUID.fromString(document.getString((Object)"house_owner_guid"));
        }
        if (document.containsKey((Object)"tenants_guids")) {
            cvt2.rwy = this.adq(document.get((Object)"tenants_guids"));
        }
        if (document.containsKey((Object)"access_to_bank")) {
            cvt2.rxd = this.adz(document.get((Object)"access_to_bank"));
        }
        if (document.containsKey((Object)"house_file_guid")) {
            cvt2.rwz = SFGUID.fromString(document.getString((Object)"house_file_guid"));
        }
        if (document.containsKey((Object)"installed_upgrades")) {
            cvt2.rxa = this.ado(document.get((Object)"installed_upgrades"));
        }
        if (document.containsKey((Object)"last_tax_payment_ms")) {
            cvt2.qzz = ((Number)document.get((Object)"last_tax_payment_ms")).longValue();
        }
        if (document.containsKey((Object)"owned_vendor")) {
            cvt2.rxb = this.abd((Document)document.get((Object)"owned_vendor"));
        }
        if (document.containsKey((Object)"local_storage_object_persistence_index")) {
            cvt2.rxc = ((Number)document.get((Object)"local_storage_object_persistence_index")).intValue();
        }
        return cvt2;
    }

    private BsonDocument aac(cvt cvt2) {
        BsonDocument bsonDocument = new BsonDocument();
        if (cvt2.rwx != null) {
            bsonDocument.append("house_owner_guid", (BsonValue)new BsonString(cvt2.rwx.toString()));
        }
        if (cvt2.rwy != null) {
            bsonDocument.append("tenants_guids", (BsonValue)new BsonArray(this.abc(cvt2.rwy)));
        }
        if (cvt2.rxd != null) {
            bsonDocument.append("access_to_bank", (BsonValue)new BsonArray(this.aao(cvt2.rxd)));
        }
        if (cvt2.rwz != null) {
            bsonDocument.append("house_file_guid", (BsonValue)new BsonString(cvt2.rwz.toString()));
        }
        if (cvt2.rxa != null) {
            bsonDocument.append("installed_upgrades", (BsonValue)new BsonArray(this.adh(cvt2.rxa)));
        }
        bsonDocument.append("last_tax_payment_ms", (BsonValue)new BsonInt64(cvt2.qzz));
        if (cvt2.rxb != null) {
            bsonDocument.append("owned_vendor", (BsonValue)this.aaf(cvt2.rxb));
        }
        bsonDocument.append("local_storage_object_persistence_index", (BsonValue)new BsonInt32(cvt2.rxc));
        return bsonDocument;
    }

    private boolean[] adz(Object object) {
        ArrayList arrayList = (ArrayList)object;
        boolean[] blArray = new boolean[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            blArray[i] = (Boolean)arrayList.get(i);
        }
        return blArray;
    }

    private List aao(boolean[] blArray) {
        if (blArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonBoolean> arrayList = new ArrayList<BsonBoolean>();
        for (boolean bl : blArray) {
            arrayList.add(new BsonBoolean(bl));
        }
        return arrayList;
    }

    private mcf abd(Document document) {
        mcf mcf2 = new mcf();
        mcf2.zhb = ((Number)document.get((Object)"gold")).intValue();
        mcf2.zhc = this.adt(document.get((Object)"category_names"));
        mcf2.aifm = this.aeb(document.get((Object)"items"));
        mcf2.aifn = this.aea(document.get((Object)"resource_prices"));
        return mcf2;
    }

    private BsonDocument aaf(mcf mcf2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("gold", (BsonValue)new BsonInt32(mcf2.zhb));
        bsonDocument.append("category_names", (BsonValue)new BsonArray(this.acd(mcf2.zhc)));
        bsonDocument.append("items", (BsonValue)new BsonArray(this.aaa(mcf2.aifm)));
        bsonDocument.append("resource_prices", (BsonValue)new BsonArray(this.aaa(mcf2.aifn)));
        return bsonDocument;
    }

    private duh[] aea(Object object) {
        ArrayList arrayList = (ArrayList)object;
        duh[] duhArray = new duh[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            duhArray[i] = this.abe((Document)arrayList.get(i));
        }
        return duhArray;
    }

    private List aaa(duh[] duhArray) {
        if (duhArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (duh duh2 : duhArray) {
            arrayList.add(this.aaa(duh2));
        }
        return arrayList;
    }

    private duh abe(Document document) {
        String string = document.getString((Object)"resource_name");
        int n = ((Number)document.get((Object)"price_in_tenths")).intValue();
        return new duh(string, n);
    }

    private BsonDocument aaa(duh duh2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_name", (BsonValue)new BsonString(duh2.zhl));
        bsonDocument.append("price_in_tenths", (BsonValue)new BsonInt32(duh2.zhm));
        return bsonDocument;
    }

    private duf[] aeb(Object object) {
        ArrayList arrayList = (ArrayList)object;
        duf[] dufArray = new duf[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            dufArray[i] = this.abf((Document)arrayList.get(i));
        }
        return dufArray;
    }

    private List aaa(duf[] dufArray) {
        if (dufArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (duf duf2 : dufArray) {
            arrayList.add(this.aai(duf2));
        }
        return arrayList;
    }

    private duf abf(Document document) {
        int n = ((Number)document.get((Object)"resource_type")).intValue();
        afm[] afmArray = this.adw(document.get((Object)"attributes"));
        int n2 = ((Number)document.get((Object)"quantity")).intValue();
        dug dug2 = this.abg((Document)document.get((Object)"location"));
        int n3 = ((Number)document.get((Object)"price_in_tenths")).intValue();
        return new duf(n, afmArray, n2, dug2, n3);
    }

    private BsonDocument aai(duf duf2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_name", (BsonValue)new BsonString(duf2.getResourceName()));
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(duf2.getResourceType()));
        bsonDocument.append("attributes", (BsonValue)new BsonArray(this.aal(duf2.bpj())));
        bsonDocument.append("quantity", (BsonValue)new BsonInt32(duf2.byd()));
        bsonDocument.append("location", (BsonValue)this.aag(duf2.jok()));
        bsonDocument.append("price_in_tenths", (BsonValue)new BsonInt32(duf2.jol()));
        return bsonDocument;
    }

    private dug abg(Document document) {
        int n = ((Number)document.get((Object)"category")).intValue();
        int n2 = ((Number)document.get((Object)"slot")).intValue();
        return new dug(n, n2);
    }

    private BsonDocument aag(dug dug2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("category", (BsonValue)new BsonInt32(dug2.zhi));
        bsonDocument.append("slot", (BsonValue)new BsonInt32(dug2.zhj));
        return bsonDocument;
    }

    public BsonDocument aab(bvr bvr2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("persistence_guid", (BsonValue)new BsonString(bvr2.fid.toString()));
        bsonDocument.append("filename", (BsonValue)new BsonString(bvr2.FileName));
        if (bvr2.ngj != null) {
            bsonDocument.append("clan_owner_name", (BsonValue)new BsonString(bvr2.ngj));
        }
        if (bvr2.ngk != null) {
            bsonDocument.append("clan_owner_guid", (BsonValue)new BsonString(bvr2.ngk.toString()));
        }
        bsonDocument.append("invulnerable_count_down_timer", (BsonValue)new BsonDouble(bvr2.ngb));
        bsonDocument.append("last_capture_time", (BsonValue)new BsonInt64(bvr2.ngl));
        bsonDocument.append("attribute_type", (BsonValue)new BsonInt32(bvr2.ngm));
        bsonDocument.append("attribute_value", (BsonValue)new BsonDouble((double)bvr2.ngn));
        return bsonDocument;
    }

    public bvr abh(Document document) {
        bvr bvr2 = new bvr();
        bvr2.fid = SFGUID.fromString(document.getString((Object)"persistence_guid"));
        bvr2.FileName = document.getString((Object)"filename");
        if (document.containsKey((Object)"clan_owner_name")) {
            bvr2.ngj = document.getString((Object)"clan_owner_name");
        }
        if (document.containsKey((Object)"clan_owner_guid")) {
            bvr2.ngk = SFGUID.fromString(document.getString((Object)"clan_owner_guid"));
        }
        if (document.containsKey((Object)"invulnerable_count_down_timer")) {
            bvr2.ngb = ((Number)document.get((Object)"invulnerable_count_down_timer")).doubleValue();
        }
        if (document.containsKey((Object)"last_capture_time")) {
            bvr2.ngl = ((Number)document.get((Object)"last_capture_time")).longValue();
        }
        if (document.containsKey((Object)"attribute_type")) {
            bvr2.ngm = ((Number)document.get((Object)"attribute_type")).intValue();
        }
        if (document.containsKey((Object)"attribute_value")) {
            bvr2.ngn = ((Number)document.get((Object)"attribute_value")).floatValue();
        }
        return bvr2;
    }

    public mcm[] aec(Object object) {
        ArrayList arrayList = (ArrayList)object;
        mcm[] mcmArray = new mcm[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mcmArray[i] = this.abi((Document)arrayList.get(i));
        }
        return mcmArray;
    }

    public List aaa(mcm[] mcmArray) {
        if (mcmArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mcm mcm2 : mcmArray) {
            arrayList.add(this.aaa(mcm2));
        }
        return arrayList;
    }

    private mcm abi(Document document) {
        mcm mcm2 = new mcm();
        mcm2.ResourceType = ((Number)document.get((Object)"resource_type")).intValue();
        mcm2.jhb = ((Number)document.get((Object)"health")).floatValue();
        mcm2.MaxHealth = ((Number)document.get((Object)"max_health")).floatValue();
        if (document.containsKey((Object)"maker")) {
            mcm2.ont = document.getString((Object)"maker");
        }
        if (document.containsKey((Object)"position")) {
            mcm2.Position = this.adl(document.get((Object)"position"));
        }
        if (document.containsKey((Object)"rotation")) {
            mcm2.Rotation = nir.brx(document.getString((Object)"rotation"));
        }
        if (document.containsKey((Object)"last_owner_guid")) {
            mcm2.bjdh = SFGUID.fromString(document.getString((Object)"last_owner_guid"));
        }
        return mcm2;
    }

    private BsonDocument aaa(mcm mcm2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(mcm2.ResourceType));
        bsonDocument.append("health", (BsonValue)new BsonDouble((double)mcm2.jhb));
        bsonDocument.append("max_health", (BsonValue)new BsonDouble((double)mcm2.MaxHealth));
        if (mcm2.ont != null) {
            bsonDocument.append("maker", (BsonValue)new BsonString(mcm2.ont));
        }
        if (mcm2.Position != null) {
            bsonDocument.append("position", (BsonValue)this.akt(mcm2.Position));
        }
        if (mcm2.Rotation != null) {
            bsonDocument.append("rotation", (BsonValue)new BsonString(mcm2.Rotation.toString()));
        }
        if (mcm2.bjdh != null) {
            bsonDocument.append("last_owner_guid", (BsonValue)new BsonString(mcm2.bjdh.toString()));
        }
        return bsonDocument;
    }

    public mci[] aed(Object object) {
        ArrayList arrayList = (ArrayList)object;
        mci[] mciArray = new mci[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            mciArray[i] = this.abj((Document)arrayList.get(i));
        }
        return mciArray;
    }

    public List aab(mci[] mciArray) {
        if (mciArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (mci mci2 : mciArray) {
            arrayList.add(this.aaa(mci2));
        }
        return arrayList;
    }

    private mci abj(Document document) {
        mci mci2 = new mci();
        mci2.SkillType = ((Number)document.get((Object)"skill_type")).intValue();
        mci2.bjdd = this.ado(document.get((Object)"extension_ordinals"));
        return mci2;
    }

    private BsonDocument aaa(mci mci2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("skill_type", (BsonValue)new BsonInt32(mci2.SkillType));
        bsonDocument.append("extension_ordinals", (BsonValue)new BsonArray(this.adh(mci2.bjdd)));
        return bsonDocument;
    }

    public mcl abk(Document document) {
        mcl mcl2 = new mcl();
        mcl2.aeo(document.getString((Object)"bind_stone_name"));
        mcl2.ajy(((Number)document.get((Object)"bind_stone_type")).intValue());
        if (document.containsKey((Object)"current_bind_stone_guid")) {
            mcl2.ahu(SFGUID.fromString(document.getString((Object)"current_bind_stone_guid")));
        }
        if (document.containsKey((Object)"current_camp_position")) {
            mcl2.abi(this.adl(document.get((Object)"current_camp_position")));
        }
        mcl2.abh(this.adl(document.get((Object)"current_spawn_position")));
        mcl2.aeq(document.getBoolean((Object)"campsite"));
        mcl2.aep(document.getBoolean((Object)"under_water_bind_stone"));
        return mcl2;
    }

    public BsonDocument aab(mcl mcl2) {
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("bind_stone_name", (BsonValue)new BsonString(mcl2.bvv()));
        bsonDocument.append("bind_stone_type", (BsonValue)new BsonInt32(mcl2.bvu()));
        if (mcl2.bvx() != null) {
            bsonDocument.append("current_bind_stone_guid", (BsonValue)new BsonString(mcl2.bvx().toString()));
        }
        if (mcl2.bvz() != null) {
            bsonDocument.append("current_camp_position", (BsonValue)this.akt(mcl2.bvz()));
        }
        if (mcl2.bvy() != null) {
            bsonDocument.append("current_spawn_position", (BsonValue)this.akt(mcl2.bvy()));
        }
        bsonDocument.append("campsite", (BsonValue)new BsonBoolean(mcl2.bwc()));
        bsonDocument.append("under_water_bind_stone", (BsonValue)new BsonBoolean(mcl2.bwb()));
        return bsonDocument;
    }

    public BsonDocument aaa(mbp mbp2) {
        bml bml2;
        BsonDocument bsonDocument = new BsonDocument();
        if (mbp2 != null && (bml2 = mbp2.qsk()) != null) {
            nhv.aav(5, "SFPersistenceMongoHelper", "writeCityInfo() loaded.getNextMaintenancePaymentDue(): " + bml2.dzw());
            bsonDocument.append("city_name", (BsonValue)new BsonString(bml2.dxa()));
            bsonDocument.append("city_position", (BsonValue)this.akt(bml2.dxc()));
            bsonDocument.append("city_radius", (BsonValue)new BsonDouble((double)bml2.dxb()));
            bsonDocument.append("power_level", (BsonValue)new BsonInt32(bml2.dxg()));
            bsonDocument.append("city_type", (BsonValue)new BsonInt32(bml2.dzz()));
            bsonDocument.append("city_elements", (BsonValue)new BsonArray(this.aaa(mbp2.qsm())));
            bsonDocument.append("lawless_city", (BsonValue)new BsonBoolean(bml2.dzv()));
            bsonDocument.append("last_lawless_change", (BsonValue)new BsonInt64(bml2.dxe()));
            bsonDocument.append("next_maintenance_payment", (BsonValue)new BsonDouble(bml2.dzw()));
        }
        return bsonDocument;
    }

    public bml aee(Object object) {
        Document document = (Document)object;
        bml bml2 = new bml();
        bml2.ajn(document.getString((Object)"city_file_name"));
        bml2.aev(document.getString((Object)"city_name"));
        bml2.abs(this.adl(document.get((Object)"city_position")));
        bml2.abo(((Number)document.get((Object)"city_radius")).floatValue());
        bml2.atu(((Number)document.get((Object)"power_level")).intValue());
        bml2.aug(((Number)document.get((Object)"city_type")).intValue());
        bml2.abk(this.aef(document.get((Object)"city_elements")));
        if (document.containsKey((Object)"lawless_city")) {
            bml2.aht(document.getBoolean((Object)"lawless_city"));
        }
        if (document.containsKey((Object)"last_lawless_change")) {
            bml2.aat(((Number)document.get((Object)"last_lawless_change")).longValue());
        }
        if (document.containsKey((Object)"next_maintenance_payment")) {
            bml2.acu(((Number)document.get((Object)"next_maintenance_payment")).doubleValue());
        }
        return bml2;
    }

    private List aaa(mbn[] mbnArray) {
        if (mbnArray == null) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>();
        for (int i = 0; i < mbnArray.length; ++i) {
            arrayList.add(this.aaa(mbnArray[i]));
        }
        return arrayList;
    }

    private List aef(Object object) {
        ArrayList arrayList = (ArrayList)object;
        ArrayList<bmk> arrayList2 = new ArrayList<bmk>();
        for (Object e : arrayList) {
            arrayList2.add(this.aeg(e));
        }
        return arrayList2;
    }

    private BsonDocument aaa(mbn mbn2) {
        BsonDocument bsonDocument = new BsonDocument();
        bmk bmk2 = mbn2.qsj();
        bsonDocument.append("element_guid", (BsonValue)new BsonString(bmk2.dzm().toString()));
        bsonDocument.append("element_resource_type_name", (BsonValue)new BsonString(bmk2.dyy()));
        bsonDocument.append("element_resource_type", (BsonValue)new BsonInt32(bmk2.dyx()));
        bsonDocument.append("max_level", (BsonValue)new BsonInt32(bmk2.dya()));
        bsonDocument.append("racial_requirements", (BsonValue)new BsonBoolean(bmk2.dza()));
        bsonDocument.append("npc_name", (BsonValue)new BsonString(bmk2.dyz()));
        bsonDocument.append("current_health", (BsonValue)new BsonDouble((double)bmk2.dyj()));
        bsonDocument.append("next_active_time", (BsonValue)new BsonInt64(bmk2.dxy()));
        bsonDocument.append("next_resource_refill_fraction", (BsonValue)new BsonDouble((double)bmk2.dxz()));
        bsonDocument.append("current_level", (BsonValue)new BsonInt32(bmk2.dxx()));
        bsonDocument.append("is_enabled", (BsonValue)new BsonBoolean(bmk2.isEnabled()));
        bsonDocument.append("position", (BsonValue)this.akt(bmk2.getPosition()));
        bsonDocument.append("rotation", (BsonValue)new BsonString(bmk2.getRotation().toString()));
        bsonDocument.append("resource_level_list_pair_first", (BsonValue)new BsonArray(this.adh(bmk2.dzn())));
        bsonDocument.append("resource_level_list_pair_second", (BsonValue)new BsonArray(this.adh(bmk2.dzo())));
        bsonDocument.append("resource_level_list_resource_names_first", (BsonValue)new BsonArray(this.acd(bmk2.dzp())));
        bsonDocument.append("resource_level_list_resource_names_second", (BsonValue)new BsonArray(this.adh(bmk2.dzq())));
        bsonDocument.append("persistence_element_category", (BsonValue)new BsonInt32(bmk2.dzr()));
        bsonDocument.append("persistence_damage_levels_per_level", (BsonValue)new BsonArray(this.adh(bmk2.dzs())));
        bsonDocument.append("city_element_add_on", (BsonValue)this.aad(bmk2.dzg()));
        return bsonDocument;
    }

    private BsonDocument aad(bmj bmj2) {
        BsonDocument bsonDocument = new BsonDocument();
        if (bmj2 != null) {
            bsonDocument.append("resourceType", (BsonValue)new BsonInt32(bmj2.dyr()));
        }
        return bsonDocument;
    }

    private bmk aeg(Object object) {
        Document document = (Document)object;
        bmk bmk2 = new bmk();
        bmk2.aka(SFGUID.fromString(document.getString((Object)"element_guid")));
        bmk2.ajl(document.getString((Object)"element_resource_type_name"));
        bmk2.aub(((Number)document.get((Object)"element_resource_type")).intValue());
        bmk2.auc(((Number)document.get((Object)"max_level")).intValue());
        bmk2.ahv(document.getBoolean((Object)"racial_requirements"));
        bmk2.ajm(document.getString((Object)"npc_name"));
        bmk2.afq(((Number)document.get((Object)"current_health")).floatValue());
        if (document.containsKey((Object)"next_active_time")) {
            bmk2.aau(((Number)document.get((Object)"next_active_time")).longValue());
        }
        if (document.containsKey((Object)"next_resource_refill_fraction")) {
            bmk2.afr(((Number)document.get((Object)"next_resource_refill_fraction")).floatValue());
        }
        bmk2.aue(((Number)document.get((Object)"current_level")).intValue());
        bmk2.setEnabled(document.getBoolean((Object)"is_enabled"));
        bmk2.aan(this.ado(document.get((Object)"resource_level_list_pair_first")));
        bmk2.aao(this.ado(document.get((Object)"resource_level_list_pair_second")));
        bmk2.aaf(this.adt(document.get((Object)"resource_level_list_resource_names_first")));
        bmk2.aap(this.ado(document.get((Object)"resource_level_list_resource_names_second")));
        bmk2.auf(((Number)document.get((Object)"persistence_element_category")).intValue());
        bmk2.aaq(this.ado(document.get((Object)"persistence_damage_levels_per_level")));
        if (document.containsKey((Object)"city_element_add_on")) {
            Object object2 = document.get((Object)"city_element_add_on");
            bmk2.aaa(this.aeh(object2));
        }
        bmk2.setPosition(this.adl(document.get((Object)"position")));
        bmk2.setRotation(nir.brx(document.getString((Object)"rotation")));
        return bmk2;
    }

    private bmj aeh(Object object) {
        if (object == null) {
            return null;
        }
        Document document = (Document)object;
        bmj bmj2 = new bmj();
        Object object2 = document.get((Object)"resourceType");
        if (object2 != null) {
            bmj2.atx(((Number)object2).intValue());
        }
        return bmj2;
    }

    public BsonDocument aab(mce mce2) {
        clu clu2 = mce2.bjdb;
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("persistence_guid", (BsonValue)new BsonString(clu2.bol().toString()));
        bsonDocument.append("creation_time", (BsonValue)new BsonInt64(clu2.gkf()));
        if (clu2.gke() != null) {
            bsonDocument.append("altar_guid", (BsonValue)new BsonString(clu2.gke().toString()));
        }
        if (clu2.boo() != null) {
            bsonDocument.append("pso_guid", (BsonValue)new BsonString(clu2.boo().toString()));
        }
        bsonDocument.append("resource_type", (BsonValue)new BsonInt32(clu2.getResourceType()));
        bsonDocument.append("location", (BsonValue)this.akt(clu2.gjw()));
        return bsonDocument;
    }

    public List aac(mce mce2) {
        clu clu2 = mce2.bjdb;
        ArrayList<String> arrayList = new ArrayList<String>();
        if (clu2.gke() == null) {
            arrayList.add("altar_guid");
        }
        if (clu2.boo() == null) {
            arrayList.add("pso_guid");
        }
        return arrayList;
    }

    public mce abl(Document document) {
        clu clu2 = this.abm(document);
        return new mce(clu2, clu2.bol());
    }

    private clu abm(Document document) {
        String string;
        String string2;
        clu clu2 = new clu();
        clu2.aaz(((Number)document.get((Object)"creation_time")).longValue());
        String string3 = document.getString((Object)"altar_guid");
        if (string3 != null) {
            clu2.avs(SFGUID.fromString(string3));
        }
        if ((string2 = document.getString((Object)"pso_guid")) != null) {
            clu2.avt(SFGUID.fromString(string2));
        }
        if ((string = document.getString((Object)"persistence_guid")) != null) {
            clu2.ahh(SFGUID.fromString(string));
        }
        clu2.aai(((Number)document.get((Object)"resource_type")).intValue());
        clu2.aeg(this.adl(document.get((Object)"location")));
        return clu2;
    }

    public List aac(mbj[] mbjArray) {
        if (mbjArray == null || mbjArray.length == 0) {
            return new ArrayList();
        }
        ArrayList<BsonDocument> arrayList = new ArrayList<BsonDocument>(mbjArray.length);
        for (mbj mbj2 : mbjArray) {
            BsonDocument bsonDocument = new BsonDocument();
            bsonDocument.append("resource_type", (BsonValue)new BsonInt32(mbj2.ResourceType));
            bsonDocument.append("quantity", (BsonValue)new BsonInt32(mbj2.gjm));
            bsonDocument.append("source_type_ordinal", (BsonValue)new BsonInt32(mbj2.ajmy));
            bsonDocument.append("source_name", (BsonValue)new BsonString(mbj2.ajmz));
            arrayList.add(bsonDocument);
        }
        return arrayList;
    }

    public mbj[] aei(Object object) {
        if (object == null) {
            return new mbj[0];
        }
        List list = (List)object;
        mbj[] mbjArray = new mbj[list.size()];
        int n = 0;
        for (Document document : list) {
            try {
                mbjArray[n++] = new mbj(document.getInteger((Object)"resource_type"), document.getInteger((Object)"quantity"), document.getInteger((Object)"source_type_ordinal"), document.getString((Object)"source_name"));
            }
            catch (Exception exception) {
                nhv.acz("SFMongoHelper", "Exception reading unclaimed item rewards from db: " + exception.getMessage());
            }
        }
        return mbjArray;
    }
}

