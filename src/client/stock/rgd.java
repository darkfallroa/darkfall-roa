// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.util.persistencenosql.SFMongoDB;

public final class rgd {
    private static final String cmoi = "SFBestiaryStore";
    private static final UpdateOptions cmoj = new UpdateOptions().upsert(true);
    private static final ntl cmok = new rge();

    private rgd() {
    }

    public static String ewb(int n) {
        return SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(n).toString();
    }

    public static String cjg(String string) {
        return string.replace("%", "%25").replace(".", "%2E").replace("$", "%24");
    }

    public static String cjh(String string) {
        return string.replace("%2E", ".").replace("%24", "$").replace("%25", "%");
    }

    private static String cji(String string) {
        return rgd.cjg(string.toLowerCase(Locale.ROOT));
    }

    public static Document aah(Map map2, Map map3) {
        Document document = new Document();
        for (Map.Entry object : map2.entrySet()) {
            Document document2 = new Document();
            for (Map.Entry entry : ((Map)object.getValue()).entrySet()) {
                if (entry.getValue() == null || (Integer)entry.getValue() <= 0) continue;
                document2.append(rgd.cjg((String)entry.getKey()), entry.getValue());
            }
            if (document2.isEmpty()) continue;
            document.append(rgd.cji((String)object.getKey()), (Object)document2);
        }
        Document document2 = new Document();
        for (Map.Entry entry : map3.entrySet()) {
            Document document3 = new Document();
            for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                Document document4 = new Document();
                for (Map.Entry entry3 : ((Map)entry2.getValue()).entrySet()) {
                    document4.append(rgd.cjg((String)entry3.getKey()), (Object)new Document("min", (Object)((int[])entry3.getValue())[0]).append("max", (Object)((int[])entry3.getValue())[1]));
                }
                if (document4.isEmpty()) continue;
                document3.append(String.valueOf(entry2.getKey()), (Object)document4);
            }
            if (document3.isEmpty()) continue;
            document2.append(rgd.cji((String)entry.getKey()), (Object)document3);
        }
        return new Document("$set", (Object)new Document("hits", (Object)document).append("loot", (Object)document2));
    }

    private static Integer aez(Object object) {
        return object instanceof Number ? Integer.valueOf(((Number)object).intValue()) : null;
    }

    public static Map abo(Document document) {
        Object object;
        HashMap hashMap = new HashMap();
        Object object2 = object = document == null ? null : document.get((Object)"hits");
        if (!(object instanceof Document)) {
            return hashMap;
        }
        for (Map.Entry entry : ((Document)object).entrySet()) {
            if (!(entry.getValue() instanceof Document)) continue;
            HashMap<String, Integer> hashMap2 = new HashMap<String, Integer>();
            for (Map.Entry entry2 : ((Document)entry.getValue()).entrySet()) {
                Integer n = rgd.aez(entry2.getValue());
                if (n == null || n <= 0) continue;
                hashMap2.put(rgd.cjh((String)entry2.getKey()), n);
            }
            if (hashMap2.isEmpty()) continue;
            hashMap.put(rgd.cjh((String)entry.getKey()), hashMap2);
        }
        return hashMap;
    }

    public static Map abp(Document document) {
        Object object;
        HashMap hashMap = new HashMap();
        Object object2 = object = document == null ? null : document.get((Object)"loot");
        if (!(object instanceof Document)) {
            return hashMap;
        }
        for (Map.Entry entry : ((Document)object).entrySet()) {
            if (!(entry.getValue() instanceof Document)) continue;
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : ((Document)entry.getValue()).entrySet()) {
                if (!(entry2.getValue() instanceof Document)) continue;
                HashMap<String, int[]> hashMap3 = new HashMap<String, int[]>();
                for (Map.Entry entry3 : ((Document)entry2.getValue()).entrySet()) {
                    if (!(entry3.getValue() instanceof Document)) continue;
                    Integer n = rgd.aez(((Document)entry3.getValue()).get((Object)"min"));
                    Integer n2 = rgd.aez(((Document)entry3.getValue()).get((Object)"max"));
                    if (n == null || n2 == null) continue;
                    hashMap3.put(rgd.cjh((String)entry3.getKey()), new int[]{n, n2});
                }
                try {
                    if (hashMap3.isEmpty()) continue;
                    hashMap2.put(Integer.valueOf((String)entry2.getKey()), hashMap3);
                }
                catch (NumberFormatException numberFormatException) {}
            }
            if (hashMap2.isEmpty()) continue;
            hashMap.put(rgd.cjh((String)entry.getKey()), hashMap2);
        }
        return hashMap;
    }

    public static Map aai(Map map2, Map map3) {
        HashMap<Integer, int[]> hashMap = new HashMap<Integer, int[]>();
        if (map2 == null || map3 == null) {
            return hashMap;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String string = (String)map3.get(entry.getKey());
            int[] nArray = string == null ? null : (int[])((Map)entry.getValue()).get(string);
            if (nArray == null) continue;
            hashMap.put((Integer)entry.getKey(), nArray);
        }
        return hashMap;
    }

    private static ntg wpr() {
        try {
            return SFMongoDB.CONNECTION.getCollectionAsync("character_bestiary");
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static void aaa(String string, Document document) {
        ntg ntg2 = rgd.wpr();
        if (ntg2 != null && document != null) {
            ntg2.aaa(Filters.eq((String)"_id", (Object)string), (Bson)document, cmoj, cmok);
        }
    }

    public static boolean aaa(String string, rgg rgg2) {
        ntg ntg2 = rgd.wpr();
        if (ntg2 == null) {
            return false;
        }
        ntg2.aab(Filters.eq((String)"_id", (Object)string), new rgf(rgg2));
        return true;
    }
}

