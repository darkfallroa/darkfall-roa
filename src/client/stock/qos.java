// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.bson.conversions.Bson;

class qos
implements Runnable {
    final /* synthetic */ Bson cgua;
    final /* synthetic */ ntl cgub;
    final /* synthetic */ ntg cguc;

    qos(ntg ntg2, Bson bson, ntl ntl2) {
        this.cguc = ntg2;
        this.cgua = bson;
        this.cgub = ntl2;
    }

    @Override
    public void run() {
        String string;
        try {
            string = this.cguc.bvqc.createIndex(this.cgua);
        }
        catch (Throwable throwable) {
            this.cgub.aaa(null, throwable);
            return;
        }
        this.cgub.aaa(string, null);
    }
}

