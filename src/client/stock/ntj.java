// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.result.UpdateResult;
import org.bson.conversions.Bson;

class ntj
implements Runnable {
    final /* synthetic */ Bson bvqh;
    final /* synthetic */ Bson bvqi;
    final /* synthetic */ UpdateOptions bvqj;
    final /* synthetic */ ntl bvqk;
    final /* synthetic */ ntg bvql;

    ntj(ntg ntg2, Bson bson, Bson bson2, UpdateOptions updateOptions, ntl ntl2) {
        this.bvql = ntg2;
        this.bvqh = bson;
        this.bvqi = bson2;
        this.bvqj = updateOptions;
        this.bvqk = ntl2;
    }

    @Override
    public void run() {
        UpdateResult updateResult;
        try {
            updateResult = this.bvql.bvqc.updateOne(this.bvqh, this.bvqi, this.bvqj);
        }
        catch (Throwable throwable) {
            this.bvqk.aaa(null, throwable);
            return;
        }
        this.bvqk.aaa(updateResult, null);
    }
}

