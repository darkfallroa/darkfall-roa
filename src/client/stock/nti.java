// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.result.UpdateResult;
import org.bson.conversions.Bson;

class nti
implements Runnable {
    final /* synthetic */ Bson bvqd;
    final /* synthetic */ Bson bvqe;
    final /* synthetic */ ntl bvqf;
    final /* synthetic */ ntg bvqg;

    nti(ntg ntg2, Bson bson, Bson bson2, ntl ntl2) {
        this.bvqg = ntg2;
        this.bvqd = bson;
        this.bvqe = bson2;
        this.bvqf = ntl2;
    }

    @Override
    public void run() {
        UpdateResult updateResult;
        try {
            updateResult = this.bvqg.bvqc.updateOne(this.bvqd, this.bvqe);
        }
        catch (Throwable throwable) {
            this.bvqf.aaa(null, throwable);
            return;
        }
        this.bvqf.aaa(updateResult, null);
    }
}

