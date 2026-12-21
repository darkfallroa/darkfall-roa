// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;

public class nna
implements Cloneable {
    private int bugh;
    private String[] bugi;
    private String Name = "No Name";
    private String Filename = "";
    private String ajh = "";
    private Map bugj;
    private String bjno;

    public int snt() {
        return this.bugh;
    }

    public void dyt(int n) {
        this.bugh = n;
    }

    public String[] snu() {
        return this.bugi;
    }

    public void acb(String[] stringArray) {
        this.bugi = stringArray;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String lfj() {
        return this.Filename;
    }

    public void avo(String string) {
        this.Filename = string;
    }

    public final String snv() {
        return this.ajh;
    }

    public final void bto(String string) {
        this.ajh = string;
    }

    public final Map snw() {
        return this.bugj;
    }

    public final void abk(Map map2) {
        this.bugj = map2;
    }

    public final Object clone() {
        nna nna2 = (nna)super.clone();
        nna2.bugj = this.abj(this.bugj);
        nna2.bugi = (String[])this.bugi.clone();
        return nna2;
    }

    private Map abj(Map map2) {
        Map map3 = ner.rzk();
        Object object = null;
        for (Map.Entry entry : map2.entrySet()) {
            object = ((ArrayList)entry.getValue()).clone();
            map3.put(entry.getKey(), object);
        }
        return map3;
    }

    public String qwg() {
        return this.bjno;
    }

    public void blq(String string) {
        this.bjno = string;
    }
}

