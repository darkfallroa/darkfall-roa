// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.result.UpdateResult;

class anc
implements ntl {
    anc(ana ana2) {
    }

    public void aaa(UpdateResult updateResult, Throwable throwable) {
        if (throwable != null) {
            nhv.aae("SFPersistenceMongoConversion", throwable);
        }
        if (updateResult == null || !updateResult.wasAcknowledged()) {
            // empty if block
        }
    }
}

