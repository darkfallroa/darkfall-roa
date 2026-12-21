// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.UpdateOptions;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.bson.conversions.Bson;

public class ntg {
    private static final ExecutorService bvqb = Executors.newSingleThreadExecutor(new nth());
    final MongoCollection bvqc;

    public ntg(MongoCollection mongoCollection) {
        this.bvqc = mongoCollection;
    }

    public void aaa(Bson bson, Bson bson2, ntl ntl2) {
        bvqb.submit(new nti(this, bson, bson2, ntl2));
    }

    public void aaa(Bson bson, Bson bson2, UpdateOptions updateOptions, ntl ntl2) {
        bvqb.submit(new ntj(this, bson, bson2, updateOptions, ntl2));
    }

    public void aab(Bson bson, ntl ntl2) {
        bvqb.submit(new ntk(this, bson, ntl2));
    }

    public void aaa(Bson bson, ntl ntl2) {
        bvqb.submit(new qos(this, bson, ntl2));
    }
}

