// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class daf {
    private Double tbq = 0.0;
    private final Map tbr = ner.rzk();
    private final Map tbs = ner.rzk();

    public void aab(dty dty2, double d) {
        this.tbq = this.tbq + d;
        this.aae(dty2.boo(), d);
        this.aag(dty2);
    }

    public Double hyv() {
        return this.tbq;
    }

    public Map hyw() {
        Map map2 = ner.rzk();
        for (Map.Entry entry : this.tbr.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Double d = (Double)entry.getValue();
            map2.put((dty)this.tbs.get(sFGUID), d);
        }
        return map2;
    }

    private void aae(SFGUID sFGUID, double d) {
        Double d2 = (Double)this.tbr.get(sFGUID);
        if (d2 == null) {
            d2 = 0.0;
        }
        this.tbr.put(sFGUID, d2 + d);
    }

    private void aag(dty dty2) {
        this.tbs.put(dty2.boo(), dty2);
    }

    public SFGUID hyx() {
        Map map2 = ner.rzk();
        for (Map.Entry entry : this.tbr.entrySet()) {
            SFGUID sFGUID;
            SFGUID sFGUID2 = (SFGUID)entry.getKey();
            Double d = (Double)entry.getValue();
            dty object2 = (dty)this.tbs.get(sFGUID2);
            if (object2 == null || (sFGUID = object2.auz()) == null) continue;
            Double d2 = (Double)map2.get(sFGUID);
            if (d2 == null) {
                d2 = 0.0;
            }
            map2.put(sFGUID, d2 + d);
        }
        Object object = null;
        double d = -1.0;
        for (Map.Entry entry : map2.entrySet()) {
            if (!((Double)entry.getValue() > d)) continue;
            d = (Double)entry.getValue();
            object = (SFGUID)entry.getKey();
        }
        return object;
    }
}

