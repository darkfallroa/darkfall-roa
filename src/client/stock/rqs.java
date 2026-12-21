// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.util.persistencenosql.SFMongoDB;

public final class rqs {
    private static final String cqbj = "SFRuneConquestStore";

    public static String cjp(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return null;
        }
        return string2.toLowerCase(Locale.ROOT);
    }

    public void aaa(String string, rqq rqq2) {
        String string2 = rqs.cjp(string);
        if (string2 == null || rqq2 == null) {
            nhv.aav(5, cqbj, "save() nothing to save for glyph '" + string + "'");
            return;
        }
        try {
            Document document = new Document("$set", (Object)rqo.aaa(rqq2, string));
            SFMongoDB.CONNECTION.getCollectionAsync("rune_conquests").aaa(Filters.eq((String)"_id", (Object)string2), (Bson)document, new UpdateOptions().upsert(true), new rqt(this, string2));
        }
        catch (Throwable throwable) {
            nhv.aav(5, cqbj, "save(" + string2 + ") could not reach Mongo: " + String.valueOf(throwable));
        }
    }

    public void aaa(String string, ConcurrentLinkedQueue concurrentLinkedQueue, rqw rqw2) {
        if (concurrentLinkedQueue == null || rqw2 == null) {
            return;
        }
        String string2 = rqs.cjp(string);
        if (string2 == null) {
            nhv.aav(5, cqbj, "load() no glyph name");
            concurrentLinkedQueue.add(rqs.aaa(rqw2, false, null));
            return;
        }
        try {
            SFMongoDB.CONNECTION.getCollectionAsync("rune_conquests").aab(Filters.eq((String)"_id", (Object)string2), new rqu(this, string2, concurrentLinkedQueue, rqw2));
        }
        catch (Throwable throwable) {
            nhv.aav(5, cqbj, "load(" + string2 + ") could not reach Mongo: " + String.valueOf(throwable));
            concurrentLinkedQueue.add(rqs.aaa(rqw2, false, null));
        }
    }

    static Runnable aaa(rqw rqw2, boolean bl, rqq rqq2) {
        return new rqv(rqw2, bl, rqq2);
    }
}

