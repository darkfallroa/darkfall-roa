// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class maw {
    public static final int biyy = 1;
    public static final int biyz = 2;
    private String agy = "n/a";
    private int biza = 0;
    private int bizb;
    private int kwz = this.bizb = 0;
    private nmk abms = null;
    private Map bizc = ner.rzk();
    private Map bizd = ner.rzk();

    public void aji(int n, int n2) {
        this.abms = new nmk(n, n2);
    }

    public int qrp() {
        if (this.abms != null) {
            return this.abms.qrp();
        }
        return -1;
    }

    public void setName(String string) {
        this.agy = string;
    }

    public String getName() {
        return this.agy;
    }

    public void dmj(int n) {
        this.biza = n;
    }

    public int qrq() {
        return this.biza;
    }

    public void aaa(int n, mau mau2) {
        if (this.bizc.containsKey(new Integer(n))) {
            List list = (List)this.bizc.get(new Integer(n));
            list.add(mau2);
        } else {
            ArrayList arrayList = ner.rzj();
            arrayList.add(mau2);
            this.bizc.put(new Integer(n), arrayList);
        }
    }

    public Map qrr() {
        return this.bizc;
    }

    public void ajj(int n, int n2) {
        if (this.bizd.containsKey(new Integer(n))) {
            List list = (List)this.bizd.get(new Integer(n));
            list.add(new Integer(n2));
        } else {
            ArrayList arrayList = ner.rzj();
            arrayList.add(new Integer(n2));
            this.bizd.put(new Integer(n), arrayList);
        }
    }

    public Map qrs() {
        return this.bizd;
    }

    public void cga(int n) {
        this.kwz = n;
    }

    public int kec() {
        return this.kwz;
    }
}

