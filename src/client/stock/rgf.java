// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.bson.Document;

class rgf
implements ntl {
    final /* synthetic */ rgg cmol;

    rgf(rgg rgg2) {
        this.cmol = rgg2;
    }

    public void aaa(List list, Throwable throwable) {
        if (throwable != null) {
            // empty if block
        }
        this.cmol.aac(throwable != null || list == null || list.isEmpty() ? null : (Document)list.get(0), throwable != null);
    }
}

