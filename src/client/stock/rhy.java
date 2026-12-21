// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class rhy {
    public static final long cmxq = 2000L;
    private final long cmxr;
    private final Map cmxs = new LinkedHashMap();
    private long cmxt = 0L;

    public rhy(long l) {
        this.cmxr = l;
    }

    public void bux(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.cmxs.put(sFGUID.toString(), sFGUID);
        }
    }

    public void aga(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.cmxs.remove(sFGUID.toString());
        }
    }

    public boolean buy(SFGUID sFGUID) {
        return sFGUID != null && this.cmxs.containsKey(sFGUID.toString());
    }

    public List aef(long l) {
        if (this.cmxs.isEmpty() || l >= this.cmxt && l - this.cmxt < this.cmxr) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.cmxs.values());
        this.cmxs.clear();
        this.cmxt = l;
        return arrayList;
    }
}

