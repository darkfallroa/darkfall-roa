// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.result.UpdateResult;

class rhp
implements ntl {
    final /* synthetic */ String cmwf;

    rhp(String string) {
        this.cmwf = string;
    }

    public void aaa(UpdateResult updateResult, Throwable throwable) {
        if (throwable != null) {
            nhv.aav(5, "SFFactionSiegeStore", "save(" + this.cmwf + ") failed: " + String.valueOf(throwable));
        }
    }
}

