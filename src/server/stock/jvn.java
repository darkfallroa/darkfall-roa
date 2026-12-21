// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;

public class jvn {
    private List jSI;
    private Map jSJ = kvs.cgz();
    private Random jqu = new Random();

    public jvn() {
        kpn kpn2 = new kpn();
        kpn2.R();
        this.jSI = kpn2.cdY();
        this.jSJ = kpn2.cdZ();
    }

    public String aa(String string, String string2) {
        for (fne fne2 : this.jSI) {
            if (!fne2.aRk().equalsIgnoreCase(string) || !fne2.getType().equalsIgnoreCase(string2)) continue;
            return this.a(fne2);
        }
        assert (false) : "Name is null for Race= " + string + ", and Type= " + string2;
        return null;
    }

    private String a(fne fne2) {
        String string = "";
        List list = fne2.aRl();
        kgg kgg2 = (kgg)list.get(this.jqu.nextInt(list.size()));
        List list2 = kgg2.cao();
        for (wk wk2 : list2) {
            List list3 = (List)this.jSJ.get(wk2.getType());
            assert (list3 != null) : "Phoneme list is null for [" + wk2.getType() + "] !";
            string = string.concat((String)list3.get(this.jqu.nextInt(list3.size())));
        }
        return string;
    }
}

