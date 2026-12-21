// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class sna
implements Runnable {
    final /* synthetic */ List cyly;

    sna(smz smz2, List list) {
        this.cyly = list;
    }

    @Override
    public void run() {
        ArrayList arrayList = new ArrayList(smw.cyln);
        smw.cyln.clear();
        List list = Collections.unmodifiableList(this.cyly);
        RuntimeException runtimeException = null;
        for (int i = 0; i < arrayList.size(); ++i) {
            try {
                ((sne)arrayList.get(i)).ail(list);
                continue;
            }
            catch (RuntimeException runtimeException2) {
                if (runtimeException != null) continue;
                runtimeException = runtimeException2;
            }
        }
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}

