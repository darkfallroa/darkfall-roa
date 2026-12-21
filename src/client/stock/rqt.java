// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.result.UpdateResult;

class rqt
implements ntl {
    final /* synthetic */ String cqbk;

    rqt(rqs rqs2, String string) {
        this.cqbk = string;
    }

    public void aaa(UpdateResult updateResult, Throwable throwable) {
        if (throwable != null) {
            nhv.aav(5, "SFRuneConquestStore", "save(" + this.cqbk + ") failed: " + String.valueOf(throwable));
        }
    }
}

