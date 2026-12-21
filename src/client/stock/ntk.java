// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.bson.conversions.Bson;

class ntk
implements Runnable {
    final /* synthetic */ Bson cgtz;
    final /* synthetic */ ntl bvqn;
    final /* synthetic */ ntg bvqo;

    ntk(ntg ntg2, Bson bson, ntl ntl2) {
        this.bvqo = ntg2;
        this.cgtz = bson;
        this.bvqn = ntl2;
    }

    @Override
    public void run() {
        List list;
        try {
            list = (List)this.bvqo.bvqc.find(this.cgtz).into(new ArrayList());
        }
        catch (Throwable throwable) {
            this.bvqn.aaa(null, throwable);
            return;
        }
        this.bvqn.aaa(list, null);
    }
}

