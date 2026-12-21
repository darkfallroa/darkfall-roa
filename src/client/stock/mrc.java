// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.response.SFResponseBase;

public class mrc {
    private Map bmzc = ner.rzk();
    private int bmzd = 50;

    public SFResponseBase duo(int n) {
        ArrayList arrayList;
        mqw mqw2 = null;
        Integer n2 = new Integer(n);
        if (this.bmzc.containsKey(n2) && !(arrayList = (ArrayList)this.bmzc.get(n2)).isEmpty()) {
            System.out.println("Using reclaimed RESPONSE!!!");
            return (SFResponseBase)arrayList.remove(0);
        }
        switch (n) {
            case 2306: {
                mqw2 = new mqw();
                break;
            }
            case 1026: {
                break;
            }
            case 514: {
                break;
            }
        }
        return mqw2;
    }

    public void aae(SFResponseBase sFResponseBase) {
        Integer n = new Integer(sFResponseBase.roa());
        if (this.bmzc.containsKey(n)) {
            ArrayList arrayList = (ArrayList)this.bmzc.get(n);
            sFResponseBase.reset();
            arrayList.add(sFResponseBase);
        } else {
            ArrayList<SFResponseBase> arrayList = new ArrayList<SFResponseBase>(this.bmzd);
            arrayList.add(sFResponseBase);
            this.bmzc.put(new Integer(sFResponseBase.roa()), arrayList);
        }
    }
}

