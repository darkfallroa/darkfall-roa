// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.response.SFResponseBase;

public class glb {
    private Map hsa = kvs.cgz();
    private int hsb = 50;

    public SFResponseBase ww(int n2) {
        ArrayList arrayList;
        cwr cwr2 = null;
        Integer n3 = new Integer(n2);
        if (this.hsa.containsKey(n3) && !(arrayList = (ArrayList)this.hsa.get(n3)).isEmpty()) {
            System.out.println("Using reclaimed RESPONSE!!!");
            return (SFResponseBase)arrayList.remove(0);
        }
        switch (n2) {
            case 2306: {
                cwr2 = new cwr();
                break;
            }
            case 1026: {
                break;
            }
            case 514: {
                break;
            }
        }
        return cwr2;
    }

    public void f(SFResponseBase sFResponseBase) {
        Integer n2 = new Integer(sFResponseBase.azW());
        if (this.hsa.containsKey(n2)) {
            ArrayList arrayList = (ArrayList)this.hsa.get(n2);
            sFResponseBase.reset();
            arrayList.add(sFResponseBase);
        } else {
            ArrayList<SFResponseBase> arrayList = new ArrayList<SFResponseBase>(this.hsb);
            arrayList.add(sFResponseBase);
            this.hsa.put(new Integer(sFResponseBase.azW()), arrayList);
        }
    }
}

