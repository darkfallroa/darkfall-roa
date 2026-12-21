// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.UpdateOptions;
import java.util.ArrayList;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.persistencenosql.SFMongoDB;

public final class amf {
    public static final String ewu = "loadout_max_slots";
    public static final int ewv = 10;
    public static final int eww = 5;

    private amf() {
    }

    public static String aad(aiq aiq2) {
        if (aiq2 == null || aiq2.getGUID() == null) {
            return null;
        }
        return SFDarkfallConfig.abkx + ":" + aiq2.getGUID().getObjectSpaceGUID();
    }

    public static int aaa(Document document) {
        if (document == null) {
            return 0;
        }
        if (!document.containsKey((Object)ewu)) {
            return 0;
        }
        Object object = document.get((Object)ewu);
        if (object instanceof Number) {
            return Math.max(0, ((Number)object).intValue());
        }
        return 0;
    }

    public static int aaa(Document document, boolean bl) {
        int n = amf.aaa(document);
        return bl ? n : n + 1;
    }

    public static boolean aaa(aiq aiq2, int n) {
        if (aiq2 == null || n <= 0) {
            return false;
        }
        String string = amf.aad(aiq2);
        if (string == null) {
            return false;
        }
        if (SFMongoDB.CONNECTION == null) {
            return false;
        }
        try {
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_loadouts");
            long l = aiq2.getGUID().getObjectSpaceGUID();
            long l2 = System.currentTimeMillis();
            Document document = new Document().append("world_id", (Object)SFDarkfallConfig.abkx).append("character_id", (Object)l).append("loadouts", new ArrayList()).append("updated_at", (Object)l2);
            Document document2 = new Document("$inc", (Object)new Document(ewu, (Object)n)).append("$setOnInsert", (Object)document);
            mongoCollection.updateOne((Bson)new Document("_id", (Object)string), (Bson)document2, new UpdateOptions().upsert(true));
            return true;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFLoadoutSlotToken", "apply() " + exception.getMessage());
            return false;
        }
    }
}

