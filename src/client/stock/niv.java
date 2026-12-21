// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;

public class niv {
    private final List btod;
    private final Map btoe;
    private final Random btof = new Random();

    public niv() {
        lto lto2 = new lto();
        lto2.qoa();
        this.btod = lto2.qob();
        this.btoe = lto2.qoc();
    }

    public String adb(String string, String string2) {
        for (nta nta2 : this.btod) {
            if (!nta2.dor().equalsIgnoreCase(string) || !nta2.swu().equalsIgnoreCase(string2)) continue;
            return this.aaa(nta2);
        }
        assert (false) : "Name is null for Race= " + string + ", and Type= " + string2;
        return null;
    }

    private String aaa(nta nta2) {
        String string = "";
        List list = nta2.swt();
        ntb ntb2 = (ntb)list.get(this.btof.nextInt(list.size()));
        List list2 = ntb2.swv();
        for (ntc ntc2 : list2) {
            List list3 = (List)this.btoe.get(ntc2.swu());
            assert (list3 != null) : "Phoneme list is null for [" + ntc2.swu() + "] !";
            string = string.concat(((nlg)list3.get(this.btof.nextInt(list3.size()))).fjh());
        }
        return string;
    }
}

